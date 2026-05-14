package br.edu.instituicao.main;

import java.util.Scanner;

import br.edu.instituicao.factory.PessoaFactory;
import br.edu.instituicao.model.Aluno;
import br.edu.instituicao.model.Pessoa;
import br.edu.instituicao.model.Professor;
import br.edu.instituicao.service.RelatorioAcademico;
import br.edu.instituicao.service.Secretaria;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Secretaria secretaria =
                Secretaria.getInstance();

        int opcao;

        do {

            System.out.println(
                    "\n===== SISTEMA ACADÊMICO ====="
            );

            System.out.println(
                    "1 - Cadastrar Aluno"
            );

            System.out.println(
                    "2 - Cadastrar Professor/Coordenador"
            );

            System.out.println(
                    "3 - Lançar Nota"
            );

            System.out.println(
                    "4 - Listar Pessoas"
            );

            System.out.println(
                    "5 - Exibir Média Geral"
            );

            System.out.println(
                    "6 - Login Administrativo"
            );

            System.out.println(
                    "0 - Sair"
            );

            System.out.print("Escolha: ");

            opcao = sc.nextInt();

            sc.nextLine();

            switch(opcao) {

                case 1:

                    System.out.print("Nome: ");
                    String nomeAluno =
                            sc.nextLine();

                    System.out.print("CPF: ");
                    String cpfAluno =
                            sc.nextLine();

                    System.out.print("Email: ");
                    String emailAluno =
                            sc.nextLine();

                    System.out.print("Matrícula: ");
                    String matricula =
                            sc.nextLine();

                    Pessoa aluno =
                            PessoaFactory.criarPessoa(
                                    "ALUNO",
                                    nomeAluno,
                                    cpfAluno,
                                    emailAluno,
                                    matricula,
                                    null
                            );

                    secretaria.cadastrarPessoa(
                            aluno
                    );

                    System.out.println(
                            "Aluno cadastrado!"
                    );

                    break;

                case 2:

                    System.out.println(
                            "1 - Professor"
                    );

                    System.out.println(
                            "2 - Coordenador"
                    );

                    int tipo = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Nome: ");
                    String nomeProf =
                            sc.nextLine();

                    System.out.print("CPF: ");
                    String cpfProf =
                            sc.nextLine();

                    System.out.print("Email: ");
                    String emailProf =
                            sc.nextLine();

                    System.out.print("SIAPE: ");
                    String siape =
                            sc.nextLine();

                    System.out.print("Senha: ");
                    String senha =
                            sc.nextLine();

                    Pessoa pessoa;

                    if(tipo == 1) {

                        pessoa =
                                PessoaFactory.criarPessoa(
                                        "PROFESSOR",
                                        nomeProf,
                                        cpfProf,
                                        emailProf,
                                        siape,
                                        senha
                                );

                    } else {

                        pessoa =
                                PessoaFactory.criarPessoa(
                                        "COORDENADOR",
                                        nomeProf,
                                        cpfProf,
                                        emailProf,
                                        siape,
                                        senha
                                );
                    }

                    secretaria.cadastrarPessoa(
                            pessoa
                    );

                    System.out.println(
                            "Cadastro realizado!"
                    );

                    break;

                case 3:

                    System.out.print(
                            "Digite a matrícula do aluno: "
                    );

                    String busca =
                            sc.nextLine();

                    Aluno alunoEncontrado =
                            secretaria.buscarAluno(
                                    busca
                            );

                    if(alunoEncontrado != null) {

                        System.out.print(
                                "Digite a nota: "
                        );

                        double nota =
                                sc.nextDouble();

                        alunoEncontrado
                                .adicionarNota(nota);

                        System.out.println(
                                "Nota adicionada!"
                        );

                    } else {

                        System.out.println(
                                "Aluno não encontrado."
                        );
                    }

                    break;

                case 4:

                    secretaria.listarPessoas();

                    break;

                case 5:

                    RelatorioAcademico relatorio =
                            new RelatorioAcademico();

                    for(Pessoa p :
                            secretaria.getPessoas()) {

                        if(p instanceof Aluno) {

                            relatorio.adicionarDados(
                                    (Aluno) p
                            );
                        }
                    }

                    System.out.println(
                            "Média Geral: "
                                    + relatorio
                                    .calcularMediaGeral()
                    );

                    break;

                case 6:

                    System.out.print(
                            "Digite o SIAPE: "
                    );

                    String siapeBusca =
                            sc.nextLine();

                    System.out.print(
                            "Digite a senha: "
                    );

                    String senhaLogin =
                            sc.nextLine();

                    boolean acesso = false;

                    for(Pessoa p :
                            secretaria.getPessoas()) {

                        if(p instanceof Professor) {

                            Professor prof =
                                    (Professor) p;

                            if(prof.getSiape()
                                    .equals(siapeBusca)
                                    &&
                                    prof.login(
                                            senhaLogin
                                    )) {

                                acesso = true;

                                break;
                            }
                        }
                    }

                    if(acesso) {

                        System.out.println(
                                "Login realizado com sucesso!"
                        );

                    } else {

                        System.out.println(
                                "Acesso negado."
                        );
                    }

                    break;

                case 0:

                    System.out.println(
                            "Sistema encerrado."
                    );

                    break;

                default:

                    System.out.println(
                            "Opção inválida."
                    );
            }

        } while(opcao != 0);

        sc.close();
    }
}