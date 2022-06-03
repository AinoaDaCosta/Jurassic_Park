package islas.deCria;

import instalaciones.Instalaciones;
import islas.Islas;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class Sorna extends Islas {

    public Sorna() {
        super(5000, 20000, "Sorna");
    }

    //BUCLE PARA CLONAR LOS DINOSAURIOS (FUNCION EN ISLAS) 
    public void clonar() {
        for (Instalaciones instalacion : super.getInstalaciones()) {
            instalacion.clonar();
        }
    }
}
