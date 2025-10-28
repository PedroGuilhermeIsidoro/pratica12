// ContaBancaria.java
public class ContaBancaria {
    private double saldo;

    public ContaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.printf("Depósito de R$ realizado. Novo saldo: R$ ", valor, this.saldo);
        } else {
            System.out.println("Valor de depósito deve ser positivo.");
        }
    }

    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor <= 0) {
            System.out.println("Valor de saque deve ser positivo.");
        } else if (valor > this.saldo) {
            throw new SaldoInsuficienteException(valor, this.saldo);
        } else {
            this.saldo -= valor;
            System.out.printf("Saque de R$ %.2f realizado. Novo saldo: R$ %.2f\n", valor, this.saldo);
        }
    }

    public double getSaldo() {
        return saldo;
    }

    
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria(500.00);
        System.out.printf("Saldo Inicial: R$ %.2f\n", conta.getSaldo());
        
        conta.depositar(100.00);
        
        // Teste 1: Saque com sucesso
        try {
            System.out.println("Tentando sacar R$ 250.00...");
            conta.sacar(250.00);
        } catch (SaldoInsuficienteException e) {
            System.err.println("Erro no saque: " + e.getMessage());
        }
        
        // Teste 2: Saque sem sucesso
        try {
            System.out.println("\nTentando sacar R$ 1000.00...");
            conta.sacar(1000.00);
        } catch (SaldoInsuficienteException e) {
            System.err.println("ERRO CAPTURADO: " + e.getMessage());
        }
        
        System.out.printf("Saldo Final: R$ ", conta.getSaldo());
    }
}