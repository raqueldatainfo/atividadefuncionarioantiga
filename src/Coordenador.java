package funcionario;

import funcionario.Coordenador;


public class Coordenador {
    // Subclasses
class Coordenador extends Funcionario {
    private String departamento;
    private int horasTrabalho;

    public Professor(String nome, String cpf, double salarioBase, String disciplina, int horasAula) {
        super(nome, cpf, salarioBase);
        this.departamento = departamento;
        this.horasTrabalho = horasTrabalho;
    }
      @Override
    public double calcularSalario() {
        return super.getSalarioBase() + (horasTrabalho * 50);
    }
}




}
