import java.util.Scanner;

public class App {
    
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Saludar");
            System.out.println("2. Sumar dos números");
            System.out.println("3. Mostrar número aleatorio");
            System.out.println("4. Comprobar número par");
            System.out.println("5. Mostrar tabla de multiplicar");
            System.out.println("6. Contar hasta un número");
            System.out.println("7. Calcular doble de un número");
            System.out.println("8. Salir");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    saludar();
                    break;
                case 2:
                    sumar();
                    break;
                case 3:
                    numeroAleatorio();
                    break;
                case 4:
                    esPar();
                    break;
                case 5:
                    tablaMultiplicar();
                    break;
                case 6:
                    contar();
                    break;
                case 7:
                    doble();
                    break;
            }

        } while (opcion != 8);

    }
    
    public static void saludar() {}

    public static void sumar() {}

    public static void numeroAleatorio() {}

    public static void esPar() {}

    public static void tablaMultiplicar() {}

    public static void contar() {}

    public static void doble() {}
}