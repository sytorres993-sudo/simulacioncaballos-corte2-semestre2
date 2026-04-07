public class Caballo implements Runnable {
    private String nombre;
    private int velocidad;
    private int posicion;
    private int distanciaTotal = 100;
    private volatile int tiempoFinal;
    private volatile boolean terminó = false;

    public Caballo(String nombre) {
        this.nombre = nombre;
        this.velocidad = (int) (Math.random() * 20) + 5; // velocidad entre 5 y 25
        this.posicion = 0;
    }

    @Override
    public void run() {
        long startTime = System.currentTimeMillis();

        while (posicion < distanciaTotal) {
            posicion += velocidad;
            try {
                Thread.sleep((long) (Math.random() * 100)); // Simula variabilidad en el movimiento
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        tiempoFinal = (int) (System.currentTimeMillis() - startTime);
        terminó = true;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPosicion() {
        return posicion;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public int getTiempoFinal() {
        return tiempoFinal;
    }

    public boolean hasTerminado() {
        return terminó;
    }

    public void resetear() {
        this.posicion = 0;
        this.terminó = false;
        this.tiempoFinal = 0;
        this.velocidad = (int) (Math.random() * 20) + 5;
    }
}

