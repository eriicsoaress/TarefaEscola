package main;

import model.*;
import service.SistemaBiblioteca;
import java.util.*;

public class BibliotecaApp {
    public static void main(String[] args) {
        SistemaBiblioteca sistema = new SistemaBiblioteca();
        
        System.out.println("=== SISTEMA DE GERENCIAMENTO DE BIBLIOTECA UNIVERSITÁRIA ===\n");
        
        inicializarDados(sistema);
        demonstrarFuncionalidades(sistema);
    }

    private static void inicializarDados(SistemaBiblioteca sistema) {
        System.out.println("1. INICIALIZANDO DADOS DO SISTEMA...");
        
        Endereco enderecoEditora = new Endereco("Rua das Editoras", "123", "Sala 45", 
                                               "Centro", "São Paulo", "SP", "01234-567");
        Editora editora1 = new Editora("Editora Acadêmica", "12.345.678/0001-90", enderecoEditora);
        sistema.cadastrarEditora(editora1);
        
        Endereco enderecoUnidade = new Endereco("Av. Universitária", "1000", "", 
                                               "Campus Central", "São Paulo", "SP", "01234-567");
        UnidadeBiblioteca unidade1 = new UnidadeBiblioteca("98.765.432/0001-10", 
                                                          "Biblioteca Central", 
                                                          enderecoUnidade, 
                                                          "Maria Silva");
        sistema.cadastrarUnidade(unidade1);
        
        Livro livro1 = new Livro("Java para Iniciantes", "João Santos", 2023, 
                                "978-1234567890", "Programação", 3, editora1);
        Livro livro2 = new Livro("Estruturas de Dados", "Ana Costa", 2022, 
                                "978-0987654321", "Programação", 2, editora1);
        Livro livro3 = new Livro("Matemática Discreta", "Carlos Lima", 2021, 
                                "978-1122334455", "Matemática", 1, editora1);
        
        sistema.cadastrarLivro(livro1);
        sistema.cadastrarLivro(livro2);
        sistema.cadastrarLivro(livro3);
        
        Endereco enderecoAluno1 = new Endereco("Rua dos Estudantes", "456", "Apto 12", 
                                              "Vila Nova", "São Paulo", "SP", "04567-890");
        Aluno aluno1 = new Aluno("2023001", "Pedro Oliveira", "Ciência da Computação", 
                                "11987654321", "pedro.oliveira@universidade.edu.br", enderecoAluno1);
        
        Endereco enderecoAluno2 = new Endereco("Av. Estudantil", "789", "", 
                                              "Jardim Universitário", "São Paulo", "SP", "05678-901");
        Aluno aluno2 = new Aluno("2023002", "Mariana Santos", "Engenharia de Software", 
                                "11987654322", "mariana.santos@universidade.edu.br", enderecoAluno2);
        
        sistema.cadastrarAluno(aluno1);
        sistema.cadastrarAluno(aluno2);
        
        System.out.println("✓ Dados inicializados com sucesso!\n");
    }

    private static void demonstrarFuncionalidades(SistemaBiblioteca sistema) {
        System.out.println("2. DEMONSTRANDO FUNCIONALIDADES DO SISTEMA...\n");
        
        demonstrarEmprestimos(sistema);
        demonstrarFilaAtendimento(sistema);
        demonstrarDevolucoes(sistema);
        demonstrarConferencia(sistema);
        demonstrarRenovacaoEspecial(sistema);
        demonstrarRelatorios(sistema);
    }

    private static void demonstrarEmprestimos(SistemaBiblioteca sistema) {
        System.out.println("2.1 REALIZANDO EMPRÉSTIMOS:");
        
        Aluno aluno1 = sistema.getAlunos().get(0);
        List<Livro> livrosSolicitados = Arrays.asList(
            sistema.getLivros().get(0), 
            sistema.getLivros().get(1)
        );
        
        RequisicaoEmprestimo emprestimo1 = sistema.realizarEmprestimo(
            aluno1, livrosSolicitados, "Funcionário João"
        );
        
        System.out.println("✓ Empréstimo realizado: " + emprestimo1);
        System.out.println("  Livros emprestados: " + emprestimo1.getLivros().size());
        System.out.println("  Data prevista devolução: " + emprestimo1.getDataPrevistaDevolucao());
        
        Aluno aluno2 = sistema.getAlunos().get(1);
        List<Livro> livrosSolicitados2 = Arrays.asList(sistema.getLivros().get(2));
        
        RequisicaoEmprestimo emprestimo2 = sistema.realizarEmprestimo(
            aluno2, livrosSolicitados2, "Funcionário Maria"
        );
        
        System.out.println("✓ Empréstimo realizado: " + emprestimo2);
        System.out.println();
    }

