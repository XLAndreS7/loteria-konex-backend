package com.konex.loteria_konex.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Billete {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;
    private Double precio;

    @Enumerated(EnumType.STRING)
    private EstadoBillete estado;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "sorteo_id")
    @JsonIgnoreProperties({"billetes"})
    private Sorteo sorteo;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cliente_id")
    @JsonIgnoreProperties({"billetes"})
    private Cliente cliente;
}






