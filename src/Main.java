import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- SISTEMA DE MATRICULACIÓN VEHICULAR ---");

        //Auto
        System.out.println("\nIngrese datos del AUTO");
        System.out.print("Placa: ");
        String placaA = sc.nextLine();
        System.out.print("Marca: ");
        String marcaA = sc.nextLine();
        System.out.print("Año: ");
        int anioA = sc.nextInt(); sc.nextLine();
        System.out.print("Propietario: ");
        String propietarioA = sc.nextLine();
        System.out.print("Número de puertas: ");
        int puertas = sc.nextInt();

        Auto auto = new Auto(placaA, marcaA, anioA, propietarioA, puertas);

        sc.nextLine();

        //Moto
        System.out.println("\nIngrese datos de la MOTO:");
        System.out.print("Placa: ");
        String placaM = sc.nextLine();
        System.out.print("Marca: ");
        String marcaM = sc.nextLine();
        System.out.print("Año: ");
        int anioM = sc.nextInt(); sc.nextLine();
        System.out.print("Propietario: ");
        String propietarioM = sc.nextLine();
        System.out.print("Cilindrada (cc): ");
        int cilindrada = sc.nextInt();

        Moto moto = new Moto(placaM, marcaM, anioM, propietarioM, cilindrada);

        sc.nextLine();

        //Camión
        System.out.println("\nIngrese datos del CAMIÓN:");
        System.out.print("Placa: ");
        String placaC = sc.nextLine();
        System.out.print("Marca: ");
        String marcaC = sc.nextLine();
        System.out.print("Año: ");
        int anioC = sc.nextInt();
        sc.nextLine();
        System.out.print("Propietario: ");
        String propietarioC = sc.nextLine();
        System.out.print("Capacidad (toneladas): ");
        double capacidad = sc.nextDouble();

        Camion camion = new Camion(placaC, marcaC, anioC, propietarioC, capacidad);

        // Mostrar resultados
        System.out.println("\n===== RESULTADOS =====");
        System.out.println("\n--- AUTO ---");
        auto.mostrarInfo();

        System.out.println("\n--- MOTO ---");
        moto.mostrarInfo();

        System.out.println("\n--- CAMIÓN ---");
        camion.mostrarInfo();

        sc.close();
    }
}