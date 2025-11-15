public class Moto {
    private int cylindre;
    private String type_de_moto;
    private String couleur;
    private String id;
    private String marque;

    public Moto(int cylindre,String couleur,String id,String marque,String type_de_moto){
        this.cylindre=cylindre;
        this.couleur=couleur;
        this.type_de_moto=type_de_moto;
        this.id=id;
        this.marque=marque;
    }

    public void setCylindre(int cylindre) {
        this.cylindre = cylindre;
    }

    public void setType_de_moto(String type_de_moto) {
        this.type_de_moto = type_de_moto;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public int getCylindre() {
        return this.cylindre;
    }

    public String getType_de_moto() {
        return this.type_de_moto;
    }

    public String getCouleur() {
        return this.couleur;
    }

    public String getId() {
        return this.id;
    }

    public String getMarque() {
        return this.marque;
    }
}
