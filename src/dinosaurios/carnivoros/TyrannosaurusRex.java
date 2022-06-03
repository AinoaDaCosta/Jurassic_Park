package dinosaurios.carnivoros;

import dinosaurios.Dinosaurios;
import enumerados.TipoDeAlimentación;
import enumerados.TipoDeMedio;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class TyrannosaurusRex extends Dinosaurios {

    public TyrannosaurusRex() {
        super(TipoDeMedio.Terrestre, TipoDeAlimentación.Carnívoro, 0,
                24, 100.00, 0, 5, "TyrannosaurusRex");
    }
}
