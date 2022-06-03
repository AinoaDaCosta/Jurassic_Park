package instalaciones.deCria;

import enumerados.TipoDeAlimentación;
import enumerados.TipoDeMedio;
import enumerados.TipoDeRecinto;
import instalaciones.Instalaciones;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class CTH05 extends Instalaciones {

    public CTH05() {
        super(1000, TipoDeMedio.Terrestre, TipoDeAlimentación.Herbívoro,
                200, 5, 10,
                TipoDeRecinto.Madera, "CTH05", 15);
    }
}
