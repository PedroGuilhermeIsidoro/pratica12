package javaapplication20;
import java.util.InputMismatchException;
import java.util.Scanner;
public class JavaApplication20 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
        double numerador = 0.0;
        double denominador = 0.0;
        double resultado = 0.0;

        System.out.println("--- Divisão com Tratamento de Exceção ---");

        try {
            System.out.print("Digite o primeiro número (numerador): ");
            numerador = scanner.nextDouble();

            System.out.print("Digite o segundo número (denominador): ");
            denominador = scanner.nextDouble();

            resultado = numerador / denominador;

            System.out.println("Resultado da divisão: " + resultado);

        } catch (ArithmeticException e) {
            // PROFESSOR EU VOU FICAR LOUCO, PORQUE QUE NÃO VAI O 0?!
            System.err.println("ERRO: Não é possível dividir por zero! Detalhe: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.err.println("ERRO: Entrada inválida. Por favor, insira apenas números. Detalhe: " + e.getMessage());
        } finally {
            System.out.println("Operação de divisão finalizada.");
        }

        scanner.close();
    }
    
}
