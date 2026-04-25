package br.com.fiap3espa.auto_escola_3espa.adapter.out.repository.persistence;

import br.com.fiap3espa.auto_escola_3espa.application.core.domain.enums.Especialidade;
import br.com.fiap3espa.auto_escola_3espa.application.core.domain.model.Instrutor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;

public interface InstrutorRepository extends JpaRepository<Instrutor, Long> {

    Page<Instrutor> findAllByAtivoTrue(Pageable paginacao);

    @Query("""
            SELECT i FROM Instrutor i
            WHERE i.ativo = true
            AND i.especialidade = :especialidade
            AND i.id NOT IN (
                SELECT a.instrutor.id FROM Instrucao a
                WHERE a.data = :data
                AND a.cancelada = false
            )
            ORDER BY rand()
            LIMIT 1
            """)
    Instrutor escolherInstrutorAleatorioDisponivel(Especialidade especialidade, LocalDateTime data);
}