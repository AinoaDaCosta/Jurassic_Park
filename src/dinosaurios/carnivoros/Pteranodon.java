package dinosaurios.carnivoros;

import dinosaurios.Dinosaurios;
import enumerados.TipoDeAlimentación;
import enumerados.TipoDeMedio;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class Pteranodon extends Dinosaurios {

    public Pteranodon() {
        super(TipoDeMedio.Volador, TipoDeAlimentación.Carnívoro, 0,
                16, 100.00, 0, 2, "Pteranodon");
    }
}
