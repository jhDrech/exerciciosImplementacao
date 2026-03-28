package folhaPagamento;

public class FuncionarioComissionado extends Funcionario {
    private double vendasMensais;
    private double percentualComissao;

    public FuncionarioComissionado() {
    }

    public FuncionarioComissionado(String nome, double salarioBase, double vendas, double percentual) {
        super(nome, salarioBase);
        this.vendasMensais = vendas;
        this.percentualComissao = percentual;
    }

    @Override // usa a funcao calcular salario mas adiciona a comissao
    public double calcularSalario() {
        return getSalarioBase() + (vendasMensais * (percentualComissao / 100));
    }

    public double getVendasMensais() {
        return vendasMensais;
    }

    public void setVendasMensais(double vendasMensais) {
        this.vendasMensais = vendasMensais;
    }

    public double getPercentualComissao() {
        return percentualComissao;
    }

    public void setPercentualComissao(double percentualComissao) {
        this.percentualComissao = percentualComissao;
    }
}
