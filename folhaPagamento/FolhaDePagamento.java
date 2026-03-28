package folhaPagamento;
import java.util.List;

public class FolhaDePagamento {
    public static void processarPagamentos(List<Funcionario> funcionarios) {
        for (Funcionario f : funcionarios) {
            System.out.printf("Funcionário: %s | Salário Total: R$%.2f \n", f.getNome(), f.calcularSalario());
        }
    }
}
