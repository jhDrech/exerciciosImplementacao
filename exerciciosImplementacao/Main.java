package exerciciosimplementacao;
public class Main {
    public static void main(String[] args) {
        String[] autores = {"Deitel", "Deitel"};
        Livro javaComoProgramar = new Livro("Java: Como Programar", "10ª", 2015, "Pearson", autores, 5);
        
        Estudante aluno = new Estudante("João Silva", "01/01/2000", 12345, "Engenharia", 2023);
        
        Emprestimo emp = new Emprestimo(javaComoProgramar, aluno, "24/03/2026", "31/03/2026");
        
        System.out.println("Empréstimo registrado: " + emp.getLivro().getTitulo() + " para o aluno " + emp.getPessoa().getNome());
    }
}