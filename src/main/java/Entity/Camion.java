package Entity;

import Interface.Moteur;

public class Camion extends VEHICULE implements Moteur {
    private String modele;
    private String type_carburant;
    private String num_plaque;
    private String couleur;
    private String marque;

    public Camion(String modele,String type_carburant,String num_plaque,String couleur,String marque){
        this.modele =modele;
        this.type_carburant=type_carburant;
        this.num_plaque =num_plaque;
        this.couleur=couleur;
        this.marque=marque;

    }

    public Camion(){}

    public void setModele(String modele){
        this.modele = modele;
    }
    public void setType_carburant(String type_carburant){
        this.type_carburant=type_carburant;
    }
    public void setNum_plaque(String num_plaque){
        this.num_plaque = num_plaque;
    }
    public void setCouleur(String couleur){
        this.couleur=couleur;
    }
    public void setMarque(String marque){
        this.marque=marque;
    }

    public String getModele() {
        return this.modele;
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
        System.out.println(" le camion"+modele+" demarre son moteur");

    }
    public void arrerMoteur(){
        System.out.println(" le camion"+modele+" coupe son moteur");
    }

    public void description(){
        System.out.println(" Modele du camion: "+this.modele);
        System.out.println(" Numero plaque: "+this.num_plaque);
        System.out.println(" Type de carburant: "+this.type_carburant);
        System.out.println(" Couleur du camion: "+this.couleur);
        System.out.println(" Marque du camion: "+this.marque);

}
    }
