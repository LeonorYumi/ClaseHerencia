public class Animal {
    void comer(){
        System.out.println("el animal esta comiendo");
    }
}
class perro extends Animal {
    void ladrar(){
        System.out.println("el perro esta ladrado");
    }
}
class gato extends Animal {
    void maullar(){
        System.out.println("el gato esta maullando");
    }

    public static void main(String[] args) {
        Animal a1 = new Animal();
        perro p1 = new perro();
        gato g1 = new gato();

        System.out.println("Ejemplo sencilla de Herencia");
        System.out.println();
        a1.comer();
        System.out.println();
        p1.comer(); //metodo heredado
        p1.ladrar(); //metodo propio
        System.out.println();
        g1.comer(); //metodo heredado
        g1.maullar(); //metodo propio
    }
}
