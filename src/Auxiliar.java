
package funcionario;

public class Auxiliar {


  
    
    public class Auxiliar extends Funcionario {
        private String departamento;
        private int horasTrabalho;
    
        public Coordenador(String nome, String cpf, double salarioBase, String departamento, int horasTrabalho) {
            super(nome, cpf, salarioBase);
            this.departamento = departamento;
            this.horasTrabalho = horasTrabalho;
        }
    
        @Override
        public double calcularSalario() {
            return super.getSalarioBase() + (horasTrabalho * 50);
        }
    
        public void mostrarDados() {
            System.out.println("Nome: " + getNome());
            System.out.println("CPF: " + getCpf());
            System.out.println("Departamento: " + departamento);
            System.out.println("Horas de trabalho: " + horasTrabalho);
        }
    
       




