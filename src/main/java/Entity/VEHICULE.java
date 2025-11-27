package Entity;

import Interface.Roulant;
import Interface.Transport;

public class VEHICULE implements Roulant, Transport {
    private String marque;
    private int annee_fabrication;
    private String modele;
    private String id;
    private int vitesse;

    public VEHICULE(String marque,int annee_fabrication,String modele,String id,int vitesse){
        this.marque= marque;
        this.annee_fabrication = annee_fabrication;
        this.modele= modele;
        this.id= id;
        this.vitesse = vitesse;

    }

    public VEHICULE(){}

    public void setMarque(String marque){
        this.marque=marque;
    }
    public void setAnnee_fabrication(int annee_fabrication){
        this.annee_fabrication = annee_fabrication;
    }
    public void setModele(String modele){
        this.modele=modele;
    }
    public void setId(String id){
        this.id= id;
    }
    public void setVitesse(int vitesse){
        this.vitesse = vitesse;
    }

    public String getMarque() {
        return this.marque;
    }

    public int getAnnee_fabrication() {
        return this.annee_fabrication;
    }

    public String getId() {
        return this.id;
    }

    public String getModele() {
        return this.modele;
    }

    public int getVitesse() {
        return this.vitesse;
    }

    public void rouler(){
        System.out.println(" le vehicule"+modele+" demarre son moteur");

    }
    public void freiner(){
        System.out.println(" le vehicule"+modele+" coupe son moteur");
    }

    public int nombre_passager() {
        System.out.println(" le vehicule transporte" + modele + " passagers");
        return nombre_passager();
    }


    public void description(){
        System.out.println("Id du vehicule: "+this.id);
        System.out.println("Marque du vehicule: "+this.marque);
        System.out.println("Modele du vehicule: "+this.modele);
        System.out.println("Numero de plaque: "+this.annee_fabrication);
        System.out.println("Vitesse maximale: "+this.vitesse);


    }


    }
