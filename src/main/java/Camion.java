public class Camion extends VEHICULE {
    private int nombre_porte;
    private String type_carburant;
    private int puissance_moteur;
    private String couleur;
    private String marque;

    public Camion(int nombre_porte,String type_carburant,int puissance_moteur,String couleur,String marque){
        this.nombre_porte=nombre_porte;
        this.type_carburant=type_carburant;
        this.puissance_moteur=puissance_moteur;
        this.couleur=couleur;
        this.marque=marque;

    }

    public Camion(){}

    public void setNombre_porte(int nombre_porte){
        this.nombre_porte=nombre_porte;
    }
    public void setType_carburant(String type_carburant){
        this.type_carburant=type_carburant;
    }
    public void setPuissance_moteur(int puissance_moteur){
        this.puissance_moteur=puissance_moteur;
    }
    public void setCouleur(String couleur){
        this.couleur=couleur;
    }
    public void setMarque(String marque){
        this.marque=marque;
    }

    public int getNombre_porte() {
        return this.nombre_porte;
    }

    public String getType_carburant() {
        return this.type_carburant;
    }

    public int getPuissance_moteur() {
        return this.puissance_moteur;
    }

    public String getCouleur() {
        return this.couleur;
    }

    @Override
    public String getMarque() {
        return this.marque;
    }

    public void description(){
        System.out.println("Nombre de portes: "+this.nombre_porte);
        System.out.println("Puissance du moteur: "+this.puissance_moteur);
        System.out.println("Type carburant: "+this.type_carburant);
        System.out.println("Couleur: "+this.couleur);

}
    }
