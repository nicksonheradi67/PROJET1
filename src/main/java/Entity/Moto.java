package Entity;

import Interface.Moteur;

public class Moto extends VEHICULE implements Moteur {
    private int cylindre;
    private String modele;
    private String couleur;
    private int puissance_moteur;
    private String marque;

    public Moto(int cylindre, String couleur, int puissance_moteur, String marque, String modele){
        this.cylindre=cylindre;
        this.couleur=couleur;
        this.modele = modele;
        this.puissance_moteur = puissance_moteur;
        this.marque=marque;
    }

    public void setCylindre(int cylindre) {
        this.cylindre = cylindre;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public void setPuissance_moteur(int puissance_moteur) {
        this.puissance_moteur = puissance_moteur;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public int getCylindre() {
        return this.cylindre;
    }

    public String getModele() {
        return this.modele;
    }

    public String getCouleur() {
        return this.couleur;
    }

    public int getPuissance_moteur() {
        return this.puissance_moteur;
    }

    public String getMarque() {
        return this.marque;
    }
    public void demarrerMoteur(){
        System.out.println(" la moto"+modele+" demarre son moteur");

    }
    public void arrerMoteur(){
        System.out.println(" la moto"+modele+" coupe son moteur");
    }

    @Override
    public void description() {
        System.out.println("Nombre de cylindres: "+this.cylindre);
        System.out.println("Modele de la moto: "+this.modele);
        System.out.println("Couleur de la moto: "+this.couleur);
        System.out.println("Marque de la moto: "+this.marque);
        System.out.println("Puissance du moteur: "+this.puissance_moteur);
    }
}
