package data;
import model.*;

import java.util.ArrayList;
import java.util.List;

public class GestorServicios {
    // colección polimórfica type List<ServicioTuristico>
    private List<ServicioTuristico> lista = new ArrayList<>();

    public void importarServicios() {
        // importación manual 5 objetos + combinación subclasses
        lista.add(new RutaGastronomica("Ruta Lago Llanquihue", 3, 4));
        lista.add(new RutaGastronomica("Ruta Iglesias", 1, 2));
        lista.add(new ServicioTuristico("Tour Personalizado", 2));
        lista.add(new PaseoLacustre("Paseo al atardecer en Lago Llanquihue", 2, "Catamarán"));
        lista.add(new ExcursionCultural("Ruta del patrimonio arquitectónico de Puerto Varas", 6, "Puerto Varas"));

    }

    public List<ServicioTuristico> getLista() {
        return lista;
    }
}
