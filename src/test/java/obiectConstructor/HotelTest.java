package obiectConstructor;
import org.testng.annotations.Test;
import java.util.Arrays;
public class HotelTest {

    @Test
    public void hotelTest(){
        Hotel Ela = new Hotel("Ela", "Strada Ulitei 10", "Gorj", "Romania", 1,
                Arrays.asList("bed", "aer curat", "foc de tabara"), 100);
        Ela.afisareInfoHotel();
        Ela.calculeazaPretCamera();
        System.out.println(" ");

        Hotel Doina = new Hotel("Doina", "Strada Laturalnica 35", "Corabia", "Romania", 2,
                Arrays.asList("bed", "mic dejun", "plimbari ecvestre"), 200);
        Doina.afisareInfoHotel();
        Doina.calculeazaPretCamera();
        System.out.println(" ");

        Hotel Tara = new Hotel("Tara", "Strada Principala 87", "Craiova", "Romania", 3,
                Arrays.asList("spalatorie", "piscina", "acces persoane cu dizabilitati"), 300);
        Tara.afisareInfoHotel();
        Tara.calculeazaPretCamera();
        System.out.println(" ");

       }
    }
