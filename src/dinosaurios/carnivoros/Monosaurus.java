package dinosaurios.carnivoros;

import dinosaurios.Dinosaurios;
import enumerados.TipoDeAlimentación;
import enumerados.TipoDeMedio;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class Monosaurus extends Dinosaurios {

    public Monosaurus() {
        super(TipoDeMedio.Acuático, TipoDeAlimentación.Carnívoro, 0, 42,
                100.00, 0, 10, "Monosaurus");
    }
}
