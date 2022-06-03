package escenarios;

import islas.deExhibicion.Nublar;
import java.io.Serializable;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class JurassicPark extends Escenarios implements Serializable {

    public JurassicPark() {
        super(100000, new Nublar());
    }

}
