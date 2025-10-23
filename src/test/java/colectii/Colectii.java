package colectii;

import org.testng.annotations.Test;

import java.util.*;

public class Colectii {
    //array, list set/map

@Test
    public void metodaTest(){
//cursantiArray();
//    cursantiList();
    listaMasini();
//    exemple();
//    tariOrase();
//    caietRetete();
}
public void cursantiArray(){
    String[] cursanti= new String[6];
    cursanti[0]="Mihaela";
    cursanti[1]="Ioana";
    cursanti[2]="Mari";
    cursanti[3]="Mada";
    cursanti[4]="Ion";

    for (int index=0; index< cursanti.length; index++){
        System.out.println("numele cursantului este "+cursanti[index]);
    }
}
public void cursantiList(){
    List<String> cursanti =new ArrayList<>();
    cursanti.add("Mada");
    cursanti.add("Mari");
    cursanti.add("Raluca");
    cursanti.add("Ion");
    for (int index=0; index < cursanti.size();index++) {
        System.out.println("numele cursantului este: " + cursanti.get(index));
    }
}
public void listaMasini(){

    List<String> masini= new ArrayList<>();
    masini.add("Dacia");
    masini.add("Volvo");
    masini.add("BMW");
    masini.add("Skoda");
    for (int index=0; index < masini.size();index++) {
        System.out.println("Numele masinii este " + masini.get(index));
    }
}
//Maps - cheie = valoare
//parcurgerea se face pe baza cheilor folosind un set
    public void exemple(){
        Map<String, String> elemente =new HashMap<>();
        elemente.put("Masina", "Dacia");
        elemente.put("persoana", "Alex");
        elemente.put("telefon", "iPhone 3");

        for (String key:elemente.keySet()){
            System.out.println("Cheia este "+key);
            System.out.println("valoarea este "+elemente.get(key));
        }

    }
    public void tariOrase(){
    Map<String, List<String>>  obiecte =new HashMap<>();
    List<String> oraseRomania = Arrays.asList("Cluj", "Bucuresti", "Timisoara");
        List<String> oraseItalia = Arrays.asList("Torino", "Roma", "Verona");
        List<String> oraseSpania = Arrays.asList("Madrid", "Barcelona", "Valencia");

        obiecte.put("Romania", oraseRomania);
        obiecte.put("Italia", oraseItalia);
        obiecte.put("Spania", oraseSpania);

        for (String key:obiecte.keySet()){
            System.out.println("Tara este: "+key);
            System.out.println("Orasele sunt "+obiecte.get(key));
        }
    }
    public void caietRetete(){
    Map<String,List<String>> ingrediente=new HashMap<>();
        List<String> ingredienteSupaPui = Arrays.asList("pui", "legume", "apa");
        List<String> ingredienteSarmale = Arrays.asList("varza", "carne", "bulion");
        List<String> ingredienteDesert = Arrays.asList("cacao", "oua", "faina");

        ingrediente.put("Supa pui", ingredienteSupaPui);
        ingrediente.put("Sarmale", ingredienteSarmale);
        ingrediente.put("Negresa", ingredienteDesert);

        for (String key:ingrediente.keySet()){
            System.out.println("Reteta este: "+key);
            System.out.println("Ingredientele sunt "+ingrediente.get(key));
        }
    }

}