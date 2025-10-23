package Tema;

import org.testng.annotations.Test;

public class Masina {
    public String marca;
    public String culoare;
    public int vechime;
    public double viteza;
    public boolean eElectrica;

    @Test

    public void prezentareStudent() {
        marca = "Tico";
        culoare = "Verde";
        vechime = 39;
        viteza = 56.8;
        eElectrica = false;
        System.out.print(marca);
        System.out.print(culoare);
        System.out.print(vechime);
        System.out.print(viteza);
        System.out.print(eElectrica);

//        System.out.print(marca+" ");
//        System.out.print(culoare+" ");
//        System.out.print(vechime+" ");
//        System.out.print(viteza+" ");
//        System.out.print(eElectrica+" ");

//        System.out.print(marca+" "+culoare+" "+vechime+" "+viteza+" "+eElectrica+" ");

        System.out.println("marca masinii este "+marca);
        System.out.println("culoarea masinii este "+culoare);
        System.out.println("vechime masinii este "+vechime);
        System.out.println("viteza masinii este "+viteza);
        System.out.println("are studentul restante "+eElectrica);

    }
}
