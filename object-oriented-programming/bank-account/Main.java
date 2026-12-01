import java.util.Scanner;

public class Main {
    
    private static final Scanner scanner = new Scanner(System.in);
    private static Operations operations;
    private static Account account;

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
        if (account == null) {
            System.out.println("Nenhuma conta criada. Por favor, crie uma conta primeiro.");
            return;
        }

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
        if (account == null) {
            System.out.println("Nenhuma conta criada. Por favor, crie uma conta primeiro.");
            return;
        }

        System.out.println("Digite o valor que deseja depositar:");

        float valor;
        try {
            valor = Float.parseFloat(scanner.nextLine().trim());
        } catch (NumberFormatException exception) {
            System.out.println("Valor inválido. Digite um número.");
            return;
        }

        if (valor <= 0 || !Float.isFinite(valor)) {
            System.out.println("O valor do depósito deve ser maior que zero.");
            return;
            }

        operations.depositarDinheiro(valor); {
            System.out.printf(
                "Depósito de R$ %.2f realizado. Saldo atual: R$ %.2f%n",
                valor,
                account.getSaldo()
            );
        }
    }

    private static void consultarSaldo() {
        if (account == null) {
            System.out.println("Nenhuma conta criada. Por favor, crie uma conta primeiro.");
            return;
        }

        System.out.printf("Saldo atual: R$ %.2f%n", account.getSaldo());
    }
    
    private static void consultarCredito() {
        if (account == null) {
            System.out.println("Nenhuma conta criada. Por favor, crie uma conta primeiro.");
            return;
        }

        operations.consultarCredito();
    }

    private static void pagarBoleto() {
        if (account == null) {
            System.out.println("Nenhuma conta criada. Por favor, crie uma conta primeiro.");
            return;
        }
        
        System.out.println("Digite o valor do boleto que deseja pagar: ");

        float valor;
        try {
            valor = Float.parseFloat(scanner.nextLine().trim());
        } catch (NumberFormatException exception) {
            System.out.println("Valor inválido. Digite um número válido.");
            return;
        }

        if (valor <= 0 || !Float.isFinite(valor)) {
            System.out.println("O valor do boleto deve ser maior que zero.");
            return;
        } else if (valor > account.getSaldo()) {
            System.out.println("Saldo insuficiente para pagar o boleto.");
            return;
        } else {
            System.out.printf("Boleto de R$ %.2f pago com sucesso. Saldo atual: R$ %.2f%n", valor, account.getSaldo());
        }

        operations.pagarBoleto(valor);
    }

    private static void criarConta() {
        if (account != null) {
            System.out.println("Conta já existe.");
            return;
        }

        account = new Account(0);
        operations = new Operations(account);
        System.out.println("Conta criada com sucesso! saldo inicial: R$ 0.00");
    }

}
