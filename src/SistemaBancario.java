class Conta {

    private String titular;
    private int numero;
    private String agencia;
    private double saldo;
    private String dataAbertura;

    public Conta(String titular, int numero, String agencia, double saldo, String dataAbertura) {
        this.titular = titular;
        this.numero = numero;
        this.agencia = agencia;
        this.saldo = saldo;
        this.dataAbertura = dataAbertura;
    }

    public boolean saca(double valor) {
        if (valor > 0 && this.saldo >= valor) {
            this.saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado com sucesso.");
            return true;
        } else if (valor <= 0) {
            System.out.println("ERRO: O valor do saque deve ser positivo.");
            return false;
        } else {
            System.out.println("ERRO: Saldo insuficiente para realizar o saque de R$ " + valor + ". Saldo atual: R$ " + this.saldo);
            return false;
        }
    }

    public void deposita(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso.");
        } else {
            System.out.println("ERRO: O valor do depósito deve ser positivo.");
        }
    }

    public double calculaRendimento() {
        return this.saldo * 0.1;
    }

    public void exibeSaldo() {
        System.out.printf("Saldo atual da conta %d (Titular: %s): R$ %.2f\n", this.numero, this.titular, this.saldo);
    }
}

public class SistemaBancario {
    public static void main(String[] args) {

        Conta minhaConta = new Conta("Roseane Silva", 123456, "001-B", 1000.00, "2023-01-15");

        System.out.println("--- Início das Operações ---");

        minhaConta.exibeSaldo();

        minhaConta.deposita(250.75);
        minhaConta.exibeSaldo();

        minhaConta.saca(50.00);
        minhaConta.exibeSaldo();

        double rendimento = minhaConta.calculaRendimento();
        System.out.printf("Rendimento mensal simulado (10%%): R$ %.2f\n", rendimento);

        minhaConta.saca(1500.00);
        minhaConta.exibeSaldo();

        System.out.println("--- Fim das Operações ---");
    }
}