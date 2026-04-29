package com.api.meetingroom.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String responsavel;
    private LocalDateTime dataHoraInicio;
    private LocalDateTime dataHoraFim;

    private String status = "ATIVA";

    @ManyToOne
    @JoinColumn(name = "sala_id")
    private Sala sala;
}
