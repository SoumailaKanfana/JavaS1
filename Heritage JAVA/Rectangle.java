class Rectangle {
    private double longueur;
    private double largeur;

    public Rectangle() {
        System.out.println("Constructeur par défaut de Rectangle");
    }

    public Rectangle(double longueur, double largeur) {
        this.longueur = longueur;
        this.largeur = largeur;
    }
    public double getLongueur() {
        return this.longueur;
    }
    public double getLargeur(){
        return this.largeur;
    }
    public void setLongueur(double longueur){
        this.longueur=longueur;
    }
        public void setLargeur(double largeur){
        this.largeur=largeur;
    }
    public void CalculerPerimetre(double longeur, double largeur, double p){
        p=(this.longueur+this.largeur)*2;
        System.out.println("Perimetre="+p);
    }
        public void CalculerAire(double longeur, double largeur, double s){
        s=this.longueur*this.largeur;
        System.out.println("Perimetre="+s);
    }
}