    private static void demonstrarFilaAtendimento(SistemaBiblioteca sistema) {
        System.out.println("2.2 GERENCIANDO FILA DE ATENDIMENTO:");
        
        Aluno aluno1 = sistema.getAlunos().get(0);
        Aluno aluno2 = sistema.getAlunos().get(1);
        
        sistema.adicionarFilaAtendimento(aluno1);
        sistema.adicionarFilaAtendimento(aluno2);
        
        System.out.println("✓ Alunos adicionados à fila de atendimento");
        System.out.println("  Tamanho da fila: " + sistema.getFilaAtendimento().size());
        
        Aluno proximo = sistema.proximoAtendimento();
        System.out.println("✓ Próximo atendimento: " + proximo);
        System.out.println("  Fila restante: " + sistema.getFilaAtendimento().size());
        System.out.println();
    }

    private static void demonstrarDevolucoes(SistemaBiblioteca sistema) {
        System.out.println("2.3 REALIZANDO DEVOLUÇÕES:");
        
        RequisicaoEmprestimo emprestimo = sistema.getRequisicoes().get(0);
        Devolucao devolucao = sistema.realizarDevolucao(emprestimo, "Funcionário João");
        
        System.out.println("✓ Devolução realizada: " + devolucao);
        System.out.println("  Livros aguardando conferência: " + sistema.getLivrosConferencia().size());
        System.out.println();
    }

    private static void demonstrarConferencia(SistemaBiblioteca sistema) {
        System.out.println("2.4 CONFERINDO LIVROS DEVOLVIDOS:");
        
        System.out.println("  Livros na pilha de conferência: " + sistema.getLivrosConferencia().size());
        sistema.conferirLivrosDevolvidos("Funcionário Supervisor", "Livros em perfeito estado");
        
        System.out.println("✓ Conferência realizada");
        System.out.println("  Livros conferidos: " + sistema.getDevolucoes().get(0).isConferida());
        System.out.println();
    }

    private static void demonstrarRenovacaoEspecial(SistemaBiblioteca sistema) {
        System.out.println("2.5 APROVANDO RENOVAÇÃO ESPECIAL:");
        
        RequisicaoEmprestimo emprestimo = sistema.getRequisicoes().get(1);
        sistema.aprovarRenovacaoEspecial(emprestimo, "Bibliotecário Supervisor");
        
        System.out.println("✓ Renovação especial aprovada");
        System.out.println("  Renovação especial: " + emprestimo.isRenovacaoEspecial());
        System.out.println("  Aprovada pelo supervisor: " + emprestimo.isAprovadaSupervisor());
        System.out.println("  Nova data de devolução: " + emprestimo.getDataPrevistaDevolucao());
        System.out.println();
    }

    private static void demonstrarRelatorios(SistemaBiblioteca sistema) {
        System.out.println("2.6 GERANDO RELATÓRIOS:");
        
        System.out.println("✓ Alunos cadastrados: " + sistema.getAlunos().size());
        System.out.println("✓ Livros cadastrados: " + sistema.getLivros().size());
        System.out.println("✓ Editoras cadastradas: " + sistema.getEditoras().size());
        System.out.println("✓ Unidades cadastradas: " + sistema.getUnidades().size());
        System.out.println("✓ Requisições de empréstimo: " + sistema.getRequisicoes().size());
        System.out.println("✓ Devoluções realizadas: " + sistema.getDevolucoes().size());
        
        System.out.println("\n✓ Categorias de livros disponíveis:");
        for (String categoria : sistema.getCategoriasLivros()) {
            System.out.println("  - " + categoria);
        }
        
        System.out.println("\n✓ Livros mais solicitados:");
        Map<String, Integer> livrosMaisSolicitados = sistema.livrosMaisSolicitados();
        for (Map.Entry<String, Integer> entry : livrosMaisSolicitados.entrySet()) {
            System.out.println("  - " + entry.getKey() + ": " + entry.getValue() + " empréstimos");
        }
        
        System.out.println("\n✓ Empréstimos ativos por aluno:");
        for (Aluno aluno : sistema.getAlunos()) {
            List<RequisicaoEmprestimo> emprestimosAtivos = sistema.getEmprestimosAtivosPorAluno(aluno.getRa());
            System.out.println("  - " + aluno.getNomeCompleto() + ": " + emprestimosAtivos.size() + " empréstimos ativos");
        }
        
        System.out.println("\n=== DEMONSTRAÇÃO CONCLUÍDA COM SUCESSO! ===");
    }
}
