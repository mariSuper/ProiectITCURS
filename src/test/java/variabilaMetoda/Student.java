package variabilaMetoda;

import org.testng.annotations.Test;

public class Student {

    //o clasa este un sablon care defineste comportamentul unei entitati din viata reala
    //intr-un fisier Java recunoastem o clasa dupa cuvantul cheie 'class'
    //o clasa este obligatoriu sa aiba un nume
    //o clasa contine variabile si metode
    //o viariabila este proprietatea unei clase
    //o variabila poate fi de doua feluri: globala si locala
    //globala este o variabila pe care o declaram la inceputul clasei si este vizibila in tot fisierul
    // locala e o variabila pe care o declaram in interiorul unei metode si este vizibila doar acolo
    //o variabila globala trebuie sa contina un access control (public), tip de data si un nume
    //o variabila nu trebuie sa contina tot timpul o valoare

    public String nume;
    public String prenume;
    public int varsta;
    public double inaltime;
    public float greutate;
    public String adresa;
    public char sex;
    public boolean areRestante;

    //o metoda este actiunea unei clase
    //o clasa poate avea mai multe metode care se diferentiaza prin numele lor
    //metodele pot fi de doua feluri: void si return
    //o metoda cu void are ca rol sa execute actiunea si si sa o afiseze
    //o metoda cu void trebuie sa contina access control (public), cuvantul cheie 'void', numele metodei () si {}

    @Test

    public void prezentareStudent() {
        nume = "Mreana";
        prenume = "Mariana";
        varsta = 48;
        inaltime = 1.60;
        greutate = 66.5f;
        adresa = "Smaraldului 37";
        sex = 'f';
        areRestante = false;
        //pentru a selecta intregul test apas Ctrl+A
        //pentru a alinia inrtregul cod apas Ctr+ALT+L
        //Ctrl+Z revine la ce era inainte

//        System.out.print(nume+ " "+prenume+ " "+varsta+ " "+inaltime+ " "+greutate+ " "+adresa+ " "+sex+ " "+areRestante+ " ");
//        System.out.print(prenume+ " ");
//        System.out.print(varsta+ " ");
//        System.out.print(inaltime+ " ");
//        System.out.print(greutate+ " ");
//        System.out.print(adresa+ " ");
//        System.out.print(sex+ " ");
//        System.out.print(areRestante+ " ");


        //concatenarea este lipirea a unui sau a mai multor stringuri; si lipirea se face cu plus"" si spatiu intre

        System.out.println("numele studentului este "+nume);
        System.out.println("prenumele studentului este "+prenume);
        System.out.println("varsta studentului este "+varsta);
        System.out.println("inaltimea studentului este "+inaltime);
        System.out.println("greutatea studentului este "+greutate);
        System.out.println("adresa studentului este "+adresa);
        System.out.println("sexul studentului este "+sex);
        System.out.println("are studentul restante "+areRestante);

        //print inseamna ca afiseaza val si ramane pe randul curent
//        //println 'printline' inseamna ca afiseaza valoarea si sare la randul urmator

    }

}
