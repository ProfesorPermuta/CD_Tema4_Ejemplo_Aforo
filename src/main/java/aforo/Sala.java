package aforo;

public class Sala {
    private final int capacidad;
    private int ocupacion;

    public Sala(int capacidad, int ocupacion) {
        this.capacidad = capacidad;
        this.ocupacion = ocupacion;
    }

    public int getOcupacion() {
        return ocupacion;
    }

    public boolean entrar(int personas) {
        validar(personas);
        if (ocupacion + personas > capacidad) {
            return false;
        }
        ocupacion += personas;
        return true;
    }

    public void salir(int personas) {
        validar(personas);
        if (personas > ocupacion) {
            throw new IllegalStateException("No hay tantas personas en la sala");
        }
        ocupacion -= personas;
    }

    private void validar(int personas) {
        if (personas <= 0) {
            throw new IllegalArgumentException("El número de personas debe ser positivo");
        }
    }
}
