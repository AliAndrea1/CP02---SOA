package com.api.meetingroom.service;

import com.api.meetingroom.model.Reserva;
import com.api.meetingroom.model.Sala;
import com.api.meetingroom.repository.ReservaRepository;
import com.api.meetingroom.repository.SalaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final SalaRepository salaRepository;

    public ReservaService(ReservaRepository reservaRepository, SalaRepository salaRepository) {
        this.reservaRepository = reservaRepository;
        this.salaRepository = salaRepository;
    }

    public List<Reserva> listar() {
        return reservaRepository.findAll();
    }

    public Reserva salvar(Long salaId, Reserva reserva) {
        Sala sala = salaRepository.findById(salaId)
                .orElseThrow(() -> new RuntimeException("Sala não encontrada com id: " + salaId));

        if (reserva.getResponsavel() == null || reserva.getResponsavel().isBlank()) {
            throw new IllegalArgumentException("Responsável é obrigatório.");
        }
        if (reserva.getDataHoraInicio() == null || reserva.getDataHoraFim() == null) {
            throw new IllegalArgumentException("Data/hora de início e fim são obrigatórias.");
        }
        if (!reserva.getDataHoraFim().isAfter(reserva.getDataHoraInicio())) {
            throw new IllegalArgumentException("Data/hora de fim deve ser posterior ao início.");
        }

        List<Reserva> conflitos = reservaRepository.findConflitos(
                salaId, reserva.getDataHoraInicio(), reserva.getDataHoraFim());

        if (!conflitos.isEmpty()) {
            throw new IllegalArgumentException(
                    "Já existe uma reserva ativa nesse horário para a sala '" + sala.getNome() + "'.");
        }

        reserva.setSala(sala);
        reserva.setStatus("ATIVA");
        return reservaRepository.save(reserva);
    }

    public void cancelar(Long id) {
        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva não encontrada com id: " + id));

        if ("CANCELADA".equals(reserva.getStatus())) {
            throw new IllegalArgumentException("Reserva já está cancelada.");
        }

        reserva.setStatus("CANCELADA");
        reservaRepository.save(reserva);
    }
}
