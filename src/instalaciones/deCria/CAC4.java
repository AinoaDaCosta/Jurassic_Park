package instalaciones.deCria;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
import enumerados.TipoDeAlimentación;
import enumerados.TipoDeMedio;
import enumerados.TipoDeRecinto;
import instalaciones.Instalaciones;

public class CAC4 extends Instalaciones {

    public CAC4() {
        super(3500, TipoDeMedio.Acuático, TipoDeAlimentación.Carnívoro,
                100, 4, 25,
                TipoDeRecinto.Vidrio, "CAC4", 15);
    }
}
