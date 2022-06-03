package instalaciones.deExhibicion;

import enumerados.TipoDeAlimentación;
import enumerados.TipoDeMedio;
import enumerados.TipoDeRecinto;
import instalaciones.Instalaciones;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class EVC02 extends Instalaciones {

    private int numVisitantes = 0;

    public EVC02() {
        super(15000, TipoDeMedio.Volador, TipoDeAlimentación.Carnívoro,
                0, 2, 200, TipoDeRecinto.Electrificado,
                "Evc02", 1);
    }

    public int getNumVisitantes() {
        return numVisitantes;
    }

    public void setNumVisitantes(int numVisitantes) {
        this.numVisitantes = numVisitantes;
    }
}
