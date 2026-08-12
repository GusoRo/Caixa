import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("--- Bem-vindo ao Sistema Bancário ---");
        System.out.print("Digite o nome do titular: ");
        String titular = teclado.nextLine();

        System.out.print("Defina o limite da conta: ");
        double limite = teclado.nextDouble();

        SistemaDeBanco minhaConta = new SistemaDeBanco(titular, limite);

        boolean continuar = true;

        while (continuar) {
            System.out.println("\n--- MENU DE OPERAÇÕES ---");
            System.out.println("Titular: " + minhaConta.getTitular());
            System.out.println("Saldo Disponível: R$" + minhaConta.getSaldo());
            System.out.println("1. Depositar");
            System.out.println("2. Sacar");
            System.out.println("3. Consultar Limite");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = teclado.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor para depósito: ");
                    double valorDep = teclado.nextDouble();
                    minhaConta.depositar(valorDep);
                    break;
                case 2:
                    System.out.print("Digite o valor para saque: ");
                    double valorSaq = teclado.nextDouble();
                    minhaConta.sacar(valorSaq);
                    break;
                case 3:
                    System.out.println("Seu limite de crédito é: R$" + minhaConta.getLimite());
                    break;
                case 4:
                    System.out.println("Encerrando o sistema. Até logo!");
                    continuar = false;
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
        teclado.close();
    }
}