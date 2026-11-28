import java.util.Scanner;

public class Main {
    
    private static final Scanner scanner = new Scanner(System.in);
    private static final Account account = new Account(100.0f);
    private static final Operations operations = new Operations(account);

    public static void main(String[] args) {
        while (true) {
            System.out.println("==== Escolha uma opção ====");
            System.out.println("1 - Sacar dinheiro");
            System.out.println("2 - Depositar dinheiro");
            System.out.println("3 - Consultar saldo");
            System.out.println("4 - Consultar crédito");
            System.out.println("5 - Pagar boleto");
            System.out.println("6 - Criar conta");
            System.out.println("0 - Sair");

            int option;
            try {
                option = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException exception) {
                System.out.println("Opção inválida. Digite um número de 0 a 9.");
                continue;
            }

            switch (option) {
                case 0 -> {
                    System.out.println("Até logo!");
                    return;
                }
                case 1 -> sacarDinheiro();
                case 2 -> depositarDinheiro();
                case 3 -> consultarSaldo();
                case 4 -> consultarCredito();
                case 5 -> pagarBoleto();
                case 6 -> criarConta();
                default -> System.out.println("Opção inválida. Digite um número de 0 a 9.");
            }
        }
    }

    private static void sacarDinheiro() {
        System.out.println("Digite o valor que deseja sacar:");

        float valor;
        try {
            valor = Float.parseFloat(scanner.nextLine().trim());
        } catch (NumberFormatException exception) {
            System.out.println("Valor inválido. Digite um número.");
            return;
        }

        if (valor <= 0 || !Float.isFinite(valor)) {
            System.out.println("O valor do saque deve ser maior que zero.");
            return;
        }

        if (operations.sacarDinheiro(valor)) {
            System.out.printf(
                "Saque de R$ %.2f realizado. Saldo atual: R$ %.2f%n",
                valor,
                account.getSaldo()
            );
        } else {
            System.out.println("Saldo insuficiente para realizar o saque.");
        }
    }

    private static void depositarDinheiro() {
        
    }

    private static void consultarSaldo() {
        
    }

    private static void consultarCredito() {
        
    }

    private static void pagarBoleto() {
        
    }

    private static void criarConta() {
        
    }

}
