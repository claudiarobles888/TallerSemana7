package avengers;
import java.util.Collection;

public class Servicio {

    private final Inventario repo;

    public Servicio(Inventario repo) {
        this.repo = repo;
    }

    public void registrarAvenger(Avenger a) {
        repo.guardar(a);
    }

    public Avenger obtenerPorId(int id) {
        return repo.buscarPorId(id);
    }

    public Collection<Avenger> obtenerTodos() {
        return repo.listarTodos();
    }

    public double calcularAporteFondo(Avenger a) {
        return a.getPagoMensual() * 0.08;
    }

    public double calcularImpuestoAnual(Avenger a) {
        double anual = a.getPagoMensual() * 12;
        if (anual <= 50000) return 0;
        if (anual <= 100000) return (anual - 50000) * 0.10;
        if (anual <= 200000) return (anual - 100000) * 0.20;
        return (anual - 200000) * 0.30;
    }

    public double calcularPagoNetoMensual(Avenger a) {
        return a.getPagoMensual()
                - calcularAporteFondo(a)
                - (calcularImpuestoAnual(a) / 12);
    }
}