public class SaldoInsuficienteException extends Exception {

    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
    
    public SaldoInsuficienteException(double valorSaque, double saldoAtual) {
        super("Saque negado. Tentativa de sacar R$ " + String.format("%.2f", valorSaque) + 
              ", mas o saldo atual é R$ " + String.format("%.2f", saldoAtual) + ".");
    }
}