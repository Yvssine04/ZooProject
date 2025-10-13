package tn.esprit.gestionzoo.entities;

public class Zoo {
    private Animal[] animals;
    private String name;
    private String city;
    static final int NBR_CAGES = 25;
    private int nbrAnimals;

    public Zoo(String name, String city) {
        this.name = name;
        this.city = city;
        this.animals = new Animal[NBR_CAGES];
        this.nbrAnimals = 0;
    }

    public void displayZoo(){
        System.out.println("tn.esprit.gestionzoo.entities.Zoo :" + name);
        System.out.println("Ville :" + city);
        System.out.println("Nombre de cages :" + NBR_CAGES);
    }

    public boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            System.out.println("Impossible d'ajouter " + animal.getName() + " : le zoo est plein !");
            return false;
        }
        if (searchAnimal(animal) != -1) {
            System.out.println("Impossible d'ajouter " + animal.getName() + " : animal déjà présent !");
            return false;
        }
        animals[nbrAnimals] = animal;
        nbrAnimals++;
        return true;
    }

    public boolean removeAnimal(Animal animal){
        int index = searchAnimal(animal);
        if (index == -1) {
            System.out.println("Impossible de supprimer " + animal.getName() + " : animal non trouvé !");
            return false;
        }
        for (int i = index; i < nbrAnimals - 1; i++) {
            animals[i] = animals[i + 1];
        }
        animals[nbrAnimals - 1] = null;
        nbrAnimals--;
        System.out.println(animal.getName() + " a été supprimé avec succès ");
        return true;
    }

    public void displayAnimals(){
        System.out.println("Animaux du zoo :");
        for (int i = 0; i < nbrAnimals; i++){
            System.out.println("- " + animals[i]);
        }
    }

    public int searchAnimal(Animal animal){
        for (int i = 0; i < nbrAnimals; i++){
            if (animals[i].getName().equals(animal.getName())) {
                return i;
            }
        }
        return -1;
    }

    public boolean isZooFull(){
        return nbrAnimals == NBR_CAGES;
    }

    public static Zoo comparerZoo(Zoo z1, Zoo z2){
        if (z1.nbrAnimals > z2.nbrAnimals){
            System.out.println(z1.name + " a le plus d'animaux que " + z2.name);
            return z1;
        } else {
            System.out.println(z2.name + " a le plus d'animaux que " + z1.name);
            return z2;
        }
    }

    @Override
    public String toString(){
        return "tn.esprit.gestionzoo.entities.Zoo[name=" + name + ", city=" + city + ", nbrCages=" + NBR_CAGES + "]";
    }
}
