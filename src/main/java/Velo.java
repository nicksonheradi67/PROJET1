public class Velo {
    private String type_de_velo;
    private int vitesse_max;
    private String couleur;
    private String marque;

    public Velo(String type_de_velo,int vitesse_max,String couleur,String marque){
        this.type_de_velo=type_de_velo;
        this.vitesse_max=vitesse_max;
        this.couleur=couleur;
        this.marque=marque;
    }
    public Velo(){}

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public void setType_de_velo(String type_de_velo) {
        this.type_de_velo = type_de_velo;
    }

    public void setVitesse_max(int vitesse_max) {
        this.vitesse_max = vitesse_max;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public int getVitesse_max() {
        return this.vitesse_max;

    }

    public String getCouleur() {
        return this.couleur;
    }

    public String getMarque() {
        return this.marque;
    }

    public String getType_de_velo() {
        return this.type_de_velo;
    }
}
