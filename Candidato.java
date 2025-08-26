public class Candidato {
  private String nome;
  private double nota;

  public Candidato(String nome, double nota) {
    this.nome = nome;
    this.nota = nota;
  }

  public String getNome() {
    return nome;
  }

  public double getNota() {
    return nota;
  }

  public boolean isAprovado(double notaMinima) {
    return this.nota >= notaMinima;
  }
}