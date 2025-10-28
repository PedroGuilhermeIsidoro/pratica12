import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LeitorArquivo {

    public String lerArquivo(String nomeArquivo) {
        StringBuilder conteudo = new StringBuilder();
        
        try (BufferedReader br = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                conteudo.append(linha).append("\n");
            }
            return conteudo.toString();
            
        } catch (IOException e) {
            System.err.println("ERRO de I/O ao ler o arquivo \"" + nomeArquivo + "\": " + e.getMessage());
            return "ERRO ao ler o arquivo: " + e.getClass().getSimpleName();
        }
    }

    public static void main(String[] args) {
        LeitorArquivo leitor = new LeitorArquivo();

        String nomeArquivoExistente = "arquivoExistente.txt"; 
        System.out.println("--- Testando com arquivo existente: " + nomeArquivoExistente + " ---");
        String conteudo1 = leitor.lerArquivo(nomeArquivoExistente);
        System.out.println("Conteúdo lido:\n" + conteudo1);

        System.out.println("\n==============================================\n");

        String nomeArquivoInexistente = "arquivoQueNaoExiste.xyz"; 
        System.out.println("--- Testando com arquivo inexistente: " + nomeArquivoInexistente + " ---");
        String conteudo2 = leitor.lerArquivo(nomeArquivoInexistente);
        System.out.println("Resultado do teste 2: " + conteudo2);
    }
}