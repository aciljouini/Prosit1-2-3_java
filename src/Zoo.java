// prosit 2 :
public class Zoo {
    public Animal[] animals;
    public String name;
    public String city;
    public final int nbrCages = 25;
    public int nbrAnimals; // compteur d’animaux

    // Constructeur paramétré
    public Zoo (String name,String city) {
        this.animals = new Animal[nbrCages];
        this.name = name;
        this.city = city;
        nbrAnimals = 0;
    }

    // Constructeur non paramétré
    public Zoo () {}
    /*public String toString() {
        return "Zoo { name=" + name + ", city=" + city + ", nbrCages=" + nbrCages + "nombre d'animaux :" + nbrAnimals + " }";
    }*/

    // displayZoo pour afficher le zoo
    public void displayZoo() {
        System.out.println("Zoo { name=" + name + ", city=" + city + ", nbrCages=" + nbrCages + ", nombre d'animaux :" + nbrAnimals + " }");
    }

    // prosit 3 :

    // Ajouter un animal (Instruction 10)
    public boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            System.out.println("Le zoo est plein, impossible d’ajouter " + animal.name);
            return false;
        }

        for (int i = 0; i < nbrAnimals; i++) {
            if (animals[i].name.equals(animal.name)) {
                System.out.println("Animal déjà existant: " + animal.name);
                return false;
            }
        }
        animals[nbrAnimals] = animal;
        nbrAnimals++;
        return true;
    }

    // Afficher les animaux du zoo (Instruction 11)
    public void showAnimals() {
        if (nbrAnimals == 0) {
            System.out.println("Aucun animal dans le zoo.");
        } else {
            System.out.println("Liste des animaux du zoo " + name + ":");
            for (int i = 0; i < nbrAnimals; i++) {
                System.out.println((i + 1) + ") " + animals[i]);
            }
        }
    }

    // Rechercher un animal selon son nom (Instruction 11)
    public int searchAnimal(Animal animal) {
        for (int i = 0; i < nbrAnimals; i++) {
            if (animals[i].name.equals(animal.name)) {
                return i;
            }
        }
        return 0;
    }

    // Supprimer un animal(Instruction 13)
    public boolean removeAnimal(Animal animal) {
        int i = searchAnimal(animal);
        if (i == 0) {
            return false;
        }
        // Décaler les animaux
        for (int j = i; j < nbrAnimals - 1; j++) {
            animals[j] = animals[j + 1];
        }
        animals[nbrAnimals - 1] = null;
        nbrAnimals--;
        return true;
    }

    // Vérifier si le zoo est plein(Instruction 15)
    public boolean isZooFull() {
        return nbrAnimals >= nbrCages;
    }

    // Comparer deux zoos(Instruction 16)
    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1.nbrAnimals > z2.nbrAnimals) {
            return z1;
        } else {
            return z2;
        }
    }
}
