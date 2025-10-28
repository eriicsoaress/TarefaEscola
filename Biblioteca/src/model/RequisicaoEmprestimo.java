package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RequisicaoEmprestimo {
    private int id;
    private Aluno aluno;
    private List<Livro> livros;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevistaDevolucao;
    private String funcionarioResponsavel;
    private boolean renovacaoEspecial;
    private boolean aprovadaSupervisor;
    private String supervisorResponsavel;

    public RequisicaoEmprestimo(int id, Aluno aluno, List<Livro> livros, 
                              LocalDate dataEmprestimo, LocalDate dataPrevistaDevolucao, 
                              String funcionarioResponsavel) {
        this.id = id;
        this.aluno = aluno;
        this.livros = new ArrayList<>(livros);
        this.dataEmprestimo = dataEmprestimo;
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
        this.funcionarioResponsavel = funcionarioResponsavel;
        this.renovacaoEspecial = false;
        this.aprovadaSupervisor = false;
        this.supervisorResponsavel = null;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Aluno getAluno() { return aluno; }
    public void setAluno(Aluno aluno) { this.aluno = aluno; }

    public List<Livro> getLivros() { return livros; }
    public void setLivros(List<Livro> livros) { this.livros = livros; }

    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(LocalDate dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }

    public LocalDate getDataPrevistaDevolucao() { return dataPrevistaDevolucao; }
    public void setDataPrevistaDevolucao(LocalDate dataPrevistaDevolucao) { 
        this.dataPrevistaDevolucao = dataPrevistaDevolucao; 
    }

    public String getFuncionarioResponsavel() { return funcionarioResponsavel; }
    public void setFuncionarioResponsavel(String funcionarioResponsavel) { 
        this.funcionarioResponsavel = funcionarioResponsavel; 
    }

    public boolean isRenovacaoEspecial() { return renovacaoEspecial; }
    public void setRenovacaoEspecial(boolean renovacaoEspecial) { this.renovacaoEspecial = renovacaoEspecial; }

    public boolean isAprovadaSupervisor() { return aprovadaSupervisor; }
    public void setAprovadaSupervisor(boolean aprovadaSupervisor) { this.aprovadaSupervisor = aprovadaSupervisor; }

    public String getSupervisorResponsavel() { return supervisorResponsavel; }
    public void setSupervisorResponsavel(String supervisorResponsavel) { 
        this.supervisorResponsavel = supervisorResponsavel; 
    }

    public boolean isAtrasada() {
        return LocalDate.now().isAfter(dataPrevistaDevolucao);
    }

    public void aprovarRenovacaoEspecial(String supervisorResponsavel) {
        this.renovacaoEspecial = true;
        this.aprovadaSupervisor = true;
        this.supervisorResponsavel = supervisorResponsavel;
    }

    @Override
    public String toString() {
        return "Requisição #" + id + " - " + aluno.getNomeCompleto() + 
               " (" + livros.size() + " livros) - " + 
               (isAtrasada() ? "ATRASADA" : "Em dia");
    }
}
