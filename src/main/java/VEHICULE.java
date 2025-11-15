public class VEHICULE {
    private String marque;
    private String num_plaque;
    private String modele;
    private String id;
    private String moteur;

    public VEHICULE(String marque,String num_plaque,String modele,String id,String moteur){
        this.marque= marque;
        this.num_plaque= num_plaque;
        this.modele= modele;
        this.id= id;
        this.moteur= moteur;

    }

    public VEHICULE(){}

    public void setMarque(String marque){
        this.marque=marque;
    }
    public void setNum_plaque(String num_plaque){
        this.num_plaque=num_plaque;
    }
    public void setModele(String modele){
        this.modele=modele;
    }
    public void setId(String id){
        this.id=id;
    }
    public void setMoteur(String moteur){
        this.moteur=moteur;
    }

    public String getMarque() {
        return this.marque;
    }

    public String getId() {
        return this.id;
    }

    public String getModele() {
        return this.modele;
    }

    public String getNum_plaque() {
        return this.num_plaque;
    }

    public String getMoteur() {
        return this.moteur;
    }

    public void description(){
        System.out.println("Id: "+this.id);
        System.out.println("Marque: "+this.marque);
        System.out.println("Modele: "+this.modele);
        System.out.println("Numero de plaque: "+this.num_plaque);
        System.out.println("Moteur: "+this.moteur);


    }

}