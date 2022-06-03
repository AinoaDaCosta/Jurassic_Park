package instalaciones.deCria;

import enumerados.TipoDeAlimentación;
import enumerados.TipoDeMedio;
import enumerados.TipoDeRecinto;
import instalaciones.Instalaciones;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class CTC03 extends Instalaciones {

    public CTC03() {
        super(2500, TipoDeMedio.Terrestre, TipoDeAlimentación.Carnívoro,
                300, 3, 50,
                TipoDeRecinto.Electrificado, "CTC03", 15);
    }
}
