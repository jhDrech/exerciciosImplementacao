package folhaPagamento;

public class FuncionarioHorista extends Funcionario {
    private int horasTrabalhadas;
    private double valorPorHora;

    public FuncionarioHorista() {
    }

    public FuncionarioHorista(String nome, double salarioBase, int horas, double valor) {
        super(nome, salarioBase);
        this.horasTrabalhadas = horas;
        this.valorPorHora = valor;
    }

    @Override // usa a funcao de calcular salario mas adiciona o valor da hora de trabalho
    public double calcularSalario() {
        return getSalarioBase() + (horasTrabalhadas * valorPorHora);
    }

    public int getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(int horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public double getValorPorHora() {
        return valorPorHora;
    }

    public void setValorPorHora(double valorPorHora) {
        this.valorPorHora = valorPorHora;
    }
}