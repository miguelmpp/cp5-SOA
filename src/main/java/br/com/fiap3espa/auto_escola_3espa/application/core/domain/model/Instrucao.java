package br.com.fiap3espa.auto_escola_3espa.application.core.domain.model;

import br.com.fiap3espa.auto_escola_3espa.application.core.domain.enums.MotivoCancelamento;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity(name = "Instrucao")
@Table(name = "instrucoes")
public class Instrucao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    @ManyToOne
    @JoinColumn(name = "instrutor_id")
    private Instrutor instrutor;

    private LocalDateTime data;

    private Boolean cancelada;

    @Enumerated(EnumType.STRING)
    @Column(name = "motivo_cancelamento")
    private MotivoCancelamento motivo;

    public Instrucao() {
    }

    public Instrucao(Long id, Aluno aluno, Instrutor instrutor, LocalDateTime data, Boolean cancelada, MotivoCancelamento motivo) {
        this.id = id;
        this.aluno = aluno;
        this.instrutor = instrutor;
        this.data = data;
        this.cancelada = cancelada;
        this.motivo = motivo;
    }

    public Instrucao(Long id, Aluno aluno, Instrutor instrutor, LocalDateTime data) {
        this.id = id;
        this.aluno = aluno;
        this.instrutor = instrutor;
        this.data = data;
        this.cancelada = false;
        this.motivo = null;
    }

    public Long getId() {
        return id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Instrutor getInstrutor() {
        return instrutor;
    }

    public LocalDateTime getData() {
        return data;
    }

    public Boolean getCancelada() {
        return cancelada;
    }

    public MotivoCancelamento getMotivo() {
        return motivo;
    }

    public void cancelar(MotivoCancelamento motivo) {
        this.cancelada = true;
        this.motivo = motivo;
    }
}