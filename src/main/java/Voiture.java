public class Voiture {
    private int nombre_porte;
    private String type_carburant;
    private int puisance_moteur;
    private String couleur;
    private String marque;

    public Voiture(int nombre_porte,String type_carburant,int puisance_moteur,String couleur,String marque){
        this.nombre_porte=nombre_porte;
        this.type_carburant=type_carburant;
        this.puisance_moteur=puisance_moteur;
        this.couleur=couleur;
        this.marque=marque;
    }

    public void setNombre_porte(int nombre_porte) {
        this.nombre_porte = nombre_porte;
    }

    public void setType_carburant(String type_carburant) {
        this.type_carburant = type_carburant;
    }

    public void setPuisance_moteur(int puisance_moteur) {
        this.puisance_moteur = puisance_moteur;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public int getNombre_porte() {
        return this.nombre_porte;
    }

    public String getType_carburant() {
        return this.type_carburant;
    }

    public int getPuisance_moteur() {
        return this.puisance_moteur;
    }

    public String getCouleur() {
        return this.couleur;
    }

    public String getMarque() {
        return this.marque;
    }
}
