package br.com.senai.chamados.repository;

import br.com.senai.chamados.domain.Chamados;
import br.com.senai.chamados.domain.PrioridadeChamado;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ChamadosRepository extends JpaRepository<Chamado, Long> {
    @Query(
            "select r from Chamado r "
                    + "where r.sala.id = :salaId "
                    + "and r.status = :status "
                    + "and r.dataHoraInicio < :fim "
                    + "and r.dataHoraFim > :inicio "
                    + "and (:ignorarId is null or r.id <> :ignorarId)")
    List<Chamado> buscarConflitos(
            @Param("salaId") Long salaId,
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim,
            @Param("ignorarId") Long ignorarId,
            @Param("prioridadeChamado") PrioridadeChamado prioridadeChamado);

}
