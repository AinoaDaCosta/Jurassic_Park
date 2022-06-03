package escenarios;

import islas.deExhibicion.Matanceros;
import java.io.Serializable;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class Evolution extends Escenarios implements Serializable {

    public Evolution() {
        super(150000, new Matanceros());
    }
}
