package instalaciones.deExhibicion;

import enumerados.TipoDeAlimentación;
import enumerados.TipoDeMedio;
import enumerados.TipoDeRecinto;
import instalaciones.Instalaciones;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class EAC03 extends Instalaciones {

    public EAC03() {
        super(25000, TipoDeMedio.Acuático, TipoDeAlimentación.Carnívoro,
                0, 3, 400,
                TipoDeRecinto.Vidrio, "EAC03", 1);
    }
}
