package Sistema_de_Agendamento_Médico_refactor_1;

import java.util.Scanner;

public class ex_001 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== SISTEMA DE AGENDAMENTO MÉDICO ===");

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Especialidade desejada: ");
        String especialidade = sc.nextLine();

        AgendamentoMedico consulta =
                new AgendamentoMedico(cpf, nome, especialidade);

        System.out.println("\nStatus do cadastro:");
        System.out.println("1 - CADASTRADO");
        System.out.println("2 - NAO_CADASTRADO");
        System.out.println("3 - BLOQUEADO");
        System.out.print("Escolha: ");

        int opCadastro = sc.nextInt();

        switch (opCadastro) {
            case 1:
                consulta.setStatusCadastro(StatusCadastro.CADASTRADO);
                break;
            case 2:
                consulta.setStatusCadastro(StatusCadastro.NAO_CADASTRADO);
                break;
            default:
                consulta.setStatusCadastro(StatusCadastro.BLOQUEADO);
        }

        if (consulta.getStatusCadastro() != StatusCadastro.CADASTRADO) {
            consulta.agendarConsulta();
            sc.close();
            return;
        }

        System.out.println("\nHorários disponíveis:");
        System.out.println("1 - 08:00");
        System.out.println("2 - 10:00");
        System.out.println("3 - 14:00");

        System.out.print("Escolha um horário: ");
        int horarioEscolhido = sc.nextInt();

        System.out.println("\nStatus do horário:");
        System.out.println("1 - DISPONIVEL");
        System.out.println("2 - OCUPADO");
        System.out.println("3 - EM_ANALISE");
        System.out.print("Escolha: ");

        int opHorario = sc.nextInt();

        switch (opHorario) {
            case 1:
                consulta.setStatusHorario(StatusHorario.DISPONIVEL);
                break;
            case 2:
                consulta.setStatusHorario(StatusHorario.OCUPADO);
                break;
            default:
                consulta.setStatusHorario(StatusHorario.EM_ANALISE);
        }

        System.out.println();
        consulta.agendarConsulta();

        sc.close();
    }
}