package variabilaMetoda;

import org.testng.annotations.Test;

public class Animal {
    public String tipAnimal;
    public boolean mamifer;
    public int varsta;
    public double greutate;
    @Test
    public void metodaTest() {
////        tipAnimal = "caine";
//        mamifer = true;
//        varsta = 5;
//        greutate = 25.7;
        prezentareAnimal("caine",true,5,25.7);
        prezentareAnimal("pisica",true,8,5.9);
        prezentareAnimal("porumbel",false,2,0.78);
//        System.out.print("animalul este: " + tipAnimal);
//        System.out.print("animalul este mamifer: " + mamifer);
//        System.out.print("varsta animalului este: " + varsta);
//        System.out.print("greutatea este mamifer: " + greutate);
    }
            public void prezentareAnimal(String tipAnimal,boolean mamifer,int varsta,double greutate){;
        int pret=50;
        //pretul animalului e declarat aici in metoda locala - nu va fi afisata public

            System.out.println("animalul este: "+tipAnimal);
            System.out.println("animalul este mamifer: "+mamifer);
            System.out.println("varsta animalului este: "+varsta);
            System.out.println("greutatea este mamifer: "+greutate);
                System.out.println();
    }
}
