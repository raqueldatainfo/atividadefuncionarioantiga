
package funcionario;
public class Funcionario {
// Arquivo: Main.java (pode ser qualquer nome, mas deve conter a classe principal)


// Superclasse

    private String nome;
    private String cpf;
    private double salarioBase;

    public Funcionario(String nome, String cpf, double salarioBase) {
        this.nome = nome;
        this.cpf = cpf;
        this.salarioBase = salarioBase;
    }

    // Getters/Setters (omitidos por brevidade, mas adicione os que você precisar)
    public void mostrarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
    }

    public double calcularSalario() {
        return salarioBase;
    }
}



