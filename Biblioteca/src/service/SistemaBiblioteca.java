package service;

import model.*;
import java.time.LocalDate;
import java.util.*;

public class SistemaBiblioteca {
    private List<Aluno> alunos;
    private List<Livro> livros;
    private List<Editora> editoras;
    private List<UnidadeBiblioteca> unidades;
    private List<RequisicaoEmprestimo> requisicoes;
    private List<Devolucao> devolucoes;
    private Stack<Livro> livrosConferencia;
    private Queue<Aluno> filaAtendimento;
    private Map<String, List<RequisicaoEmprestimo>> emprestimosPorAluno;
    private Set<String> categoriasLivros;
    private int proximoIdRequisicao;
    private int proximoIdDevolucao;

    public SistemaBiblioteca() {
        this.alunos = new ArrayList<>();
        this.livros = new ArrayList<>();
        this.editoras = new ArrayList<>();
        this.unidades = new ArrayList<>();
        this.requisicoes = new ArrayList<>();
        this.devolucoes = new ArrayList<>();
        this.livrosConferencia = new Stack<>();
        this.filaAtendimento = new LinkedList<>();
        this.emprestimosPorAluno = new HashMap<>();
        this.categoriasLivros = new HashSet<>();
        this.proximoIdRequisicao = 1;
        this.proximoIdDevolucao = 1;
    }

    public void cadastrarAluno(Aluno aluno) {
        alunos.add(aluno);
        emprestimosPorAluno.put(aluno.getRa(), new ArrayList<>());
    }

    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
        categoriasLivros.add(livro.getCategoria());
    }

    public void cadastrarEditora(Editora editora) {
        editoras.add(editora);
    }

    public void cadastrarUnidade(UnidadeBiblioteca unidade) {
        unidades.add(unidade);
    }

    public RequisicaoEmprestimo realizarEmprestimo(Aluno aluno, List<Livro> livrosSolicitados, 
                                                  String funcionarioResponsavel) {
        if (!alunos.contains(aluno)) {
            throw new IllegalArgumentException("Aluno não cadastrado no sistema");
        }

        for (Livro livro : livrosSolicitados) {
            if (!livro.isDisponivel()) {
                throw new IllegalArgumentException("Livro " + livro.getTitulo() + " não disponível");
            }
        }

        LocalDate dataEmprestimo = LocalDate.now();
        LocalDate dataPrevistaDevolucao = dataEmprestimo.plusDays(15);

        RequisicaoEmprestimo requisicao = new RequisicaoEmprestimo(
            proximoIdRequisicao++, aluno, livrosSolicitados, 
            dataEmprestimo, dataPrevistaDevolucao, funcionarioResponsavel
        );

        for (Livro livro : livrosSolicitados) {
            livro.emprestar();
        }

        requisicoes.add(requisicao);
        emprestimosPorAluno.get(aluno.getRa()).add(requisicao);

        return requisicao;
    }

    public Devolucao realizarDevolucao(RequisicaoEmprestimo requisicao, String funcionarioResponsavel) {
        Devolucao devolucao = new Devolucao(
            proximoIdDevolucao++, requisicao, LocalDate.now(), funcionarioResponsavel
        );

        for (Livro livro : requisicao.getLivros()) {
            livro.devolver();
            livrosConferencia.push(livro);
        }

        devolucoes.add(devolucao);
        emprestimosPorAluno.get(requisicao.getAluno().getRa()).remove(requisicao);

        return devolucao;
    }

    public void conferirLivrosDevolvidos(String funcionarioResponsavel, String observacoes) {
        while (!livrosConferencia.isEmpty()) {
            Livro livro = livrosConferencia.pop();
            Devolucao devolucao = encontrarDevolucaoPorLivro(livro);
            if (devolucao != null) {
                devolucao.conferir(observacoes);
            }
        }
    }

    private Devolucao encontrarDevolucaoPorLivro(Livro livro) {
        for (Devolucao devolucao : devolucoes) {
            if (devolucao.getRequisicao().getLivros().contains(livro) && !devolucao.isConferida()) {
                return devolucao;
            }
        }
        return null;
    }

    public void adicionarFilaAtendimento(Aluno aluno) {
        filaAtendimento.offer(aluno);
    }

    public Aluno proximoAtendimento() {
        return filaAtendimento.poll();
    }

    public void aprovarRenovacaoEspecial(RequisicaoEmprestimo requisicao, String supervisorResponsavel) {
        requisicao.aprovarRenovacaoEspecial(supervisorResponsavel);
        requisicao.setDataPrevistaDevolucao(LocalDate.now().plusDays(30));
    }

    public List<Aluno> alunosComAtraso() {
        List<Aluno> alunosAtrasados = new ArrayList<>();
        for (RequisicaoEmprestimo requisicao : requisicoes) {
            if (requisicao.isAtrasada() && emprestimosPorAluno.get(requisicao.getAluno().getRa()).contains(requisicao)) {
                alunosAtrasados.add(requisicao.getAluno());
            }
        }
        return alunosAtrasados;
    }

    public Map<String, Integer> livrosMaisSolicitados() {
        Map<String, Integer> contagemLivros = new HashMap<>();
        for (RequisicaoEmprestimo requisicao : requisicoes) {
            for (Livro livro : requisicao.getLivros()) {
                contagemLivros.put(livro.getTitulo(), 
                    contagemLivros.getOrDefault(livro.getTitulo(), 0) + 1);
            }
        }
        return contagemLivros;
    }

    public List<RequisicaoEmprestimo> getEmprestimosAtivosPorAluno(String ra) {
        return emprestimosPorAluno.getOrDefault(ra, new ArrayList<>());
    }

    public List<Aluno> getAlunos() { return alunos; }
    public List<Livro> getLivros() { return livros; }
    public List<Editora> getEditoras() { return editoras; }
    public List<UnidadeBiblioteca> getUnidades() { return unidades; }
    public List<RequisicaoEmprestimo> getRequisicoes() { return requisicoes; }
    public List<Devolucao> getDevolucoes() { return devolucoes; }
    public Stack<Livro> getLivrosConferencia() { return livrosConferencia; }
    public Queue<Aluno> getFilaAtendimento() { return filaAtendimento; }
    public Set<String> getCategoriasLivros() { return categoriasLivros; }
}
