import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choix;

        CompteBancaire.creerTableau();

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Créer compte");
            System.out.println("2. Rechercher compte");
            System.out.println("3. Dépôt");
            System.out.println("4. Retrait");
            System.out.println("5. Transfert");
            System.out.println("6. Payer facture");
            System.out.println("7. Supprimer compte");
            System.out.println("8. Lister comptes");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    System.out.print("Numéro : ");
                    String num = sc.nextLine();
                    System.out.print("Email : ");
                    String email = sc.nextLine();
                    System.out.print("Nom : ");
                    String nom = sc.nextLine();
                    System.out.print("Prénom : ");
                    String prenom = sc.nextLine();
                    System.out.print("Âge : ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Ville : ");
                    String ville = sc.nextLine();
                    System.out.print("Solde : ");
                    double solde = sc.nextDouble();
                    sc.nextLine();

                    if (CompteBancaire.creerCompte(
                            num, email, nom, prenom, age, ville, solde)) {
                        System.out.println("Compte créé.");
                    } else {
                        System.out.println("Erreur de création.");
                    }
                    break;

                case 2:
                    System.out.print("Numéro : ");
                    num = sc.nextLine();
                    CompteBancaire c = CompteBancaire.rechercherCompte(num);
                    if (c != null) c.afficher();
                    else System.out.println("Introuvable.");
                    break;

                case 3:
                    System.out.print("Numéro : ");
                    num = sc.nextLine();
                    c = CompteBancaire.rechercherCompte(num);
                    if (c != null && c.deposer(sc.nextDouble()))
                        System.out.println("Dépôt effectué.");
                    else
                        System.out.println("Erreur.");
                    sc.nextLine();
                    break;

                case 4:
                    System.out.print("Numéro : ");
                    num = sc.nextLine();
                    c = CompteBancaire.rechercherCompte(num);
                    if (c != null && c.retirer(sc.nextDouble()))
                        System.out.println("Retrait effectué.");
                    else
                        System.out.println("Erreur.");
                    sc.nextLine();
                    break;

                case 5:
                    System.out.print("Source : ");
                    String s = sc.nextLine();
                    System.out.print("Destinataire : ");
                    String d = sc.nextLine();

                    CompteBancaire src = CompteBancaire.rechercherCompte(s);
                    CompteBancaire dest = CompteBancaire.rechercherCompte(d);

                    System.out.print("Montant : ");
                    double m = sc.nextDouble();
                    sc.nextLine();

                    if (src != null && src.transferer(m, dest))
                        System.out.println("Transfert réussi.");
                    else
                        System.out.println("Erreur transfert.");
                    break;

                case 6:
                    System.out.print("Numéro : ");
                    num = sc.nextLine();
                    c = CompteBancaire.rechercherCompte(num);

                    System.out.print("Montant : ");
                    m = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Référence : ");
                    String ref = sc.nextLine();

                    if (c != null && c.payerFacture(m, ref))
                        System.out.println("Facture payée.");
                    else
                        System.out.println("Erreur paiement.");
                    break;

                case 7:
                    System.out.print("Numéro : ");
                    num = sc.nextLine();
                    c = CompteBancaire.rechercherCompte(num);

                    if (c != null && c.supprimerCompte())
                        System.out.println("Compte supprimé.");
                    else
                        System.out.println("Suppression impossible.");
                    break;

                case 8:
                    CompteBancaire.lister();
                    break;
            }

        } while (choix != 0);

        sc.close();
    }
}