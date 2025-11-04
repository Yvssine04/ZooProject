package tn.esprit.gestionzoo.entities;

public abstract class Aquatic extends Animal {
    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    private String habitat;

    public Aquatic(String family, String name, int age, boolean isMammal, String habitat){
        super(family, name, age, isMammal);
        this.habitat=habitat;
    }
    public String getHabitat(){
        return habitat;
    }

    public abstract void swim();


    @Override
    public String toString(){
        return super.toString() + "\n habitat :"+habitat;
    }

}


