package com.biblioteca.gestion.dto;

import com.biblioteca.gestion.entity.Loan;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public class CreateLoanRequest {

    @NotNull
    private Long bookId;

    @NotNull
    private Long memberId;

    private Integer days; // opcional

    private Loan.LoanStatus status;
    //private String status;        // campo para estado del préstamo (ACTIVE, RETURNED, etc.)

    private LocalDate returnDate; //  campo para la fecha de devolución
}
