public abstract class Vehiculo {
    private String placa;
    private String marca;
    private int anio;
    private String propietario;
    //constructor
    public Vehiculo(String placa, String marca, int anio, String propietario) {
        this.placa = placa;
        this.marca = marca;
        this.anio = anio;
        this.propietario = propietario;
    }
    //Metodos getter y setter
    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public int getAnio() {
        return anio;
    }
    public void setAnio(int anio) {
        this.anio = anio;
    }
    public String getPropietario() {
        return propietario;
    }
    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }
    //Metodo abstracto
    public abstract double calcularValorMatricula();
    //Mostrar info
    public void mostrarInfo() {
        System.out.println("Placa: " + placa);
        System.out.println("Marca: " + marca);
        System.out.println("Año: " + anio);
        System.out.println("Propietario: " + propietario);
    }
}
//subclase Auto
class Auto extends Vehiculo {
    private int numeroPuertas;

    public Auto(String placa, String marca, int anio, String propietario, int numeroPuertas) {
        super(placa, marca, anio, propietario);
        this.numeroPuertas = numeroPuertas;
    }

    @Override
    public double calcularValorMatricula() {
        int antiguedad = 2025 - getAnio();
        double valor = 300.0 - (antiguedad * 10);
        return Math.max(valor, 50);
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Número de puertas: " + numeroPuertas);
        System.out.println("Valor matrícula: $" + calcularValorMatricula());
    }
}
//subclase Moto
class Moto extends Vehiculo {
    private int cilindrada;

    public Moto(String placa, String marca, int anio, String propietario, int cilindrada) {
        super(placa, marca, anio, propietario);
        this.cilindrada = cilindrada;
    }

    @Override
    public double calcularValorMatricula() {
        double valor = (cilindrada > 500) ? 200.0 : 100.0;
        int antiguedad = 2025 - getAnio();
        valor -= antiguedad * 5;
        return Math.max(valor, 30);
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Cilindrada: " + cilindrada + " cc");
        System.out.println("Valor matrícula: $" + calcularValorMatricula());
    }
}
//subclase camion
class Camion extends Vehiculo {
    private double capacidadToneladas;

    public Camion(String placa, String marca, int anio, String propietario, double capacidadToneladas) {
        super(placa, marca, anio, propietario);
        this.capacidadToneladas = capacidadToneladas;
    }

    @Override
    public double calcularValorMatricula() {
        double valor = 500.0 + (capacidadToneladas * 50);
        int antiguedad = 2025 - getAnio();
        valor -= antiguedad * 20;
        return Math.max(valor, 100);
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Capacidad: " + capacidadToneladas + " toneladas");
        System.out.println("Valor matrícula: $" + calcularValorMatricula());
    }
}

