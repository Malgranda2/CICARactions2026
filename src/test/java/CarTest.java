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
        car.setRegNmbr(expected + "1");

        //Hämta registeringsnummer (spara som faktiskt resultat)
        actual = car.getRegNmbr();
        //Förväntat resultat (t.ex. OMX123)
        //Jämför förväntat och faktiskt resultat
        assertEquals(expected, actual);
    }

    @Test
    public void rejectsRegNmbrsThatArentSixCharactersLong() {

        String actual;
        String regNmbr = "OMX123";
        String expected = "ABC123";
        //Skapa ett objekt av Car + autogenerera Car
        Car car = new Car();

        //Metod för att lägga till registeringsnummer (t.ex. OMX123)
        car.setRegNmbr(regNmbr);

        //Hämta registeringsnummer (spara som faktiskt resultat)
        actual = car.getRegNmbr();
        //Förväntat resultat (t.ex. OMX123)
        //Jämför förväntat och faktiskt resultat
        assertEquals(expected, actual);
    }
}
