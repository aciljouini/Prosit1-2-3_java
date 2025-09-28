// prosit 2 :
public class Animal {
    public String family;
    public String name;
    public int age;
    public boolean isMammal;

    // Constructeur paramétré
    public Animal(String family, String name, int age, boolean isMammal) {
        this.family = family;
        this.name = name;
        this.age = age;
        this.isMammal = isMammal;
    }

    // Constructeur non paramétré
    public Animal() {}

    // toString pour afficher l’animal
    public String toString() {
        return "Animal{" + "family=" + family + ", name=" + name + ", age=" + age+"}";
    }
}
