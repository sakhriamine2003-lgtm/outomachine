import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        class Produit {
            String nom;
            int prix;
            int quantite;

            Produit(String nom, int prix, int quantite) {
                this.nom = nom;
                this.prix = prix;
                this.quantite = quantite;
            }
        }

        Produit[] produits = {
                new Produit("Chocolat", 10, 5),
                new Produit("Chips", 5, 4),
                new Produit("Coca", 8, 18)
        };


        for (int i = 0; i < produits.length; i++) {
            System.out.println(produits[i].nom + " ===> " + produits[i].prix + " MAD");
        }

        int taman = -111111;
        int def;

        System.out.print("Choisissez le nom de produit : ");
        String choix = sc.next();

        for (int i = 0; i < produits.length; i++) {
            if (choix.equalsIgnoreCase(produits[i].nom)) {
                taman = produits[i].prix;
                break;
            }
        }

        if (taman == -111111) {
            System.out.println("Produit non trouvé !");
            return;
        }

        System.out.print("Entrez le montant inséré : ");
        int lePrixEntre = sc.nextInt();

        if (lePrixEntre == taman) {
            System.out.println(" Le prix du produit est correct.");
        } else if (lePrixEntre > taman) {
            def = lePrixEntre - taman;
            System.out.println(" Votre monnaie est : " + def + " MAD. Merci pour votre achat !");
        } else {
            def = taman - lePrixEntre;
            System.out.println(" Montant insuffisant ! Il manque " + def + " MAD.");
        }

        System.out.println("------------Merci à tous---------------- ");

        ArrayList<Integer> khazina = new ArrayList<>();
        int floss = lePrixEntre + (taman - lePrixEntre);
        if (floss >= 0) {
            khazina.add(floss);
            System.out.println("Khazina contient maintenant : " + floss);
        }
        for (int i = 0; i < produits.length; i++) {
            if (floss >= 0 && choix.equals(produits[i].nom)) {
                produits[i].quantite--;
                System.out.println("Le nouveau quantite de " + produits[i].nom + " est : " +  produits[i].quantite);
                break;
            }
        }

    }
}