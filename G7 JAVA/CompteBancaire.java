public class CompteBancaire {

    /* ================= ATTRIBUTS ================= */
    private String numero;
    private String email;
    private String nom;
    private String prenom;
    private int age;
    private String ville;
    private double solde;

    /* ================= TABLEAU ================= */
    private static CompteBancaire[] tableau;
    private static int taille;

    /* ================= CONSTRUCTEUR ================= */
    public CompteBancaire(String numero, String email, String nom,
                          String prenom, int age, String ville, double solde) {
        this.numero = numero;
        this.email = email;
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.ville = ville;
        this.solde = solde;
    }

    /* ================= INITIALISATION ================= */
    public static void creerTableau() {
        tableau = new CompteBancaire[50];
        taille = 0;
    }

    /* ================= CREATION COMPTE ================= */
    public static boolean creerCompte(String numero, String email, String nom,
                                      String prenom, int age, String ville, double solde) {

        if (age < 18) return false;
        if (!email.contains("@")) return false;
        if (nom.length() < 2 || prenom.length() < 2) return false;
        if (!numero.matches("\\+223[7689][0-9]{7}")) return false;
        if (rechercherCompte(numero) != null) return false;

        tableau[taille] = new CompteBancaire(
                numero, email, nom, prenom, age, ville, solde
        );
        taille++;
        return true;
    }

    /* ================= RECHERCHE ================= */
    public static CompteBancaire rechercherCompte(String numero) {
        for (int i = 0; i < taille; i++) {
            if (tableau[i].numero.equals(numero)) {
                return tableau[i];
            }
        }
        return null;
    }

    /* ================= OPERATIONS ================= */
    public boolean deposer(double montant) {
        if (montant <= 0) return false;
        solde += montant;
        return true;
    }

    public boolean retirer(double montant) {
        if (montant <= 0 || montant > solde) return false;
        solde -= montant;
        return true;
    }

    public boolean transferer(double montant, CompteBancaire dest) {
        if (dest == null) return false;
        if (montant <= 0 || montant > solde) return false;

        solde -= montant;
        dest.solde += montant;
        return true;
    }

    public boolean payerFacture(double montant, String ref) {
        if (montant <= 0 || montant > solde) return false;
        solde -= montant;
        return true;
    }

    /* ================= SUPPRESSION ================= */
    public boolean supprimerCompte() {
        if (solde != 0) return false;

        for (int i = 0; i < taille; i++) {
            if (tableau[i] == this) {
                tableau[i] = tableau[taille - 1];
                tableau[taille - 1] = null;
                taille--;
                return true;
            }
        }
        return false;
    }

    /* ================= AFFICHAGE ================= */
    public void afficher() {
        System.out.println("Numéro : " + numero);
        System.out.println("Nom : " + nom + " " + prenom);
        System.out.println("Email : " + email);
        System.out.println("Ville : " + ville);
        System.out.println("Solde : " + solde + " F");
    }

    public static void lister() {
        if (taille == 0) {
            System.out.println("Aucun compte.");
            return;
        }

        for (int i = 0; i < taille; i++) {
            tableau[i].afficher();
            System.out.println("--------------------");
        }
    }
}