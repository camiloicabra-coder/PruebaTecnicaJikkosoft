package com.biblioteca.gestion.controller;

import com.biblioteca.gestion.dto.CreateLoanRequest;
import com.biblioteca.gestion.dto.LoanResponse;
import com.biblioteca.gestion.entity.Loan;
import com.biblioteca.gestion.service.LoanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/loans")
@CrossOrigin(origins = "http://localhost:4200") // opcional, útil si usas Angular u otro frontend
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    // Obtener todos los préstamos
    @GetMapping
    public ResponseEntity<List<LoanResponse>> getAllLoans() {
        List<LoanResponse> loans = loanService.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(loans);
    }

    // Obtener préstamo por ID
    @GetMapping("/{id}")
    public ResponseEntity<LoanResponse> getLoanById(@PathVariable Long id) {
        Loan loan = loanService.findById(id);
        return ResponseEntity.ok(mapToResponse(loan));
    }

    // Obtener préstamo por ID Member
    @GetMapping("/member/{idMember}")
    public ResponseEntity<List<LoanResponse>> getLoansById(@PathVariable Long idMember) {
        List<Loan> loans= loanService.findByMemberId(idMember);
        return ResponseEntity.ok(loans.stream().map(this::mapToResponse).toList());
    }

    // Crear préstamo nuevo
    @PostMapping
    public ResponseEntity<LoanResponse> createLoan(@RequestBody CreateLoanRequest request) {
        Loan loan = loanService.createLoan(
                request.getBookId(),
                request.getMemberId(),
                request.getDays()
        );
        return ResponseEntity.ok(mapToResponse(loan));
    }

    // Actualizar préstamo existente (incluye status y fecha devolución)
    @PutMapping("/{id}")
    public ResponseEntity<LoanResponse> updateLoan(
            @PathVariable Long id,
            @RequestBody CreateLoanRequest request) {

        Loan updated = loanService.updateLoan(
                id,
                request.getBookId(),
                request.getMemberId(),
                request.getDays(),
                request.getStatus(),        // nuevo: estado del préstamo
                request.getReturnDate()     // nuevo: fecha devolución si aplica
        );

        return ResponseEntity.ok(mapToResponse(updated));
    }

    // Marcar préstamo como devuelto (opcional si quieres endpoint separado)
    @PutMapping("/{id}/return")
    public ResponseEntity<LoanResponse> returnLoan(@PathVariable Long id) {
        Loan returned = loanService.returnLoan(id);
        return ResponseEntity.ok(mapToResponse(returned));
    }

    // Eliminar préstamo
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLoan(@PathVariable Long id) {
        loanService.deleteLoan(id);
        return ResponseEntity.noContent().build();
    }

    // Mapeo de entidad → DTO de respuesta
    private LoanResponse mapToResponse(Loan loan) {
        LoanResponse response = new LoanResponse();
        response.setId(loan.getId());
        response.setBookId(loan.getBook().getId());
        response.setBookTitle(loan.getBook().getTitle());
        response.setMemberId(loan.getMember().getId());
        response.setMemberName(loan.getMember().getFullName());
        response.setLoanDate(loan.getLoanDate());
        response.setDueDate(loan.getDueDate());
        response.setReturnDate(loan.getReturnDate());
        response.setStatus(loan.getStatus());
        return response;
    }
}
