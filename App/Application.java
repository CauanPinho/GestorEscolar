package App;

import entities.Aluno;
import entities.Instrutor;
import entities.Pessoa;
import entities.Curso;
import entities.Turma;
import entities.Matricula;
import Enums.NivelCurso;
import Enums.StatusMatricula;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Application {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Aluno> alunos = new ArrayList<>();
        List<Instrutor> instrutores = new ArrayList<>();
        List<Curso> cursos = new ArrayList<>();
        List<Turma> turmas = new ArrayList<>();
        List<Matricula> matriculas = new ArrayList<>();

        boolean running = true;

        while (running) {
            System.out.println("\n===== GESTOR ESCOLAR =====");
            System.out.println("1 - Gerenciar Alunos");
            System.out.println("2 - Gerenciar Instrutores");
            System.out.println("3 - Gerenciar Cursos");
            System.out.println("4 - Gerenciar Turmas");
            System.out.println("5 - Gerenciar Matrículas");
            System.out.println("6 - Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = lerInt(sc);

            switch (opcao) {
                case 1:
                    menuAlunos(sc, alunos);
                    break;
                case 2:
                    menuInstrutores(sc, instrutores);
                    break;
                case 3:
                    menuCursos(sc, cursos, instrutores);
                    break;
                case 4:
                    menuTurmas(sc, turmas, cursos, instrutores, alunos);
                    break;
                case 5:
                    menuMatriculas(sc, matriculas, alunos, cursos, turmas);
                    break;
                case 6:
                    running = false;
                    System.out.println("Encerrando o sistema... Até mais!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }

        sc.close();
    }

    // ============================
    // MENU ALUNOS
    // ============================

    private static void menuAlunos(Scanner sc, List<Aluno> alunos) {
        boolean back = false;

        while (!back) {
            System.out.println("\n=== MENU ALUNOS ===");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Buscar aluno por ID");
            System.out.println("4 - Voltar");
            System.out.print("Escolha uma opção: ");

            int opcao = lerInt(sc);

            switch (opcao) {
                case 1:
                    cadastrarAluno(sc, alunos);
                    break;
                case 2:
                    listarPessoas(alunos);
                    break;
                case 3:
                    buscarAlunoPorIdMenu(sc, alunos);
                    break;
                case 4:
                    back = true;
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private static void cadastrarAluno(Scanner sc, List<Aluno> alunos) {
        System.out.println("\n=== CADASTRAR ALUNO ===");

        System.out.print("ID: ");
        int id = lerInt(sc);

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Telefone: ");
        String telefone = sc.nextLine();

        System.out.print("Data de cadastro (AAAA-MM-DD): ");
        String dataTexto = sc.nextLine();
        LocalDate dataCadastro = LocalDate.parse(dataTexto);

        Aluno aluno = new Aluno(id, nome, email, telefone, dataCadastro);
        alunos.add(aluno);

        System.out.println("Aluno cadastrado com sucesso!");
    }

    private static void buscarAlunoPorIdMenu(Scanner sc, List<Aluno> alunos) {
        System.out.print("\nDigite o ID do aluno: ");
        int id = lerInt(sc);

        Aluno aluno = buscarAlunoPorId(alunos, id);
        if (aluno == null) {
            System.out.println("Aluno não encontrado.");
        } else {
            System.out.println(aluno);
        }
    }

    // ============================
    // MENU INSTRUTORES
    // ============================

    private static void menuInstrutores(Scanner sc, List<Instrutor> instrutores) {
        boolean back = false;

        while (!back) {
            System.out.println("\n=== MENU INSTRUTORES ===");
            System.out.println("1 - Cadastrar instrutor");
            System.out.println("2 - Listar instrutores");
            System.out.println("3 - Buscar instrutor por ID");
            System.out.println("4 - Voltar");
            System.out.print("Escolha uma opção: ");

            int opcao = lerInt(sc);

            switch (opcao) {
                case 1:
                    cadastrarInstrutor(sc, instrutores);
                    break;
                case 2:
                    listarPessoas(instrutores);
                    break;
                case 3:
                    buscarInstrutorPorIdMenu(sc, instrutores);
                    break;
                case 4:
                    back = true;
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private static void cadastrarInstrutor(Scanner sc, List<Instrutor> instrutores) {
        System.out.println("\n=== CADASTRAR INSTRUTOR ===");

        System.out.print("ID: ");
        int id = lerInt(sc);

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Telefone: ");
        String telefone = sc.nextLine();

        System.out.print("Especialidade: ");
        String especialidade = sc.nextLine();

        System.out.print("Valor/Hora: ");
        double valorHora = lerDouble(sc);

        Instrutor instrutor = new Instrutor(id, nome, email, telefone, especialidade, valorHora);
        instrutores.add(instrutor);

        System.out.println("Instrutor cadastrado com sucesso!");
    }

    private static void buscarInstrutorPorIdMenu(Scanner sc, List<Instrutor> instrutores) {
        System.out.print("\nDigite o ID do instrutor: ");
        int id = lerInt(sc);

        Instrutor instrutor = buscarInstrutorPorId(instrutores, id);
        if (instrutor == null) {
            System.out.println("Instrutor não encontrado.");
        } else {
            System.out.println(instrutor);
        }
    }

    // ============================
    // MENU CURSOS
    // ============================

    private static void menuCursos(Scanner sc, List<Curso> cursos, List<Instrutor> instrutores) {
        boolean back = false;

        while (!back) {
            System.out.println("\n=== MENU CURSOS ===");
            System.out.println("1 - Cadastrar curso");
            System.out.println("2 - Listar cursos");
            System.out.println("3 - Voltar");
            System.out.print("Escolha uma opção: ");

            int opcao = lerInt(sc);

            switch (opcao) {
                case 1:
                    cadastrarCurso(sc, cursos, instrutores);
                    break;
                case 2:
                    listarCursos(cursos);
                    break;
                case 3:
                    back = true;
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private static void cadastrarCurso(Scanner sc, List<Curso> cursos, List<Instrutor> instrutores) {
        System.out.println("\n=== CADASTRAR CURSO ===");

        System.out.print("ID: ");
        int id = lerInt(sc);

        System.out.print("Nome do curso: ");
        String nome = sc.nextLine();

        System.out.print("Descrição: ");
        String descricao = sc.nextLine();

        System.out.println("Nível do curso:");
        System.out.println("1 - BÁSICO");
        System.out.println("2 - INTERMEDIÁRIO");
        System.out.println("3 - AVANÇADO");
        System.out.print("Escolha: ");
        int opcNivel = lerInt(sc);

        NivelCurso nivel;
        switch (opcNivel) {
            case 1:
                nivel = NivelCurso.BASICO;
                break;
            case 2:
                nivel = NivelCurso.INTERMEDIARIO;
                break;
            case 3:
                nivel = NivelCurso.AVANCADO;
                break;
            default:
                System.out.println("Nível inválido, usando BÁSICO por padrão.");
                nivel = NivelCurso.BASICO;
        }

        System.out.print("ID do instrutor responsável: ");
        int idInstrutor = lerInt(sc);

        Instrutor instrutor = buscarInstrutorPorId(instrutores, idInstrutor);
        if (instrutor == null) {
            System.out.println("Instrutor não encontrado. Curso não será cadastrado.");
            return;
        }

        Curso curso = new Curso(id, nome, descricao, nivel, instrutor);
        cursos.add(curso);

        System.out.println("Curso cadastrado com sucesso!");
    }

    private static void listarCursos(List<Curso> cursos) {
        System.out.println("\n=== CURSOS CADASTRADOS ===");
        if (cursos.isEmpty()) {
            System.out.println("Nenhum curso cadastrado.");
        } else {
            for (Curso c : cursos) {
                System.out.println(c);
            }
        }
    }

    // ============================
    // MENU TURMAS
    // ============================

    private static void menuTurmas(Scanner sc,
                                   List<Turma> turmas,
                                   List<Curso> cursos,
                                   List<Instrutor> instrutores,
                                   List<Aluno> alunos) {

        boolean back = false;

        while (!back) {
            System.out.println("\n=== MENU TURMAS ===");
            System.out.println("1 - Cadastrar turma");
            System.out.println("2 - Listar turmas");
            System.out.println("3 - Adicionar aluno em turma");
            System.out.println("4 - Remover aluno de turma");
            System.out.println("5 - Voltar");
            System.out.print("Escolha uma opção: ");

            int opcao = lerInt(sc);

            switch (opcao) {
                case 1:
                    cadastrarTurma(sc, turmas, cursos, instrutores);
                    break;
                case 2:
                    listarTurmas(turmas);
                    break;
                case 3:
                    adicionarAlunoEmTurma(sc, turmas, alunos);
                    break;
                case 4:
                    removerAlunoDeTurma(sc, turmas);
                    break;
                case 5:
                    back = true;
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private static void cadastrarTurma(Scanner sc,
                                       List<Turma> turmas,
                                       List<Curso> cursos,
                                       List<Instrutor> instrutores) {

        System.out.println("\n=== CADASTRAR TURMA ===");

        System.out.print("ID da turma: ");
        int id = lerInt(sc);

        System.out.print("ID do curso: ");
        int idCurso = lerInt(sc);
        Curso curso = buscarCursoPorId(cursos, idCurso);
        if (curso == null) {
            System.out.println("Curso não encontrado. Turma não será cadastrada.");
            return;
        }

        System.out.print("ID do instrutor: ");
        int idInstrutor = lerInt(sc);
        Instrutor instrutor = buscarInstrutorPorId(instrutores, idInstrutor);
        if (instrutor == null) {
            System.out.println("Instrutor não encontrado. Turma não será cadastrada.");
            return;
        }

        System.out.print("Data de início (AAAA-MM-DD): ");
        String inicioTxt = sc.nextLine();
        LocalDate dataInicio = LocalDate.parse(inicioTxt);

        System.out.print("Data de fim (AAAA-MM-DD): ");
        String fimTxt = sc.nextLine();
        LocalDate dataFim = LocalDate.parse(fimTxt);

        System.out.print("Capacidade máxima: ");
        int capacidade = lerInt(sc);

        Turma turma = new Turma(id, curso, instrutor, dataInicio, dataFim, capacidade);
        turmas.add(turma);

        System.out.println("Turma cadastrada com sucesso!");
    }

    private static void listarTurmas(List<Turma> turmas) {
        System.out.println("\n=== TURMAS CADASTRADAS ===");
        if (turmas.isEmpty()) {
            System.out.println("Nenhuma turma cadastrada.");
        } else {
            for (Turma t : turmas) {
                System.out.println(t);
            }
        }
    }

    private static void adicionarAlunoEmTurma(Scanner sc,
                                              List<Turma> turmas,
                                              List<Aluno> alunos) {

        System.out.print("\nID da turma: ");
        int idTurma = lerInt(sc);
        Turma turma = buscarTurmaPorId(turmas, idTurma);
        if (turma == null) {
            System.out.println("Turma não encontrada.");
            return;
        }

        System.out.print("ID do aluno: ");
        int idAluno = lerInt(sc);
        Aluno aluno = buscarAlunoPorId(alunos, idAluno);
        if (aluno == null) {
            System.out.println("Aluno não encontrado.");
            return;
        }

        boolean ok = turma.adicionarAluno(aluno);
        if (ok) {
            System.out.println("Aluno adicionado à turma com sucesso!");
        } else {
            System.out.println("Não foi possível adicionar o aluno (turma cheia ou aluno já está nela).");
        }
    }

    private static void removerAlunoDeTurma(Scanner sc, List<Turma> turmas) {
        System.out.print("\nID da turma: ");
        int idTurma = lerInt(sc);
        Turma turma = buscarTurmaPorId(turmas, idTurma);
        if (turma == null) {
            System.out.println("Turma não encontrada.");
            return;
        }

        System.out.print("ID do aluno para remover: ");
        int idAluno = lerInt(sc);

        boolean ok = turma.removerAlunoPorId(idAluno);
        if (ok) {
            System.out.println("Aluno removido da turma com sucesso!");
        } else {
            System.out.println("Aluno não encontrado nesta turma.");
        }
    }

    // ============================
    // MENU MATRÍCULAS
    // ============================

    private static void menuMatriculas(Scanner sc,
                                       List<Matricula> matriculas,
                                       List<Aluno> alunos,
                                       List<Curso> cursos,
                                       List<Turma> turmas) {

        boolean back = false;

        while (!back) {
            System.out.println("\n=== MENU MATRÍCULAS ===");
            System.out.println("1 - Cadastrar matrícula");
            System.out.println("2 - Listar matrículas");
            System.out.println("3 - Atualizar status da matrícula");
            System.out.println("4 - Voltar");
            System.out.print("Escolha uma opção: ");

            int opcao = lerInt(sc);

            switch (opcao) {
                case 1:
                    cadastrarMatricula(sc, matriculas, alunos, cursos, turmas);
                    break;
                case 2:
                    listarMatriculas(matriculas);
                    break;
                case 3:
                    atualizarStatusMatricula(sc, matriculas);
                    break;
                case 4:
                    back = true;
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private static void cadastrarMatricula(Scanner sc,
                                           List<Matricula> matriculas,
                                           List<Aluno> alunos,
                                           List<Curso> cursos,
                                           List<Turma> turmas) {

        System.out.println("\n=== CADASTRAR MATRÍCULA ===");

        System.out.print("ID da matrícula: ");
        int id = lerInt(sc);

        System.out.print("ID do aluno: ");
        int idAluno = lerInt(sc);
        Aluno aluno = buscarAlunoPorId(alunos, idAluno);
        if (aluno == null) {
            System.out.println("Aluno não encontrado. Matrícula não será criada.");
            return;
        }

        System.out.print("ID do curso: ");
        int idCurso = lerInt(sc);
        Curso curso = buscarCursoPorId(cursos, idCurso);
        if (curso == null) {
            System.out.println("Curso não encontrado. Matrícula não será criada.");
            return;
        }

        System.out.print("ID da turma (ou 0 para nenhuma): ");
        int idTurma = lerInt(sc);
        Turma turma = null;
        if (idTurma != 0) {
            turma = buscarTurmaPorId(turmas, idTurma);
            if (turma == null) {
                System.out.println("Turma não encontrada. Matrícula seguirá sem turma associada.");
            }
        }

        System.out.print("Data da matrícula (AAAA-MM-DD): ");
        String dataTxt = sc.nextLine();
        LocalDate dataMatricula = LocalDate.parse(dataTxt);

        System.out.print("Valor da matrícula: ");
        double valor = lerDouble(sc);

        StatusMatricula status = StatusMatricula.ATIVA;

        Matricula matricula = new Matricula(id, aluno, curso, turma, dataMatricula, valor, status);
        matriculas.add(matricula);

        System.out.println("Matrícula cadastrada com sucesso!");
    }

    private static void listarMatriculas(List<Matricula> matriculas) {
        System.out.println("\n=== MATRÍCULAS CADASTRADAS ===");
        if (matriculas.isEmpty()) {
            System.out.println("Nenhuma matrícula cadastrada.");
        } else {
            for (Matricula m : matriculas) {
                System.out.println(m);
            }
        }
    }

    private static void atualizarStatusMatricula(Scanner sc, List<Matricula> matriculas) {
        System.out.print("\nID da matrícula: ");
        int id = lerInt(sc);

        Matricula matricula = buscarMatriculaPorId(matriculas, id);
        if (matricula == null) {
            System.out.println("Matrícula não encontrada.");
            return;
        }

        System.out.println("Status atual: " + matricula.getStatus());
        System.out.println("Novo status:");
        System.out.println("1 - ATIVA");
        System.out.println("2 - CANCELADA");
        System.out.println("3 - CONCLUÍDA");
        System.out.print("Escolha: ");

        int opc = lerInt(sc);

        switch (opc) {
            case 1:
                matricula.ativar();
                break;
            case 2:
                matricula.cancelar();
                break;
            case 3:
                matricula.concluir();
                break;
            default:
                System.out.println("Opção inválida. Status não alterado.");
                return;
        }

        System.out.println("Status atualizado com sucesso!");
    }

    // ============================
    // FUNÇÕES UTILITÁRIAS
    // ============================

    private static int lerInt(Scanner sc) {
        while (true) {
            try {
                int valor = Integer.parseInt(sc.nextLine());
                return valor;
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido. Digite um número inteiro: ");
            }
        }
    }

    private static double lerDouble(Scanner sc) {
        while (true) {
            try {
                double valor = Double.parseDouble(sc.nextLine().replace(",", "."));
                return valor;
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido. Digite um número numérico: ");
            }
        }
    }

    private static void listarPessoas(List<? extends Pessoa> pessoas) {
        System.out.println();
        if (pessoas.isEmpty()) {
            System.out.println("Nenhum registro encontrado.");
        } else {
            for (Pessoa p : pessoas) {
                System.out.println(p);
            }
        }
    }

    private static Aluno buscarAlunoPorId(List<Aluno> alunos, int id) {
        for (Aluno a : alunos) {
            if (a.getId() == id) {
                return a;
            }
        }
        return null;
    }

    private static Instrutor buscarInstrutorPorId(List<Instrutor> instrutores, int id) {
        for (Instrutor i : instrutores) {
            if (i.getId() == id) {
                return i;
            }
        }
        return null;
    }

    private static Curso buscarCursoPorId(List<Curso> cursos, int id) {
        for (Curso c : cursos) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    private static Turma buscarTurmaPorId(List<Turma> turmas, int id) {
        for (Turma t : turmas) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    private static Matricula buscarMatriculaPorId(List<Matricula> matriculas, int id) {
        for (Matricula m : matriculas) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }
}
