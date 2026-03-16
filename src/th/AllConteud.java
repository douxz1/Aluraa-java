package th;

import java.util.Scanner;

public class AllConteud {
    public static void main(String[] args) {
        String name = "Ronaldo";
        double saldo = 1000.0;
        String tipoConta = "Corrente";
        int opcao = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("****************");
        System.out.println("\nNome do cliente: " + name);
        System.out.println("\nTipo de conta: " + tipoConta);
        System.out.println("\nSaldo: " + saldo);
        System.out.println("\n****************");

        String menu = """
                **Digite a opção desejada
                1 - Consultar saldo
                2 - Receber valor
                3 - Transferir valor
                4 - Sair
                """;

        while (opcao != 4) {
            System.out.println(menu);
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Saldo atual: " + saldo);
                    break;

                case 2:
                    System.out.println("Informe o valor a receber: ");
                    double valorReceber = scanner.nextDouble();
                    saldo += valorReceber;
                    System.out.println("Saldo atualizado: " + saldo);
                    break;

                case 3:
                    System.out.println("Informe o valor que deseja transferir: ");
                    double valorTransferir = scanner.nextDouble();
                    if (valorTransferir > saldo) {
                        System.out.println("Não há saldo suficiente para fazer essa transferência.");
                    } else {
                        saldo -= valorTransferir;
                        System.out.println("Saldo atualizado: " + saldo);
                    }
                    break;

                case 4:
                    System.out.println("Encerrando aplicação.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }
}
