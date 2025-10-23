package obiectConstructor;

import java.util.List;

public class Masina {

    //Constructor
    //Constructor = are rol de a initializa variabilele unei clase
    //El stabileste valorile de pornire ale proprietatilor unui obiect
    //Cum recunoastem un Constructor
    //1. Numele Constructorului este intotdeuna indentic cu numele clasei
    //2. de cele mai multe ori C este declarat ca public
    //intr-o clasa putem avea mai multi constructori
    //acestia se deosebesc intre ei prin: numarul de parametrii sau tipul parametrilor
    //important de stiut o clasa contine intotdeauna un constructor default

    //Constructorii pot fi de doua tipuri: C fara parametrii (default) si C cu parametrii (costum - definit de programatori)

    //Obiect
    //un Obiect este instanta unei clase
    //intr-o clasa putem defini cate clase dorim
    //un Obiect se diferentiaza prin numele lor
    //fiecare Obiect poate avea valori diferite pt aceleasi proprietati
    //recunoastem un O dupa cuvantul cheie 'NEW'
    //Structura generala este tipObiect numeObiect = new tipObiect();
    //exemplu concret: Masina(tipul obiectului) Masina dacia = new Masina();

    public String marca;
    public String model;
    public int an;
    public String culoare;
    public List<String> dotariInterioare;
    public boolean electrica;
    public int pret;
    public int pretFinal;

    // 🔹 Constructor COMPLET (cu preț specificat)
    public Masina(String marca, String model, int an, String culoare,
                  List<String> dotariInterioare, boolean electrica, int pret) {
        this.marca = marca;
        this.model = model;
        this.an = an;
        this.culoare = culoare;
        this.dotariInterioare = dotariInterioare;
        this.electrica = electrica;
        this.pret = pret;
        this.calculImpozit();
    }

    // 🔹 Constructor cu preț implicit 0
    public Masina(String marca, String model, int an, String culoare,
                  List<String> dotariInterioare, boolean electrica) {
        this.marca = marca;
        this.model = model;
        this.an = an;
        this.culoare = culoare;
        this.dotariInterioare = dotariInterioare;
        this.electrica = electrica;
        this.pret = 0; // valoare implicită
        this.calculImpozit();
    }

    // 🔹 Metodă de prezentare
    public void prezentareMasina() {
        System.out.println("Marca masinii este: " + marca);
        System.out.println("Modelul masinii este: " + model);
        System.out.println("Anul masinii este: " + an);
        System.out.println("Culoarea masinii este: " + culoare);
        System.out.println("Dotarile interioare ale masinii sunt: " + dotariInterioare);
        System.out.println("Este masina electrica: " + electrica);
        if (pret!=0){
            System.out.println("Pretul de baza al masinii este "+pret);
            calculPret();
        }

        calculPret();
    }

    // 🔹 Calcul impozit
    public void calculImpozit() {
        if (an <= 2000) {
            System.out.println("Impozitul pe masina este de 50 RON");
        } else if (an >= 2005 && an <= 2015) {
            System.out.println("Impozitul este de 100 RON");
        } else if (an >= 2015) {
            System.out.println("Impozitul este de 200 RON");
        }
    }

    // 🔹 Calcul preț final în funcție de dotări
    public void calculPret() {
        if (dotariInterioare.isEmpty()) {
            pretFinal = pret;
        } else {
            int dotari = 0;
            for (String dotare : dotariInterioare) {
                switch (dotare) {
                    case "-Aer conditionat":
                        dotari += 1000;
                        break;
                    case "-Incalzire in scaune":
                        dotari += 2000;
                        break;
                    case "-Dezaburire parbriz":
                        dotari += 500;
                        break;
                }
            }
            pretFinal = pret + dotari;
        }
        System.out.println("Pretul final al masinii este: " + pretFinal + " RON");
    }
}