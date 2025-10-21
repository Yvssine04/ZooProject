package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;
import java.util.Scanner;

public class ZooManagement {

    public static void main(String[] args) {

        // === Ancienne version du TP (avec attributs simples) ===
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

        // === Création d'animaux terrestres ===
        Animal lion = new Animal("Feline", "Lion", 5, true);
        Animal tiger = new Animal("Feline", "Tiger", 4, true);
        Animal elephant = new Animal("Elephantidae", "Elephant", 10, true);
        Animal lion2 = new Animal("Feline", "Lion", 3, true); // même nom que lion

        // === Ajout des animaux terrestres ===
        System.out.println("=== Ajout d'animaux terrestres ===");
        System.out.println(myZoo.addAnimal(lion));
        System.out.println(myZoo.addAnimal(tiger));
        System.out.println(myZoo.addAnimal(elephant));
        System.out.println(myZoo.addAnimal(lion2)); // devrait refuser car même nom
        System.out.println(myZoo.addAnimal(new Animal("Primate", "Monkey", 2, true)));

        System.out.println();

        // === Suppression d'animaux ===
        System.out.println("=== Suppression ===");
        myZoo.removeAnimal(tiger);
        Animal giraffe = new Animal("Giraffidae", "Giraffe", 7, true);
        myZoo.removeAnimal(giraffe);

        System.out.println();
        myZoo.displayZoo();
        myZoo.displayAnimals();

        // === Ajout d'animaux aquatiques ===
        System.out.println("\n=== Ajout d'animaux aquatiques ===");
        Dolphin d1 = new Dolphin("Delphinidae", "Flipper", 8, true, "Mer Méditerranée", 40.5f);
        Dolphin d2 = new Dolphin("Delphinidae", "Blue", 5, true, "Océan Atlantique", 35.2f);
        Penguin p1 = new Penguin("Spheniscidae", "Pingu", 3, false, "Antarctique", 15.5f);
        Penguin p2 = new Penguin("Spheniscidae", "Snowy", 4, false, "Arctique", 22.8f);

        myZoo.addAquaticAnimal(d1);
        myZoo.addAquaticAnimal(d2);
        myZoo.addAquaticAnimal(p1);
        myZoo.addAquaticAnimal(p2);

        // === Affichage des animaux aquatiques ===
        System.out.println("\n=== Liste des animaux aquatiques ===");
        myZoo.dispalyAquaticAnimal(null); // la méthode affiche tous les aquatiques

        // === Nombre d'animaux aquatiques par type ===
        System.out.println("\n=== Nombre d'animaux aquatiques par type ===");
        myZoo.displayNumberOfAquaticsByType();

        // === Profondeur maximale des pingouins ===
        System.out.println("\n=== Profondeur maximale atteinte par un pingouin ===");
        float maxDepth = myZoo.maxPenguinSwimmingDepth();
        System.out.println("Profondeur maximale : " + maxDepth + " mètres");

        // === Comparaison avec un autre zoo ===
        System.out.println("\n=== Comparaison de deux zoos ===");
        Zoo anotherZoo = new Zoo("Zoo Friguia", "Hammamet");
        anotherZoo.addAnimal(new Animal("Primate", "Monkey", 2, true));
        Zoo.comparerZoo(myZoo, anotherZoo);

        // === Interaction avec l'utilisateur ===
        System.out.println("\n=== Interaction avec l'utilisateur ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez le nom du zoo : ");
        String zooName = sc.nextLine();

        System.out.print("Entrez le nombre de cages : ");
        int nbrCages = sc.nextInt();

        System.out.println(zooName + " comporte " + nbrCages + " cages");

        sc.close();

        // === Affichage général du zoo ===
        System.out.println("\n=== Informations générales ===");
        myZoo.displayZoo();
        System.out.println(myZoo.toString());
    }
}
