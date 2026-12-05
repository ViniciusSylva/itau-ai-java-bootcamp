public class Car {
    
    private boolean motor = false;
    private int marcha = 0;
    private int velocidade = 0;

    private boolean motor() { 
        return motor;    
    }

    public void ligar() {
        if (motor() == true) {
            System.out.println("Carro já está ligado.");
        } else {
            motor = true;
            System.out.println("Carro ligado.");
        }
    }

    public void desligar() {
        if (motor() == false) {
            System.out.println("Carro já está desligado.");
        } else {
            motor = false;
            System.out.println("Carro desligado.");
        }
    }

    public int velocidade() {
        return velocidade;
    }

    public void acelerar() {
        if (motor() == false) {
            System.out.println("Carro desligado. Ligue o carro antes de acelerar.");
        } else {
            velocidade += 10;
            System.out.println("Carro acelerado. Velocidade atual: " + velocidade + " km/h");
        }
    }

    public void frear() {
        if (motor() == false) {
            System.out.println("Carro desligado. Você já está parado.");
        } else {
            velocidade -= 10;
            if (velocidade < 0) {
                velocidade = 0;
            }
            System.out.println("Carro freado. Velocidade atual: " + velocidade + " km/h");
        }
    }

    public void consultarVelocidade() {
        System.out.println("Velocidade atual: " + velocidade + " km/h");
    }



    public int marcha() {
        return marcha;
    }

    public void consultarMarcha() {
        System.out.println("Marcha atual: " + marcha);
    }

    public void aumentarMarcha() {

        if (motor() == false) {
            System.out.println("Carro desligado. Não é possível aumentar a marcha.");
            return;
        }
    
        if (marcha < 5) {
            marcha++;
            System.out.println("Marcha aumentada para: " + marcha);
        } else {
            System.out.println("Marcha máxima atingida.");
        }
    }

    public void diminuirMarcha() {

        if (motor() == false) {
            System.out.println("Carro desligado. Não é possível diminuir a marcha.");
            return;
        }

        if (marcha > 0) {
            marcha--;
            System.out.println("Marcha diminuída para: " + marcha);
        } else {
            System.out.println("Marcha mínima atingida.");
        }
    }

}
