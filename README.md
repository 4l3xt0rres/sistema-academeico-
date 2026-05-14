# Sistema Acadêmico Orientado a Objetos

Projeto desenvolvido em Java com foco na aplicação prática dos principais conceitos de Programação Orientada a Objetos (POO), incluindo abstração, herança, encapsulamento, polimorfismo, interfaces e estruturas dinâmicas.

O sistema simula o gerenciamento acadêmico de uma instituição de ensino, permitindo cadastro de alunos, professores e coordenadores, lançamento de notas, autenticação administrativa e geração de relatórios acadêmicos.

Além dos conceitos fundamentais de POO, o projeto também aplica os padrões de projeto Singleton e Factory Method.

---

# Funcionalidades

- Cadastro de alunos
- Cadastro de professores
- Cadastro de coordenadores
- Lançamento de notas
- Cálculo de média geral
- Login administrativo
- Listagem da comunidade acadêmica

---

# Estrutura do Projeto

```text
src/
└── br/
    └── edu/
        └── instituicao/
            ├── model/
            ├── interfaces/
            ├── service/
            ├── factory/
            └── main/

# Órfão Utilizado

Java
IntelliJ IDEA
Programação Orientada a Objetos
Padrões de projeto

# bolsos Aplicados
Conceito	aplicação
Abstração	Classe abstrata Pessoa
Herança	Aluno, Professor e Coordenador herdam de Pessoa
Encapsulamento	Atributos privados com getters e setters
Polimorfismo	Relatório trabalhado com objetos Avaliavel
Interfaces	Avaliavel e Autenticavel
Singleton	Secretaria possui instância única
Método de fábrica	Criação centralizada de pessoas
Estruturas Dinâmicas	Uso de ArrayList

# Como Executar
Abra o projeto na IDE.
Executar uma classe:
Main.java
Utilize o menu interativo no console.
Justificativa da Classe Abstrata Pessoa

A classe Pessoa foi definida como abstrata porque ela representa apenas uma estrutura genérica de indivíduos do sistema.

Não faz sentido criar diretamente um objeto do tipo Pessoa, pois todo cadastro será obrigatoriamente um Aluno, Professor ou Coordenador.

A abstração permite a reutilização de código e evita instanciações indevidas.

Exemplo de Execução
===== SISTEMA ACADÊMICO =====

1 - Cadastrar Aluno
2 - Cadastrar Professor/Coordenador
3 - Lançar Nota
4 - Listar Pessoas
5 - Exibir Média Geral
6 - Login Administrativo
0 - Sair
Autor

Projeto desenvolvido para fins acadêmicos na disciplina de Programação Orientada a Objetos.