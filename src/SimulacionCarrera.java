import java.util.*;

public class SimulacionCarrera {
    private List<Caballo> caballos;
    private BaseDatos baseDatos;
    private int numeroRonda;

    public SimulacionCarrera() {
        this.caballos = new ArrayList<>();
        this.baseDatos = new BaseDatos();
        this.numeroRonda = 0;
        inicializarCaballos();
    }

    private void inicializarCaballos() {
        caballos.add(new Caballo("Manchas"));
        caballos.add(new Caballo("Copo"));
        caballos.add(new Caballo("Capuchino"));
        caballos.add(new Caballo("Tormenta"));
        caballos.add(new Caballo("Sol"));
    }

    public void ejecutarRonda() {
        numeroRonda++;
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║      RONDA " + String.format("%2d", numeroRonda) + " - CARRERA DE CABALLOS        ║");
        System.out.println("╚════════════════════════════════════════════╝\n");

        // Reiniciar caballos
        for (Caballo caballo : caballos) {
            caballo.resetear();
        }

        // Crear y iniciar hilos
        List<Thread> threads = new ArrayList<>();
        for (Caballo caballo : caballos) {
            Thread hilo = new Thread(caballo);
            threads.add(hilo);
            hilo.start();
        }

        // Mostrar progreso
        mostrarProgreso();

        // Esperar a que terminen todos
        for (Thread hilo : threads) {
            try {
                hilo.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        // Obtener resultados
        mostrarResultados();
    }

    private void mostrarProgreso() {
        boolean todosTerminaron = false;
        int ticksProgreso = 0;

        while (!todosTerminaron) {
            todosTerminaron = true;
            System.out.println("┌─ Progreso de la carrera ─────────────────────┐");

            for (Caballo caballo : caballos) {
                int barraLength = 30;
                int progreso = (caballo.getPosicion() * barraLength) / 100;
                StringBuilder barra = new StringBuilder();

                for (int i = 0; i < barraLength; i++) {
                    if (i < progreso) {
                        barra.append("█");
                    } else {
                        barra.append("░");
                    }
                }

                System.out.printf("│ %-12s [%s] %3d%%\n",
                    caballo.getNombre(), barra, caballo.getPosicion());

                if (!caballo.hasTerminado()) {
                    todosTerminaron = false;
                }
            }

            System.out.println("└──────────────────────────────────────────────┘");

            if (!todosTerminaron) {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.print("\033[6A"); // Limpiar líneas anteriores (funciona en la mayoría de terminales)
            }
        }
    }

    private void mostrarResultados() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║           RESULTADOS RONDA " + String.format("%2d", numeroRonda) + "              ║");
        System.out.println("╚════════════════════════════════════════════╝\n");

        // Ordenar caballos por tiempo final
        List<Caballo> clasificacion = new ArrayList<>(caballos);
        clasificacion.sort((a, b) -> Integer.compare(a.getTiempoFinal(), b.getTiempoFinal()));

        List<String> puestosOrdenados = new ArrayList<>();
        for (int i = 0; i < clasificacion.size(); i++) {
            Caballo caballo = clasificacion.get(i);
            String puesto;

            if (i == 0) {
                puesto = " 1º lugar: " + caballo.getNombre() + " (Tiempo: " + caballo.getTiempoFinal() + "ms)";
            } else if (i == 1) {
                puesto = " 2º lugar: " + caballo.getNombre() + " (Tiempo: " + caballo.getTiempoFinal() + "ms)";
            } else if (i == 2) {
                puesto = " 3º lugar: " + caballo.getNombre() + " (Tiempo: " + caballo.getTiempoFinal() + "ms)";
            } else {
                puesto = "  " + (i + 1) + "º lugar: " + caballo.getNombre() + " (Tiempo: " + caballo.getTiempoFinal() + "ms)";
            }

            System.out.println(puesto);
            puestosOrdenados.add(caballo.getNombre());
        }

        // Guardar en base de datos
        baseDatos.guardarResultadoRonda(numeroRonda, puestosOrdenados);
        System.out.println("\n Resultados guardados en la base de datos.\n");
    }

    public void ejecutarMultiplesRondas(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            ejecutarRonda();

            if (i < cantidad - 1) {
                try {
                    System.out.println(" Esperando para la siguiente ronda...\n");
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        baseDatos.mostrarTodosLosResultados();
    }
}

