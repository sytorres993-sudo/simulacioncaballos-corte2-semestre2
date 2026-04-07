import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║     SIMULADOR DE CARRERA DE CABALLOS       ║");
        System.out.println("╚════════════════════════════════════════════╝\n");

        Scanner scanner = new Scanner(System.in);
        SimulacionCarrera simulacion = new SimulacionCarrera();

        System.out.println(" Caballos participantes:");
        System.out.println("  1. Manchas");
        System.out.println("  2. Copo");
        System.out.println("  3. Capuchino");
        System.out.println("  4. Tormenta");
        System.out.println("  5. Sol\n");

        while (true) {
            System.out.println("════════════════════════════════════════════");
            System.out.println("¿Cuántas rondas deseas ejecutar? (0 para salir)");
            System.out.print("Ingresa el número: ");

            try {
                int rondas = scanner.nextInt();

                if (rondas == 0) {
                    System.out.println("\n ¡Gracias por usar el simulador! Los resultados se encuentran en 'resultados_carreras.txt'");
                    break;
                } else if (rondas > 0) {
                    simulacion.ejecutarMultiplesRondas(rondas);
                } else {
                    System.out.println(" Por favor ingresa un número positivo.\n");
                }
            } catch (Exception e) {
                System.out.println("1 Entrada inválida. Por favor ingresa un número.\n");
                scanner.nextLine(); // Limpiar buffer
            }
        }

        scanner.close();
    }
}
