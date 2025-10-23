package structuriRepetitive;

import org.testng.annotations.Test;

public class StructuriRepetitive {
    //structuri repetitive: sunt patru tipuri: for, while, for-each, do-while

    @Test

    public void metodaTest(){
//        afisareNumere(100);
        afisareNumerePare(100);

    }
    //afisam primele n numere
    public void afisareNumere(int capat){
        for(int index=0; index<capat; index++){
            System.out.println("vreau sa afisez numarul "+index);
        }
//afisam numerele pare de la 0 la 50
        }
    public void afisareNumerePare(int capat){
        for (int index=0; index<=capat; index++){
            if (index%2==0){
                System.out.println("vreau sa afisez: "+index);
            }
        }

    }

}
