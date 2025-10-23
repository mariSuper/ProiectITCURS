package structuriAlternative;

import org.testng.annotations.Test;

public class StructuriAlternative {
    //In programare exista 2 tipuri de structuri: alternative si repetitive
    //Structuri alternative: if ... then ... else/switch ... case
    @Test
    public void metodaTest() {
//        verificaPersoanaMajora(16);
//        verificaPersoanaMajora(21);
//        vericareNumarPar(25);
//        vericareNumarPar(20);
        zileleSaptamanii(8);
    }
    public void verificaPersoanaMajora(int varsta) {
        if (varsta>=18){
            System.out.println("persoana cu varsta de "+varsta+" ani e majora");
        }
        else{
            System.out.println("persoana cu varsta de "+varsta+" ani e minora");
        }
    }
    public void vericareNumarPar(int numar){

        if (numar%2==0){
            System.out.println(numar+" Este numar par");
        }
        else {
            System.out.println(numar+" Este numar impar");
        }
    }

    // la if compilatorul evalueaza fiecare conditie pas cu pas
    //la switch compilatorul sare direct la valoarea pe care i-o dam noi in case

    public void zileleSaptamanii(int zi){
        switch (zi){
            case 1:
                System.out.println("Astazi este luni");
                break;
            case 2:
                System.out.println("Astazi este marti");
                break;
            case 3:
                System.out.println("Astazi este miercuri");
                break;
            case 4:
                System.out.println("Astazi este joi");
                break;
            case 5:
                System.out.println("Astazi este vineri");
                break;
            case 6:
                System.out.println("Astazi este sambata");
                break;
            case 7:
                System.out.println("Astazi este duminca");
                break;
            default:
                System.out.println("nu mai exista zile");
        }
    }

}
