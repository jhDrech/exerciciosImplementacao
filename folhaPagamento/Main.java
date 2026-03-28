package folhaPagamento;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Funcionario> funcionarios = new ArrayList<Funcionario>();

        funcionarios.add(new FuncionarioHorista("João", 1200, 40, 50));
        funcionarios.add(new FuncionarioComissionado("Maria", 2000, 50000, 5));
        funcionarios.add(new FuncionarioBonificado("Maria", 3000, 100000, 10, 500));

        FolhaDePagamento.processarPagamentos(funcionarios);
    }
}
