package instalaciones.deExhibicion;

import enumerados.TipoDeAlimentación;
import enumerados.TipoDeMedio;
import enumerados.TipoDeRecinto;
import instalaciones.Instalaciones;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class ETC02 extends Instalaciones {

    private int numVisitantes = 0;

    public ETC02() {
        super(12500, TipoDeMedio.Terrestre, TipoDeAlimentación.Carnívoro,
                0, 3, 300,
                TipoDeRecinto.Electrificado, "ETC02", 1);
    }

    public int getNumVisitantes() {
        return numVisitantes;
    }

    public void setNumVisitantes(int numVisitantes) {
        this.numVisitantes = numVisitantes;
    }
}
