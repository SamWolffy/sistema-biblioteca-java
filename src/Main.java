import java.util.Scanner;
import java.util.ArrayList;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Qual o título do livro?");
    String titulo = scanner.nextLine();

    System.out.println("Qual o autor do livro?");
    String autor = scanner.nextLine();

    System.out.println("Quantas páginas tem o livro?");
    int paginas = scanner.nextInt();

    scanner.nextLine();

    Livro livros = new Livro(titulo, autor, paginas);
    ArrayList<String> listaLeitura = new ArrayList<>();

    int opcao = -1;
    while (opcao != 0) {
      System.out.println("===== BIBLIOTECA =====");
      System.out.println("1 - Emprestar livro");
      System.out.println("2 - Devolver livro");
      System.out.println("3 - Consultar informações");
      System.out.println("4 - Adicionar título à lista de leitura");
      System.out.println("5 - Exibir lista de leitura");
      System.out.println("6 - Remover título da lista de leitura");
      System.out.println("0 - Sair");

      opcao = scanner.nextInt();
      scanner.nextLine();
      switch (opcao) {
        case 1:
          livros.emprestar();
          break;

        case 2:
          if (livros.devolver()) {
            System.out.println("Livro devolvido com sucesso!");
          } else {
            System.out.println("O livro já está disponível!");
          }
          break;

        case 3:
          livros.status();
          break;

        case 4:
          System.out.println("Qual título deseja adicionar?");
          titulo = scanner.nextLine();
          listaLeitura.add(titulo);
          System.out.println("Título adicionado com sucesso!");
          break;

        case 5:
          if (listaLeitura.isEmpty()) {
            System.out.println("A lista de leitura está vazia");
          } else {
            System.out.println("===== LISTA DE LEITURA =====");
            for (int i = 0; i < listaLeitura.size(); i++) {
              System.out.println(((i + 1) + " - " + listaLeitura.get(i)));
            }
          }
        break;

        case 6:
          if (listaLeitura.isEmpty()) {
            System.out.println("A lista de leitura está vazia");
          } else {
            System.out.println("Qual título deseja remover?");
            titulo = scanner.nextLine();
            if (listaLeitura.contains(titulo)) {
              listaLeitura.remove(titulo);
              System.out.println("Título removido com sucesso!");
            }  else {
              System.out.println("Título não encontrado!");
            }
          }
          break;

        case 0:
          System.out.println("Saindo...");
          break;

        default:
          System.out.println("Opção inválida!");
      }
    }

    scanner.close();
  }
}

class Livro {
  private String titulo;
  private String autor;
  private int paginas;
  private boolean disponivel;

  public String getTitulo() {
    return titulo;
  }

  public String getAutor() {
    return autor;
  }

  public int getPaginas() {
    return paginas;
  }

  public boolean getDisponivel() {
    return disponivel;
  }

  public Livro(String titulo, String autor, int paginas) {
    this.titulo = titulo;
    this.autor = autor;
    this.paginas = paginas;
    this.disponivel = true;
  }

  public boolean emprestar() {
    if (this.disponivel) {
      this.disponivel = false;
      System.out.println("Empresto realizado!");
      return true;
    } else {
      System.out.println("Livro já emprestado!");
      return false;
    }
  }

  public boolean devolver() {
    if (!this.disponivel) {
      this.disponivel = true;
      return true;
    } else {
      return false;
    }
  }

  public void status() {
    System.out.println("===== INFORMAÇÕES =====");
    System.out.println("Título: " + this.titulo);
    System.out.println("Autor: " + this.autor);
    System.out.println("Páginas: " + this.paginas);
    if (this.disponivel) {
      System.out.println("Situação: Disponível!");
    } else {
      System.out.println("Situação: Emprestado!");
    }
  }

}