package dinosaurios.carnivoros;

import dinosaurios.Dinosaurios;
import enumerados.TipoDeAlimentación;
import enumerados.TipoDeMedio;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class Velociraptor extends Dinosaurios {

    public Velociraptor() {
        super(TipoDeMedio.Terrestre, TipoDeAlimentación.Carnívoro,
                0, 38, 100.00, 0, 8, "Velociraptor");
    }
}
