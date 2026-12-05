import java.util.Scanner;

public class Main {
    
    private static final Scanner scanner = new Scanner(System.in);
    private static Car car;

    public static void main(String[] args) {
        car = new Car();

        while (true) {
            System.out.println("==== Escolha uma opção ====");
            System.out.println("1 - Ligar carro");
            System.out.println("2 - Desligar carro");
            System.out.println("3 - Acelerar carro");
            System.out.println("4 - Frear carro");
            System.out.println("5 - Consultar velocidade");
            System.out.println("6 - Consultar marcha");
            System.out.println("7 - Aumentar marcha");
            System.out.println("8 - Diminuir marcha");
            System.out.println("0 - Sair");
            System.out.print("Digite o número da opção desejada: ");

            int option;
            try {
                option = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException exception) {
                System.out.println("Opção inválida. Digite um número de 0 a 8.");
                continue;
            }

            switch (option) {
                case 0 -> {
                    System.out.println("Até logo!");
                    return;
                }
                case 1 -> ligarCarro();
                case 2 -> desligarCarro();
                case 3 -> acelerarCarro();
                case 4 -> frearCarro();
                case 5 -> consultarVelocidade();
                case 6 -> consultarMarcha(); 
                case 7 -> aumentarMarcha();
                case 8 -> diminuirMarcha(); 
                default -> System.out.println("Opção inválida. Digite um número de 0 a 9.");
            }
        }
    }

    private static void ligarCarro() {
        car.ligar();
    }

    private static void desligarCarro() {
        car.desligar();
    }

    private static void acelerarCarro() {
        car.acelerar();
    }

    private static void frearCarro() {
        car.frear();
    }

    private static void consultarVelocidade() {
        car.consultarVelocidade();
    }

    private static void consultarMarcha() {
        car.consultarMarcha();
    }

    private static void aumentarMarcha() {
        car.aumentarMarcha();
    }

    private static void diminuirMarcha() {
        car.diminuirMarcha();
    }

}
