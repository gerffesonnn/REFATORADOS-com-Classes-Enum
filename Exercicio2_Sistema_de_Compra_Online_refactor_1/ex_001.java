package Exercicio2_Sistema_de_Compra_Online_refactor_1;

import java.util.Scanner;

public class ex_001 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== SISTEMA DE COMPRA ONLINE ===");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        System.out.print("Endereço: ");
        String endereco = sc.nextLine();

        System.out.println("\nFormas de Pagamento:");
        System.out.println("1 - PIX");
        System.out.println("2 - CRÉDITO");
        System.out.println("3 - DÉBITO");
        System.out.print("Escolha: ");

        int opcaoPagamento = sc.nextInt();

        FormaPagamento formaPagamento;

        switch (opcaoPagamento) {
            case 1:
                formaPagamento = FormaPagamento.PIX;
                break;
            case 2:
                formaPagamento = FormaPagamento.CREDITO;
                break;
            default:
                formaPagamento = FormaPagamento.DEBITO;
        }

        System.out.print("Valor da compra: R$ ");
        double valorCompra = sc.nextDouble();

        CompraOnline compra = new CompraOnline(
                nome,
                cpf,
                endereco,
                formaPagamento,
                valorCompra
        );

        System.out.println();

        compra.calcularFrete();

        System.out.printf("Total da compra: R$ %.2f%n", compra.getTotal());

        System.out.println("\nStatus do pagamento:");
        System.out.println("1 - APROVADO");
        System.out.println("2 - PENDENTE");
        System.out.println("3 - RECUSADO");
        System.out.print("Escolha: ");

        int opcao = sc.nextInt();

        switch (opcao) {

            case 1:
                compra.setStatusPagamento(StatusPagamento.APROVADO);
                break;

            case 2:
                compra.setStatusPagamento(StatusPagamento.PENDENTE);
                break;

            default:
                compra.setStatusPagamento(StatusPagamento.RECUSADO);
        }

        System.out.println();

        compra.finalizarCompra();

        sc.close();
    }
}