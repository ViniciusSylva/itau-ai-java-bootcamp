public class Account {
    
    private float saldo;

    public Account (float saldo) {
        this.saldo = saldo;
    }

    public float getSaldo () {
        return saldo;
    }

    public boolean sacarDinheiro(float valor) {
        if (!Float.isFinite(valor) || valor <= 0 || valor > saldo) {
            return false;
        }

        saldo -= valor;
        return true;
    }

    public void depositarDinheiro(float valor) {
        if (!Float.isFinite(valor) || valor <= 0) {
            throw new IllegalArgumentException("Valor inválido para depósito.");
        }
        saldo += valor;
    }

    public void consultarCredito (float valor) {
        if (saldo <= 0) {
            System.out.println("Sem credito disponível.");
        } else if (saldo > 0 && saldo < 1000) {
            System.out.println("Crédito disponível: R$ " + (valor * 0.05));
        } else {
            System.out.println("Crédito disponível: R$ " + (valor * 0.25));
        }
    }

}
