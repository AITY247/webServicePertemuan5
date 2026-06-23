package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "discounts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Discount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nama diskon wajib diisi")
    private String name;

    @Min(value = 0, message = "Persentase minimal 0")
    @Max(value = 100, message = "Persentase maksimal 100")
    private Integer percentage;

    @NotBlank(message = "Status wajib diisi")
    private String status;
}