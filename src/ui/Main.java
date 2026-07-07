package ui;

import data.GestorServicios;
import model.ServicioTuristico;
public class Main {
    public static void main(String[] args) {
        GestorServicios gestor = new  GestorServicios();
        gestor.importarServicios();
        System.out.println("--- Catálogo Llanquihue Tour ---");

        // bucle recorrido
        for (ServicioTuristico s: gestor.getLista()) {
            s.mostrarInformacion(); // polimorfirmo
        }
    }
}
