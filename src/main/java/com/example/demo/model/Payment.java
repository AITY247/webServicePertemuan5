package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Order ID wajib diisi")
    private Long orderId;

    @NotNull(message = "Nominal pembayaran wajib diisi")
    @Min(value = 0, message = "Nominal tidak boleh negatif")
    private Double amount;

    @NotBlank(message = "Metode pembayaran wajib diisi")
    private String paymentMethod;

    @NotBlank(message = "Status pembayaran wajib diisi")
    private String paymentStatus;
}