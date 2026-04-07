import java.io.*;
import java.util.*;

public class BaseDatos {
    private static final String ARCHIVO_RESULTADOS = "resultados_carreras.txt";
    private List<ResultadoCarrera> resultados;

    public BaseDatos() {
        this.resultados = new ArrayList<>();
        cargarResultados();
    }

    public void guardarResultadoRonda(int numeroRonda, List<String> puestosOrdenados) {
        ResultadoCarrera resultado = new ResultadoCarrera(numeroRonda, new ArrayList<>(puestosOrdenados));
        resultados.add(resultado);
        guardarEnArchivo(resultado);
    }

    private void guardarEnArchivo(ResultadoCarrera resultado) {
        try (FileWriter fw = new FileWriter(ARCHIVO_RESULTADOS, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter pw = new PrintWriter(bw)) {

            pw.println("========== RONDA " + resultado.numeroRonda + " ==========");
            for (int i = 0; i < resultado.puestos.size(); i++) {
                pw.println((i + 1) + "º lugar: " + resultado.puestos.get(i));
            }
            pw.println();
            pw.flush();
        } catch (IOException e) {
            System.out.println("Error al guardar en archivo: " + e.getMessage());
        }
    }

    private void cargarResultados() {
        File file = new File(ARCHIVO_RESULTADOS);
        if (!file.exists()) {
            System.out.println(" Archivo de resultados creado: " + ARCHIVO_RESULTADOS);
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.out.println("Error al crear archivo: " + e.getMessage());
            }
        }
    }

    public void mostrarTodosLosResultados() {
        try (Scanner scanner = new Scanner(new File(ARCHIVO_RESULTADOS))) {
            System.out.println("\n\n╔════════════════════════════════════════════╗");
            System.out.println("║   HISTORIAL COMPLETO DE TODAS LAS RONDAS   ║");
            System.out.println("╚════════════════════════════════════════════╝\n");

            while (scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("No hay resultados guardados aún.");
        }
    }

    private static class ResultadoCarrera {
        int numeroRonda;
        List<String> puestos;

        ResultadoCarrera(int numeroRonda, List<String> puestos) {
            this.numeroRonda = numeroRonda;
            this.puestos = puestos;
        }
    }
}

