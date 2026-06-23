package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "inventories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Product ID wajib diisi")
    private Long productId;

    @NotNull(message = "Jumlah stok wajib diisi")
    @Min(value = 0, message = "Stok tidak boleh negatif")
    private Integer quantity;

    private String location;
}