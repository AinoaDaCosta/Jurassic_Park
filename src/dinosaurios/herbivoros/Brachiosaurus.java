package dinosaurios.herbivoros;

import dinosaurios.Dinosaurios;
import enumerados.TipoDeAlimentación;
import enumerados.TipoDeMedio;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class Brachiosaurus extends Dinosaurios {

    public Brachiosaurus() {
        super(TipoDeMedio.Terrestre, TipoDeAlimentación.Herbívoro, 0,
                12, 100.00, 0, 2, "Brachiosaurus");
    }
}
