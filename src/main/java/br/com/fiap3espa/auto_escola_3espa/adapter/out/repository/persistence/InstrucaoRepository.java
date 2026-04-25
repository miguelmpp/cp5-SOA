package br.com.fiap3espa.auto_escola_3espa.adapter.out.repository.persistence;

import br.com.fiap3espa.auto_escola_3espa.application.core.domain.model.Instrucao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;

public interface InstrucaoRepository extends JpaRepository<Instrucao, Long> {

    @Query("""
            SELECT COUNT(i) > 0
            FROM Instrucao i
            WHERE i.instrutor.id = :idInstrutor
            AND i.data = :data
            AND i.cancelada = false
            """)
    Boolean existsByInstrutorIdAndData(Long idInstrutor, LocalDateTime data);

    @Query("""
            SELECT COUNT(i) >= 2
            FROM Instrucao i
            WHERE i.aluno.id = :idAluno
            AND CAST(i.data AS date) = CAST(:data AS date)
            AND i.cancelada = false
            """)
    Boolean alunoJaPossuiDuasInstrucoesNaData(Long idAluno, LocalDateTime data);

}