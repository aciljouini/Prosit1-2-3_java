//import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        /*ZooManagement zm = new ZooManagement();
        Scanner sc = new Scanner(System.in);


        do {
            System.out.print("Entrez le nom du zoo : ");
            zm.zooName = sc.nextLine();
        } while (zm.zooName.isEmpty());

        do {
            System.out.print("Entrez le nombre des cages : ");
            zm.nbrCages = sc.nextInt();
        } while (zm.nbrCages < 0);


        System.out.println(zm.zooName + " comporte " + zm.nbrCages + " cages");*/

        //Prosit 2 + Prosit 3 :
        Animal lion = new Animal("lion","simba",3,true);
        Animal chien = new Animal("chien","freiza",1,true);
        Zoo myzoo = new Zoo("friguia","tunis");
        //System.out.println(myzoo);
        System.out.println(lion);
        System.out.println(chien);
        System.out.println(myzoo.toString());//y5arrej l'adresse donc we have to override it in the needed class and return a message like in zoo class in the cmmnt
        myzoo.displayZoo();

        // Ajouter des animaux
        myzoo.addAnimal(lion);
        myzoo.addAnimal(chien);
        myzoo.addAnimal(new Animal("loup", "jacob", 1, true));
        myzoo.addAnimal(new Animal("giraffe", "moreno", 2, true));

        // Afficher les animaux
        myzoo.showAnimals();

        // Recherche
        Animal loup = new Animal("loup", "jacob", 1, true);
        int position = myzoo.searchAnimal(loup);
        System.out.println("Position du loup: " + position);

        // Suppression
        boolean supprimer = myzoo.removeAnimal(loup);
        System.out.println("Suppression est-elle réussite ? " + supprimer);
        myzoo.showAnimals();

        // Test si zoo plein
        System.out.println("Zoo est-il plein ? " + myzoo.isZooFull());

        // Comparer deux zoos
        Zoo zoo1 = new Zoo("Zoo1", "Sfax");
        zoo1.addAnimal(new Animal("cheval", "simon", 7, true));
        Zoo plusGrandZoo = Zoo.comparerZoo(myzoo, zoo1);
        System.out.println("Le zoo avec le plus d’animaux est: " + plusGrandZoo.name);

    }
}
