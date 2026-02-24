import java.util.*;
class App {
    public static void main(String[] args) {
        Scanner lire = new Scanner(System.in);
        System.out.println("Entrez votre numero de compte");
        int numero=lire.nextInt();
        lire.nextLine();
        System.out.println("Entrez votre nom");
        String nom=lire.nextLine();
        System.out.println("Saisir le solde");
        double solde= lire.nextDouble();
        Compte C1 =new Compte (numero, nom, solde);
        System.out.println(C1.solde);
        lire.close();
    }
}