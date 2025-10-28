# Sistema de Gerenciamento de Biblioteca Universitária

## Descrição do Projeto

Sistema completo de gerenciamento de empréstimos para uma Biblioteca Universitária, desenvolvido em Java utilizando as Collections Framework. O sistema permite que funcionários da biblioteca gerenciem empréstimos e devoluções de livros pelos alunos, incluindo controle de conferência, fila de atendimento e aprovação de renovações especiais.

## Funcionalidades Principais

### Cadastros
- **Alunos**: RA, nome completo, curso, telefone, email institucional e endereço
- **Livros**: título, autor, ano de publicação, ISBN, categoria, exemplares disponíveis e editora
- **Editoras**: nome, CNPJ e endereço completo
- **Unidades da Biblioteca**: CNPJ, nome da unidade, endereço e responsável local

### Operações
- **Empréstimos**: Registro de requisições com data de empréstimo e devolução prevista
- **Devoluções**: Controle de devolução com sistema de conferência
- **Fila de Atendimento**: Organização do atendimento aos alunos
- **Renovações Especiais**: Aprovação pelo bibliotecário supervisor
- **Relatórios**: Histórico de empréstimos, alunos em atraso e livros mais solicitados

## Arquitetura do Sistema

### Estrutura de Pastas
```
src/
├── model/           # Classes de modelo de dados
│   ├── Aluno.java
│   ├── Livro.java
│   ├── Editora.java
│   ├── UnidadeBiblioteca.java
│   ├── RequisicaoEmprestimo.java
│   ├── Devolucao.java
│   └── Endereco.java
├── service/         # Lógica de negócio
│   └── SistemaBiblioteca.java
├── main/           # Aplicação principal
│   └── BibliotecaApp.java
└── App.java        # Ponto de entrada
```

### Collections Utilizadas

| Collection | Implementação | Uso no Sistema |
|------------|---------------|----------------|
| **List** | ArrayList | Armazenamento de alunos, livros, editoras, unidades, requisições e devoluções |
| **Stack** | Stack | Controle dos livros devolvidos aguardando conferência |
| **Queue** | LinkedList | Fila de atendimento dos alunos |
| **Map** | HashMap | Associação de alunos e seus empréstimos ativos por RA |
| **Set** | HashSet | Armazenamento de categorias únicas de livros |

## Como Executar

### Pré-requisitos
- Java 8 ou superior
- Compilador Java (javac)

### Compilação e Execução

1. **Compilar o projeto:**
```bash
cd src
javac -d ../bin model/*.java service/*.java main/*.java App.java
```

2. **Executar a aplicação:**
```bash
cd ../bin
java App
```

### Saída Esperada
```
=== SISTEMA DE GERENCIAMENTO DE BIBLIOTECA UNIVERSITÁRIA ===

1. INICIALIZANDO DADOS DO SISTEMA...
Dados inicializados com sucesso!

2. DEMONSTRANDO FUNCIONALIDADES DO SISTEMA...

2.1 REALIZANDO EMPRÉSTIMOS:
Empréstimo realizado: Requisição #1 - Pedro Oliveira (2 livros) - Em dia
Empréstimo realizado: Requisição #2 - Mariana Santos (1 livros) - Em dia

2.2 GERENCIANDO FILA DE ATENDIMENTO:
Alunos adicionados à fila de atendimento
Próximo atendimento: Pedro Oliveira (RA: 2023001) - Ciência da Computação

2.3 REALIZANDO DEVOLUÇÕES:
Devolução realizada: Devolução #1 - Pedro Oliveira (2 livros) - Aguardando conferência

2.4 CONFERINDO LIVROS DEVOLVIDOS:
Conferência realizada

2.5 APROVANDO RENOVAÇÃO ESPECIAL:
Renovação especial aprovada

2.6 GERANDO RELATÓRIOS:
Alunos cadastrados: 2
Livros cadastrados: 3
Editoras cadastradas: 1
Unidades cadastradas: 1
Requisições de empréstimo: 2
Devoluções realizadas: 1

=== DEMONSTRAÇÃO CONCLUÍDA COM SUCESSO! ===
```

