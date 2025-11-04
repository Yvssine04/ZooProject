package tn.esprit.gestionzoo.entities;

public class Animal {
    protected String family;
    protected String name;
    protected int age;
    protected boolean isMammal;

    public Animal() {

    }

    public Animal(String family, String name, int age, boolean isMammal){
        this.family = family;
        this.name = name;
        if ( age > 0)
            this.age = age;
        else
            this.age = 0;
        this.age = age;
        this.isMammal = isMammal;
    }

    // Getters nécessaires
    public String getName() {
        return name;
    }

    public void setAge(int age) {
        if  (age > 0)
            this.age = age;
        else
            this.age = 0;
        System.out.println("age negative");
    }

    public int getAge(){
        return age;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "family='" + family + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", isMammal=" + isMammal +
                '}';
    }
}
