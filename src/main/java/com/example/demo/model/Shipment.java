package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "shipments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Order ID wajib diisi")
    private Long orderId;

    @NotBlank(message = "Nama kurir wajib diisi")
    private String courier;

    @NotBlank(message = "Nomor resi wajib diisi")
    private String trackingNumber;

    @NotBlank(message = "Status pengiriman wajib diisi")
    private String status;
}