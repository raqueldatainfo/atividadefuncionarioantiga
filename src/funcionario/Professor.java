package funcionario;

// Subclasses
class Professor extends Funcionario {
    private String disciplina;
    private int horasAula;

    public Professor(String nome, String cpf, double salarioBase, String disciplina, int horasAula) {
        super(nome, cpf, salarioBase);
        this.disciplina = disciplina;
        this.horasAula = horasAula;
    }

    @Override
    public double calcularSalario() {
        return super.getSalarioBase() + (horasAula * 50);
    }
}

