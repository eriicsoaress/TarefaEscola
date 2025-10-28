package model;

import java.time.LocalDate;

public class Devolucao {
    private int id;
    private RequisicaoEmprestimo requisicao;
    private LocalDate dataDevolucao;
    private String funcionarioResponsavel;
    private boolean conferida;
    private String observacoes;

    public Devolucao(int id, RequisicaoEmprestimo requisicao, LocalDate dataDevolucao, 
                    String funcionarioResponsavel) {
        this.id = id;
        this.requisicao = requisicao;
        this.dataDevolucao = dataDevolucao;
        this.funcionarioResponsavel = funcionarioResponsavel;
        this.conferida = false;
        this.observacoes = "";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public RequisicaoEmprestimo getRequisicao() { return requisicao; }
    public void setRequisicao(RequisicaoEmprestimo requisicao) { this.requisicao = requisicao; }

    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public void setDataDevolucao(LocalDate dataDevolucao) { this.dataDevolucao = dataDevolucao; }

    public String getFuncionarioResponsavel() { return funcionarioResponsavel; }
    public void setFuncionarioResponsavel(String funcionarioResponsavel) { 
        this.funcionarioResponsavel = funcionarioResponsavel; 
    }

    public boolean isConferida() { return conferida; }
    public void setConferida(boolean conferida) { this.conferida = conferida; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    public void conferir(String observacoes) {
        this.conferida = true;
        this.observacoes = observacoes;
    }

    @Override
    public String toString() {
        return "Devolução #" + id + " - " + requisicao.getAluno().getNomeCompleto() + 
               " (" + requisicao.getLivros().size() + " livros) - " + 
               (conferida ? "Conferida" : "Aguardando conferência");
    }
}
