//clase abstracta
abstract class Figura {
    abstract double calcularArea();
    void mostrarTipo() {
        System.out.println("Figura geométrica.");
    }
}
//clase abstracta que hereda de Figura
abstract class FiguraBidimensional extends Figura {
    //metodo abstracto
    abstract double calcularPerimetro();
}
//implementa todos los métodos abstractos
class Cuadrado extends FiguraBidimensional {
    double lado;
    public Cuadrado(double lado) {
        this.lado = lado;
    }
    @Override
    double calcularArea() {
        return lado * lado;
    }

    @Override
    double calcularPerimetro() {
        return 4 * lado;
    }
}
//main
public class EjemploAbstractas {
    public static void main(String[] args) {
        Cuadrado c1 = new Cuadrado(5);

        System.out.println("== Ejemplo con múltiples clases abstractas ==");
        c1.mostrarTipo();
        System.out.println("Área del cuadrado: " + c1.calcularArea());
        System.out.println("Perímetro del cuadrado: " + c1.calcularPerimetro());
    }
}
