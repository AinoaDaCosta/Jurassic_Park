package escenarios;

import islas.deExhibicion.SanDiego_isla;
import java.io.Serializable;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class SanDiego extends Escenarios implements Serializable {

    public SanDiego() {
        super(50000, new SanDiego_isla());
    }
}
