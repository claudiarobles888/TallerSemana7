package avengers;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Inventario {

    private final Map<Integer, Avenger> avengersPorId;

    public Inventario() {
        this.avengersPorId = new HashMap<>();
    }

    public void guardar(Avenger a) {
        avengersPorId.put(a.getId(), a);
    }

    public Avenger buscarPorId(int id) {
        return avengersPorId.get(id);
    }

    public Collection<Avenger> listarTodos() {
        return avengersPorId.values();
    }
}