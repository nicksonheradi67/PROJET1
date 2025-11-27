package Entity;

import Interface.Moteur;

public class Voiture extends VEHICULE implements Moteur {
    private int nombre_porte;
    private String type_carburant;
    private String num_plaque;
    private String couleur;
    private String marque;

    public Voiture(int nombre_porte, String type_carburant, String num_plaque, String couleur, String marque){
        this.nombre_porte=nombre_porte;
        this.type_carburant=type_carburant;
        this.num_plaque = num_plaque;
        this.couleur=couleur;
        this.marque=marque;
    }

    public void setNombre_porte(int nombre_porte) {
        this.nombre_porte = nombre_porte;
    }

    public void setType_carburant(String type_carburant) {
        this.type_carburant = type_carburant;
    }

    public void setNum_plaque(String num_plaque) {
        this.num_plaque = num_plaque;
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

    public String getNum_plaque() {
        return this.num_plaque;
    }

    public String getCouleur() {
        return this.couleur;
    }

    public String getMarque() {
        return this.marque;
    }
    public void demarrerMoteur(){
        System.out.println(" le vehicule"+marque+" demarre son moteur");

    }
    public void arrerMoteur(){
        System.out.println(" le vehicule"+marque+" coupe son moteur");
    }

    @Override
    public void description() {
        System.out.println("Nombre des portes: "+this.nombre_porte);
        System.out.println("Type de carburant: "+this.type_carburant);
        System.out.println("Numéro de plaque: "+this.num_plaque);
        System.out.println("Couleur de la voiture: "+this.couleur);
        System.out.println("Marque de la voiture: "+this.marque);
    }
}