## Classes Principais

### Modelo de Dados

#### Aluno
- Representa um estudante da universidade
- Contém informações pessoais e acadêmicas
- Identificado unicamente pelo RA (Registro Acadêmico)

#### Livro
- Representa um livro do acervo
- Controla disponibilidade de exemplares
- Vinculado a uma editora específica

#### RequisicaoEmprestimo
- Registra uma solicitação de empréstimo
- Pode conter múltiplos livros
- Controla datas e aprovações especiais

#### Devolucao
- Registra a devolução de livros
- Inclui sistema de conferência
- Permite observações sobre o estado dos livros

### Serviços

#### SistemaBiblioteca
- Classe principal que gerencia todas as operações
- Implementa todas as funcionalidades do sistema
- Utiliza as Collections para organização eficiente dos dados

## Funcionalidades Detalhadas

### Sistema de Empréstimos
- Validação de disponibilidade de livros
- Controle automático de exemplares
- Registro de funcionário responsável
- Data de devolução calculada automaticamente (15 dias)

### Sistema de Conferência
- Livros devolvidos são colocados em uma pilha (Stack)
- Conferência sequencial dos livros
- Registro de observações sobre o estado

### Fila de Atendimento
- Alunos são organizados em fila (Queue)
- Atendimento por ordem de chegada
- Controle de fluxo de atendimento

### Renovações Especiais
- Aprovação obrigatória pelo supervisor
- Extensão do prazo de devolução
- Registro do supervisor responsável

### Relatórios e Consultas
- Alunos com empréstimos em atraso
- Livros mais solicitados
- Empréstimos ativos por aluno
- Categorias de livros disponíveis

## Padrões de Design Utilizados

### Normalização de Dados
- Endereços armazenados em estrutura separada e reutilizável
- Relacionamentos bem definidos entre entidades

### Encapsulamento
- Todos os atributos privados com métodos getter/setter
- Validações nos métodos de negócio

### Reutilização de Código
- Estrutura de endereço compartilhada entre diferentes entidades
- Métodos utilitários para operações comuns

## Exemplo de Uso

```java
// Criar sistema
SistemaBiblioteca sistema = new SistemaBiblioteca();

// Cadastrar aluno
Endereco endereco = new Endereco("Rua A", "123", "", "Centro", "São Paulo", "SP", "01234-567");
Aluno aluno = new Aluno("2023001", "João Silva", "Ciência da Computação", 
                        "11987654321", "joao@universidade.edu.br", endereco);
sistema.cadastrarAluno(aluno);

// Realizar empréstimo
List<Livro> livros = Arrays.asList(livro1, livro2);
RequisicaoEmprestimo emprestimo = sistema.realizarEmprestimo(aluno, livros, "Funcionário João");

// Adicionar à fila de atendimento
sistema.adicionarFilaAtendimento(aluno);

// Realizar devolução
Devolucao devolucao = sistema.realizarDevolucao(emprestimo, "Funcionário Maria");

// Conferir livros
sistema.conferirLivrosDevolvidos("Supervisor", "Livros em perfeito estado");
```

## Características Técnicas

- **Linguagem**: Java
- **Collections Framework**: ArrayList, LinkedList, Stack, HashMap, HashSet
- **Padrões**: Modelo de domínio, encapsulamento, normalização
- **Estrutura**: Arquitetura em camadas (model, service, main)
- **Validações**: Controle de disponibilidade e integridade dos dados

## Licença

Este projeto foi desenvolvido como trabalho acadêmico para demonstração do uso das Collections Framework do Java.

## Desenvolvido por

Sistema desenvolvido para demonstrar o uso eficiente das Collections do Java em um cenário real de gerenciamento de biblioteca universitária.
