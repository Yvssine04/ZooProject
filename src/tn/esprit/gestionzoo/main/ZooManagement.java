package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;
import java.util.Scanner;

public class ZooManagement {

    public static void main(String[] args) {

        /*
        ====================== 🔵 Ancienne version du TP ======================
        Zoo myZoo = new Zoo("Safari Park", "Tunis");

        Animal lion = new Animal("Feline", "Lion", 5, true);
        Animal tiger = new Animal("Feline", "Tiger", 4, true);
        Animal elephant = new Animal("Elephantidae", "Elephant", 10, true);
        Animal lion2 = new Animal("Feline", "Lion", 3, true);

        System.out.println("=== Ajout d'animaux terrestres ===");
        System.out.println(myZoo.addAnimal(lion));
        System.out.println(myZoo.addAnimal(tiger));
        System.out.println(myZoo.addAnimal(elephant));
        System.out.println(myZoo.addAnimal(lion2));
        System.out.println(myZoo.addAnimal(new Animal("Primate", "Monkey", 2, true)));

        System.out.println();

        System.out.println("=== Suppression ===");
        myZoo.removeAnimal(tiger);
        Animal giraffe = new Animal("Giraffidae", "Giraffe", 7, true);
        myZoo.removeAnimal(giraffe);

        System.out.println();
        myZoo.displayZoo();
        myZoo.displayAnimals();

        System.out.println("\n=== Ajout d'animaux aquatiques ===");
        Dolphin d1 = new Dolphin("Delphinidae", "Flipper", 8, true, "Mer Méditerranée", 40.5f);
        Dolphin d2 = new Dolphin("Delphinidae", "Blue", 5, true, "Océan Atlantique", 35.2f);
        Penguin p1 = new Penguin("Spheniscidae", "Pingu", 3, false, "Antarctique", 15.5f);
        Penguin p2 = new Penguin("Spheniscidae", "Snowy", 4, false, "Arctique", 22.8f);

        myZoo.addAquaticAnimal(d1);
        myZoo.addAquaticAnimal(d2);
        myZoo.addAquaticAnimal(p1);
        myZoo.addAquaticAnimal(p2);

        System.out.println("\n=== Liste des animaux aquatiques ===");
        myZoo.dispalyAquaticAnimal(null);

        System.out.println("\n=== Nombre d'animaux aquatiques par type ===");
        myZoo.displayNumberOfAquaticsByType();

        System.out.println("\n=== Profondeur maximale atteinte par un pingouin ===");
        float maxDepth = myZoo.maxPenguinSwimmingDepth();
        System.out.println("Profondeur maximale : " + maxDepth + " mètres");

        System.out.println("\n=== Comparaison de deux zoos ===");
        Zoo anotherZoo = new Zoo("Zoo Friguia", "Hammamet");
        anotherZoo.addAnimal(new Animal("Primate", "Monkey", 2, true));
        Zoo.comparerZoo(myZoo, anotherZoo);

        System.out.println("\n=== Interaction avec l'utilisateur ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez le nom du zoo : ");
        String zooName = sc.nextLine();

        System.out.print("Entrez le nombre de cages : ");
        int nbrCages = sc.nextInt();

        System.out.println(zooName + " comporte " + nbrCages + " cages");

        sc.close();

        System.out.println("\n=== Informations générales ===");
        myZoo.displayZoo();
        System.out.println(myZoo.toString());
        =======================================================================
        */


        // ===================== 🟢 Nouvelle version avec exceptions =====================
        // Zoo avec seulement 3 cages
        Zoo zoo = new Zoo("MyZoo", "Tunis");

        // Animaux à tester
        Animal a1 = new Animal("Lion", "Félin", 5, true);
        Animal a2 = new Animal("Tigre", "Félin", -2, true); // Âge invalide
        Animal a3 = new Animal("Éléphant", "Mammifère", 10, true);
        Animal a4 = new Animal("Girafe", "Mammifère", 7, true); // Dépasse la capacité

        // Tentatives d’ajout avec gestion des exceptions
        try {
            zoo.addAnimal(a1);
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        System.out.println("Nombre total d’animaux : " + zoo.getNbrAnimals());
        System.out.println("------------------------------");

        try {
            zoo.addAnimal(a2);
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        System.out.println("Nombre total d’animaux : " + zoo.getNbrAnimals());
        System.out.println("------------------------------");

        try {
            zoo.addAnimal(a3);
            zoo.addAnimal(a4);
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        System.out.println("Nombre total d’animaux : " + zoo.getNbrAnimals());
        // =====================================================================
    }
}
