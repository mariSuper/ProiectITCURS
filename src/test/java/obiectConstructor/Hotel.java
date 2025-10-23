package obiectConstructor;
import java.util.List;
public class Hotel {

    public String nume;
    public String adresa;
    public String oras;
    public String tara;
    public int numarStele;
    public List<String> facilitati;
    public int pretCamera;

    public Hotel(String nume, String adresa, String oras, String tara, int numarStele,
                 List<String> facilitati, int pretCamera) {
        this.nume = nume;
        this.adresa = adresa;
        this.oras = oras;
        this.tara = tara;
        this.numarStele = numarStele;
        this.facilitati = facilitati;
        this.pretCamera = pretCamera;
//        this.calculeazaPretCamera();
    }
    public void afisareInfoHotel() {
        System.out.println("Numele hotelului este: " + nume);
        System.out.println("Adresa hotelului este: " + adresa);
        System.out.println("Hotelul se afla in orasul: " + oras);
        System.out.println("Hotelul se afla in: " + tara);
        System.out.println("Hotelul are numarul de stele: " + numarStele);
        System.out.println("Facilitatile hotelului sunt: " + facilitati);
        //Afiseaza facilitatile separate prin virgula
        System.out.println(String.join( ", ", facilitati));
//        System.out.println("Pretul camerei este: " + pretCamera);
    }
    public void calculeazaPretCamera() {
        if (numarStele == 1) {
            System.out.println("Pretul camerei la 1 stea: 100 RON");
        } else if (numarStele == 2) {
            System.out.println("Pretul camerei la 2 stele: 200 RON");
        } else if (numarStele == 3) {
            System.out.println("Pretul camerei la 3 stele: 300 RON");
        } else {
            System.out.println("Clasificare necunoscuta, nu se poate calcula pretul.");
        }
    }
}


