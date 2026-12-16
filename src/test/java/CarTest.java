import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CarTest {

    @Test
    public void setAndCheckRegistrationNumber() {

        String actual;
        String expected = "OMX123";
        //Skapa ett objekt av Car + autogenerera Car
        Car car = new Car();

        //Metod för att lägga till registeringsnummer (t.ex. OMX123)
        car.setRegNmbr(expected);

        //Hämta registeringsnummer (spara som faktiskt resultat)
        actual = car.getRegNmbr();
        //Förväntat resultat (t.ex. OMX123)
        //Jämför förväntat och faktiskt resultat
        assertEquals(expected, actual);


    }
}
