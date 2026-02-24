class Adherent {
    private int Id;
    private String nom;
    private String adresse;
    private int num;

    public Adherent(){
        System.out.println("Fait partie des adherents");
    }

    public Adherent(int Id, String nom, String adresse, int num){
        this.Id=Id;
        this.nom=nom;
        this.adresse=adresse;
        this.num=num;
    }

    public int getId(){
        return Id;
    }

    public String getNom(){
        return nom;
    }

    public String getAdresse(){
        return adresse;
    }

    public int getNum(){
        return num;
    }

    public void setId(int Id){
        this.Id=Id;
    }

    public void setNom(String nom){
        this.nom=nom;
    }

    public void setAdresse(String adresse){
        this.adresse=adresse;
    }

    public String toString(){
        return "Identifiant="
    }

    public void EtreEligible(int Id){
        if (Id<4 && Id>0){
            System.out.println("Eligible!");
        } else{
            System.out.println("Non eligible.");
        }
    }    
}
