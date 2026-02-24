class Livre{
    private int Id;
    private String titre;
    private int nbrDispo;
    static private int Compteur;

    public Livre(){
        System.out.println("Les meilleurs livres sont disponibles ici !");
    }

    public Livre(int Id, String titre, int nbrDispo) {
        this.Id=Id;
        this.titre=titre;
        this.nbrDispo=nbrDispo;
    }
    public int getId(){
        return Id;
    }

    public String getTitre(){
        return titre;
    }

    public int getNbrDispo(){
        return nbrDispo;
    }

    public void setId(int Id){
        this.Id=Id;
    }

     public void setTitre(String titre){
        this.titre=titre;
    }

     public void setNbrDispo(int nbrDispo){
        this.nbrDispo=nbrDispo;
    }

    public void EtreDispo(int Id, String titre){
        if (titre=="Horizon d'Afrique" || titre=="PSG, de l'enfer au paradis" || titre=="Soundjata Keita") {
            System.out.println("Ce livre est bien disponible");
        } else{
            System.out.println("Livre non disponible");
        }
    }    
}