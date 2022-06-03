package instalaciones.deCria;

import enumerados.TipoDeAlimentación;
import enumerados.TipoDeMedio;
import enumerados.TipoDeRecinto;
import instalaciones.Instalaciones;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class CVC02 extends Instalaciones {

    public CVC02() {
        super(5000, TipoDeMedio.Volador, TipoDeAlimentación.Carnívoro,
                500, 2, 100,
                TipoDeRecinto.Electrificado, "CVC02", 15);
    }
}
