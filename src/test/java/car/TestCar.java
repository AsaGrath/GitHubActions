package car;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestCar {

    @Test
    public void testCar() {

        //Skapa ett objekt av Car
        Car car = new Car();

        //metod för att lägga till regnummer (tex OMX123)
        String regNbr = "OMX123";
        car.setRegNbr(regNbr);

        //Hämta regnummer (spara som faktiskt resultat)
        String actual = car.getRegNbr();

        //Förväntat resultat(tex OMX123)
        //Jämför förväntat och faktiskt resultat
        assertEquals(regNbr, actual);
    }
}