
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProcessoSeletivo {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    List<Candidato> candidatos = new ArrayList<>();

    System.out.println("=== Sistema de Validação de Processo Seletivo ===");

    // Definir nota mínima
    System.out.print("Digite a nota mínima para aprovação: ");
    double notaMinima = scanner.nextDouble();
    scanner.nextLine(); // limpar buffer

    String continuar;

    // Cadastro de candidatos
    do {
      System.out.print("\nNome do candidato: ");
      String nome = scanner.nextLine();

      System.out.print("Nota do candidato: ");
      double nota = scanner.nextDouble();
      scanner.nextLine(); // limpar buffer

      candidatos.add(new Candidato(nome, nota));

      System.out.print("Deseja cadastrar outro candidato? (s/n): ");
      continuar = scanner.nextLine();
    } while (continuar.equalsIgnoreCase("s"));

    // Resultado final
    System.out.println("\n=== RESULTADO DO PROCESSO SELETIVO ===");
    for (Candidato c : candidatos) {
      String status = c.isAprovado(notaMinima) ? "APROVADO ✅" : "REPROVADO ❌";
      System.out.println(c.getNome() + " - Nota: " + c.getNota() + " - " + status);
    }

    scanner.close();
  }
}
