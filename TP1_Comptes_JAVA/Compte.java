class Compte {
    public int numero;
    public String nom;
    public double solde;

public Compte() {
    System.out.println("Compte existant!");
}
public Compte(int numero, String nom, double solde) {
    this.numero=numero;
    this.nom=nom;
    this.solde=solde;
}
}