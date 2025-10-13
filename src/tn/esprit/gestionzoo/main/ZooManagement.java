package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Terrestrial;
import tn.esprit.gestionzoo.entities.Zoo;
import java.util.Scanner;

public class ZooManagement {

    public static void main(String[] args) {

        // Ancienne version du TP (avec attributs simples)
        /*
        int nbrCages = 20;
        String zooName = "my zoo";
        tn.esprit.gestionzoo.entities.Animal lion = new tn.esprit.gestionzoo.entities.Animal();
        lion.name = "simba";
        lion.family = "felidae";
        lion.age = 5;
        lion.isMammal = true;

        tn.esprit.gestionzoo.entities.Zoo myZoo = new tn.esprit.gestionzoo.entities.Zoo();
        myZoo.name = "safari park";
        myZoo.city = "tunis";
        myZoo.nbrCages = 25;
        myZoo.animals[0] = lion;

        ZooManagement zoo = new ZooManagement();
        System.out.println(zoo.zooName + " comporte " + zoo.nbrCages + " cages");
        */

        // === Nouvelle version orientée objet ===
        Zoo myZoo = new Zoo("Safari Park", "Tunis");

        Animal lion = new Animal("Feline", "Lion", 5, true);
        Animal tiger = new Animal("Feline", "Tiger", 4, true);
        Animal elephant = new Animal("Elephantidae", "Elephant", 10, true);
        Animal lion2 = new Animal("Feline", "Lion", 3, true); // même nom que lion

        // Ajout des animaux
        System.out.println(myZoo.addAnimal(lion));
        System.out.println(myZoo.addAnimal(tiger));
        System.out.println(myZoo.addAnimal(elephant));
        System.out.println(myZoo.addAnimal(lion2));
        System.out.println(myZoo.addAnimal(new Animal("Primate", "Monkey", 2, true)));

        System.out.println();

        // Suppression
        myZoo.removeAnimal(tiger);
        Animal giraffe = new Animal("Giraffidae", "Giraffe", 7, true);
        myZoo.removeAnimal(giraffe);

        System.out.println();
        myZoo.displayZoo();
        myZoo.displayAnimals();

        // === Interaction avec l'utilisateur ===
        System.out.println();
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez le nom du zoo : ");
        String zooName = sc.nextLine();

        System.out.print("Entrez le nombre de cages : ");
        int nbrCages = sc.nextInt();

        System.out.println(zooName + " comporte " + nbrCages + " cages");

        sc.close();
    }
}
