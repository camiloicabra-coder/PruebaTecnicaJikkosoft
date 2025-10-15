package com.biblioteca.gestion.service;

import com.biblioteca.gestion.entity.Book;
import com.biblioteca.gestion.entity.Loan;
import com.biblioteca.gestion.entity.Member;
import com.biblioteca.gestion.exception.BadRequestException;
import com.biblioteca.gestion.exception.ResourceNotFoundException;
import com.biblioteca.gestion.repository.BookRepository;
import com.biblioteca.gestion.repository.LoanRepository;
import com.biblioteca.gestion.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    public LoanService(LoanRepository loanRepository, BookRepository bookRepository, MemberRepository memberRepository) {
        this.loanRepository = loanRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
    }

    public List<Loan> findAll() {
        return loanRepository.findAll();
    }

    public Loan findById(Long id) {
        return loanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Préstamo no encontrado con id " + id));
    }

    //Filtrar prestamos por usuarios
    public List<Loan> findByMemberId(long idMember){
        Member member = memberRepository.findById(idMember)
                .orElseThrow(() -> new ResourceNotFoundException("Miembro no encontrado con ID" + idMember));
        if (!member.isActive()){
            throw new BadRequestException("El miembro no esta activo");
        }
        List<Loan> loans = loanRepository.findByMemberId(member.getId());

        if (loans.isEmpty()){
            throw new ResourceNotFoundException("El usuario" + member.getFullName() + " no tiene prestamos");
        }
        return loans;
    }

    @Transactional
    public Loan createLoan(Long bookId, Long memberId, Integer days) {
        if (days == null || days <= 0) days = 14; // por defecto 14 días

        Book book = bookRepository.findByIdForUpdate(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Libro no encontrado con id " + bookId));

        if (book.getAvailableCopies() == null || book.getAvailableCopies() <= 0) {
            throw new BadRequestException("No hay copias disponibles para el libro id " + bookId);
        }

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new ResourceNotFoundException("Miembro no encontrado con id " + memberId));

        if (!member.isActive()) {
            throw new BadRequestException("El miembro no está activo");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        Loan loan = new Loan();
        loan.setBook(book);
        loan.setMember(member);
        LocalDate loanDate = LocalDate.now();
        loan.setLoanDate(loanDate);
        loan.setDueDate(loanDate.plusDays(days));
        loan.setStatus(Loan.LoanStatus.ACTIVE);

        return loanRepository.save(loan);
    }

    @Transactional
    public Loan returnLoan(Long loanId) {
        return updateLoan(loanId, null, null, null, Loan.LoanStatus.RETURNED, LocalDate.now());
    }

    @Transactional
    public Loan updateLoan(Long loanId, Long bookId, Long memberId, Integer days, Loan.LoanStatus status, LocalDate returnDate) {
        Loan loan = findById(loanId);

        // Cambiar libro si aplica
        if (bookId != null && !loan.getBook().getId().equals(bookId)) {
            // Devolver el anterior libro
            Book oldBook = loan.getBook();
            oldBook.setAvailableCopies(oldBook.getAvailableCopies() + 1);
            bookRepository.save(oldBook);

            // Reservar el nuevo libro
            Book newBook = bookRepository.findByIdForUpdate(bookId)
                    .orElseThrow(() -> new ResourceNotFoundException("Libro no encontrado con id " + bookId));

            if (newBook.getAvailableCopies() == null || newBook.getAvailableCopies() <= 0) {
                throw new BadRequestException("No hay copias disponibles para el nuevo libro");
            }

            newBook.setAvailableCopies(newBook.getAvailableCopies() - 1);
            bookRepository.save(newBook);

            loan.setBook(newBook);
        }

        // Cambiar miembro si aplica
        if (memberId != null && !loan.getMember().getId().equals(memberId)) {
            Member member = memberRepository.findById(memberId)
                    .orElseThrow(() -> new ResourceNotFoundException("Miembro no encontrado con id " + memberId));

            if (!member.isActive()) {
                throw new BadRequestException("El miembro no está activo");
            }
            loan.setMember(member);
        }

        // Cambiar días si aplica
        if (days != null && days > 0) {
            loan.setDueDate(loan.getLoanDate().plusDays(days));
        }

        // Actualizar estado y fecha de devolución
        if (status != null) {
            // ACTIVO → RETURNED
            if (loan.getStatus() == Loan.LoanStatus.ACTIVE && status == Loan.LoanStatus.RETURNED && loan.getReturnDate() == null) {
                Book book = loan.getBook();
                book.setAvailableCopies(book.getAvailableCopies() + 1);
                bookRepository.save(book);
                loan.setReturnDate(returnDate != null ? returnDate : LocalDate.now());
            }

            // RETURNED → ACTIVO (corrección de estado)
            if (loan.getStatus() == Loan.LoanStatus.RETURNED && status == Loan.LoanStatus.ACTIVE) {
                Book book = bookRepository.findByIdForUpdate(loan.getBook().getId())
                        .orElseThrow(() -> new ResourceNotFoundException("Libro no encontrado"));
                if (book.getAvailableCopies() <= 0) {
                    throw new BadRequestException("No hay copias disponibles para reactivar el préstamo");
                }
                book.setAvailableCopies(book.getAvailableCopies() - 1);
                bookRepository.save(book);
                loan.setReturnDate(null);
            }

            loan.setStatus(status);
        }

        return loanRepository.save(loan);
    }

    @Transactional
    public void deleteLoan(Long id) {
        Loan loan = findById(id);

        // si estaba activo → devolver la copia
        if (loan.getStatus() == Loan.LoanStatus.ACTIVE) {
            Book book = loan.getBook();
            book.setAvailableCopies(book.getAvailableCopies() + 1);
            bookRepository.save(book);
        }

        loanRepository.delete(loan);
    }
}
