package folhaPagamento;

public class FuncionarioBonificado extends FuncionarioComissionado {
    private double bonus;

    public FuncionarioBonificado() {
    }

    public FuncionarioBonificado(String nome, double salarioBase, double vendas, double percentual, double bonus) {
        super(nome, salarioBase, vendas, percentual);
        this.bonus = bonus;
    }

    @Override // usa a funcao calcular salario do super(funcionarioComissionado) e adiciona o bonus a mais
    public double calcularSalario() {
        return super.calcularSalario() + bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
}
