public class SistemaDeBanco {
    private String titular;
    private double limite;
    private double saldo;

    public SistemaDeBanco(String titular, double limite) {
        this.titular = titular;
        this.limite = 1000;
        this.saldo = 0;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getLimite() {
        return limite;
    }


    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado.");
        } else {
            System.out.println("Erro: O valor do depósito deve ser positivo.");
        }
    }


    public void sacar(double valor) {
        if (valor > 0 && valor <= (this.saldo + this.limite)) {
            this.saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado.");
        } else {
            System.out.println("Erro: Saldo insuficiente ou valor inválido.");
        }
    }
}