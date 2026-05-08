# Sistema Acadêmico Orientado a Objetos

## Descrição do Projeto

Este projeto foi desenvolvido como atividade prática da disciplina de Programação Orientada a Objetos (POO).

O sistema simula uma gestão acadêmica simples de uma instituição de ensino, permitindo:

- Cadastro de alunos
- Cadastro de professores e coordenadores
- Lançamento de notas
- Cálculo de média geral
- Login administrativo
- Listagem da comunidade acadêmica

O projeto utiliza os principais conceitos de Programação Orientada a Objetos:

- Abstração
- Herança
- Encapsulamento
- Polimorfismo
- Interfaces
- Estruturas Dinâmicas (ArrayList)

---

# Estrutura do Projeto

```text
src/
└── br/
    └── edu/
        └── instituicao/
            ├── model/
            │   ├── Pessoa.java
            │   ├── Aluno.java
            │   ├── Professor.java
            │   └── Coordenador.java
            │
            ├── interfaces/
            │   ├── Avaliavel.java
            │   └── Autenticavel.java
            │
            ├── service/
            │   ├── RelatorioAcademico.java
            │   └── Secretaria.java
            │
            └── main/
                └── Main.java

Como Executar o Projeto

Requisitos
Java JDK 17 ou superior
IntelliJ IDEA ou VS Code com extensões Java

Passos para execução
Abra o projeto na IDE.
Localize o arquivo:
Main.java

Execute o método:
public static void main(String[] args)

O menu do sistema aparecerá no console.
Explicação da Classe Abstrata Pessoa

A classe Pessoafoi definida como restrita porque representa apenas uma estrutura genérica de um indivíduo dentro do sistema.

Não faz sentido criar diretamente um objeto do tipo Pessoa, pois todo cadastro obrigatoriamente será um:

Aluno
Professor
Coordenador

A abstração foi utilizada para evitar instanciações incorretas e reutilizar atributos e métodos comuns entre as subclasses.

Conceitos de POO Aplicados
Conceito	aplicação
Abstração	Classe abstrata Pessoa
Herança	Aluno, Professor e Coordenador herdam de Pessoa
Encapsulamento	Atributos privados com getters e setters
Polimorfismo	Relatório trabalhado com objetos Avaliavel
Interfaces	Avaliavel e Autenticavel
Estruturas Dinâmicas	Uso de ArrayList
Exemplo de Execução
===== SISTEMA ACADÊMICO =====

1 - Cadastrar Aluno
2 - Cadastrar Professor/Coordenador
3 - Lançar Nota
4 - Listar Pessoas
5 - Exibir Média Geral
6 - Login Administrativo
0 - Sair

Escolha: 1

Nome: Alex
CPF: 123456789
Email: alex@email.com
Matrícula: 2025001

Aluno cadastrado!