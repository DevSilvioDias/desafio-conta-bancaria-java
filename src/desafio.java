import java.util.Scanner;

public class desafio {
    public static void main(String[] args) {

        String nome = "Silvio Henrique";
        String tipoConta = "Corrente";
        double saldo = 1599.99;
        int opcao = 0;

        System.out.println("*************************************");
        System.out.println("\nNome do cliente: " + nome);
        System.out.println("Tipo de conta: " + tipoConta);
        System.out.printf("Saldo atual: R$ %.2f%n", saldo);
        System.out.println("\n*************************************");

        String menu = """
                **Digite sua opção:
                1 - Consultar saldo
                2 - Transferir valor
                3 - Receber valor
                4 - Sair

                """;

        Scanner leitura = new Scanner(System.in);

        while (opcao != 4) {
            System.out.println(menu);
            opcao = leitura.nextInt();

            if (opcao == 1) {
                System.out.printf("O saldo atualizado é: R$ %.2f%n", saldo);
            } else if (opcao == 2) {
                System.out.println("Qual o valor que você deseja transferir?");
                double valor = leitura.nextDouble();

                if (valor <= 0) {
                    System.out.println("Valor inválido");
                } else if (valor > saldo) {
                    System.out.println("Não há saldo para transferência");
                } else {
                    saldo -= valor;
                    System.out.printf("Novo saldo: R$ %.2f%n", saldo);
                }

            } else if (opcao == 3) {
                System.out.println("Qual o valor recebido?");
                double valor = leitura.nextDouble();

                if (valor <= 0) {
                    System.out.println("Valor inválido");
                } else {
                    saldo += valor;
                    System.out.printf("Novo saldo: R$ %.2f%n", saldo);
                }

            } else if (opcao == 4) {
                System.out.println("Obrigado por usar nosso banco!");
            } else {
                System.out.println("Opção inválida");
            }
        }

        leitura.close();
    }
}