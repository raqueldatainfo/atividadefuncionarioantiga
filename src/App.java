

import funcionario.Professor;
import funcionario.Coordenador;
import funcionario.Auxiliar;

public class App {
    public static void main(String[] args) {
        Professor prof = new Professor("João", "111.222.333-44", 2000, "Matemática", 20);
        prof.mostrarDados();
        System.out.println("Salário: " + prof.calcularSalario());


//instanciar no app java
Coordenador coord = new Coordenador("Maria", "222.333.444-55", 3000, "Administração", 40);
coord.mostrarDados();
System.out.println("Salário: " + coord.calcularSalario());
    
    }
}


