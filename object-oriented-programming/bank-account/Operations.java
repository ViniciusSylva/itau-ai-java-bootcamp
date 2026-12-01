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
        account.depositarDinheiro(valor);
    }

    public void consultarCredito() {
        account.consultarCredito(account.getSaldo());
    }

    public void pagarBoleto(float valor) {
        account.sacarDinheiro(valor);
        System.out.printf("Boleto de R$ %.2f pago com sucesso. Saldo atual: R$ %.2f%n", valor, account.getSaldo());
    }

}
