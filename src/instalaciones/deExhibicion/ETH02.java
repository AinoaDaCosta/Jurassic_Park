package instalaciones.deExhibicion;

import enumerados.TipoDeAlimentación;
import enumerados.TipoDeMedio;
import enumerados.TipoDeRecinto;
import instalaciones.Instalaciones;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class ETH02 extends Instalaciones {

    private int numVisitantes = 0;

    public ETH02() {
        super(21000, TipoDeMedio.Terrestre, TipoDeAlimentación.Herbívoro,
                0, 2, 200, TipoDeRecinto.Madera,
                "ETH02", 1);
    }

    public int getNumVisitantes() {
        return numVisitantes;
    }

    public void setNumVisitantes(int numVisitantes) {
        this.numVisitantes = numVisitantes;
    }
}
