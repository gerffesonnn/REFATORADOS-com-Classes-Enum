package Sistema_de_Controle_de_Estacionamento_refector_1;

import java.util.Scanner;

public class ex_001 {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== SISTEMA DE CONTROLE DE ESTACIONAMENTO ===");

        System.out.print("Placa do veículo: ");
        String placa = sc.nextLine();

        System.out.println("\nTipo de veículo:");
        System.out.println("1 - CARRO");
        System.out.println("2 - MOTO");
        System.out.println("3 - CAMINHONETE");
        System.out.print("Escolha: ");
        int opVeiculo = sc.nextInt();

        TipoVeiculo tipoVeiculo;

        if (opVeiculo == 1) {
            tipoVeiculo = TipoVeiculo.CARRO;
        } else if (opVeiculo == 2) {
            tipoVeiculo = TipoVeiculo.MOTO;
        } else {
            tipoVeiculo = TipoVeiculo.CAMINHONETE;
        }

        Estacionamento estacionamento =
                new Estacionamento(placa, tipoVeiculo);

        System.out.println("\nStatus das vagas:");
        System.out.println("1 - DISPONIVEL");
        System.out.println("2 - LOTADO");
        System.out.println("3 - MANUTENCAO");
        System.out.print("Escolha: ");
        int opVaga = sc.nextInt();

        if (opVaga == 1) {
            estacionamento.setStatusVaga(StatusVaga.DISPONIVEL);
        } else if (opVaga == 2) {
            estacionamento.setStatusVaga(StatusVaga.LOTADO);
        } else {
            estacionamento.setStatusVaga(StatusVaga.MANUTENCAO);
        }

        if (estacionamento.getStatusVaga() == StatusVaga.LOTADO) {
            System.out.println("Estacionamento lotado.");
            sc.close();
            return;
        }

        if (estacionamento.getStatusVaga() == StatusVaga.MANUTENCAO) {
            System.out.println("Vagas indisponíveis.");
            sc.close();
            return;
        }

        System.out.println("\nEntrada registrada.");
        System.out.println("Placa: " + estacionamento.getPlaca());
        System.out.println("Tipo: " + estacionamento.getTipoVeiculo());

        System.out.print("\nHoras estacionado: ");
        estacionamento.setHorasEstacionado(sc.nextInt());

        estacionamento.calcularValor();

        System.out.printf("Valor a pagar: R$ %.2f%n",
                estacionamento.getValorTotal());

        System.out.println("\nStatus do pagamento:");
        System.out.println("1 - APROVADO");
        System.out.println("2 - RECUSADO");
        System.out.println("3 - PENDENTE");
        System.out.print("Escolha: ");
        int opPagamento = sc.nextInt();

        if (opPagamento == 1) {
            estacionamento.setStatusPagamento(StatusPagamento.APROVADO);
        } else if (opPagamento == 2) {
            estacionamento.setStatusPagamento(StatusPagamento.RECUSADO);
        } else {
            estacionamento.setStatusPagamento(StatusPagamento.PENDENTE);
        }

        System.out.println();

        estacionamento.finalizarSaida();

        sc.close();
    }
}