import java.util.Objects;

public class Operations {

    private final Account account;

    public Operations(Account account) {
        this.account = Objects.requireNonNull(account);
    }

    public boolean sacarDinheiro(float valor) {
        return account.sacarDinheiro(valor);
    }

    public void consultarSaldo() {
        System.out.printf("O saldo da conta é de: R$ %.2f%n", account.getSaldo());
    }

    public void depositarDinheiro(float valor) {
        throw new UnsupportedOperationException("Depósito ainda não implementado.");
    }

    public float consultarCredito() {
        throw new UnsupportedOperationException("Consulta de crédito ainda não implementada.");
    }

    public void setValorConta(float valor) {
        throw new UnsupportedOperationException("A alteração do saldo ainda não foi implementada.");
    }

    public void pagarBoleto(float valor) {
        throw new UnsupportedOperationException("Pagamento de boleto ainda não implementado.");
    }

    public void criarConta() {
        throw new UnsupportedOperationException("Criação de conta ainda não implementada.");
    }

}
