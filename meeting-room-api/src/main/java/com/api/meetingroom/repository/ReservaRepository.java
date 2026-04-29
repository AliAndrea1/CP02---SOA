package com.api.meetingroom.repository;

import com.api.meetingroom.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    @Query("""
        SELECT r FROM Reserva r
        WHERE r.sala.id = :salaId
        AND r.status = 'ATIVA'
        AND (r.dataHoraInicio < :fim AND r.dataHoraFim > :inicio)
    """)
    List<Reserva> findConflitos(@Param("salaId") Long salaId,
                                @Param("inicio") LocalDateTime inicio,
                                @Param("fim") LocalDateTime fim);
}
