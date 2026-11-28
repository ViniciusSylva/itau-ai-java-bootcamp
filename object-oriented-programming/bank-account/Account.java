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

}
