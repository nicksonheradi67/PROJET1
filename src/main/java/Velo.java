    public class Velo extends VEHICULE {
        private String type_de_velo;
        private int vitesse_max;
        private String couleur;
        private String marque;
        private int taille_cadre;

        public Velo(String type_de_velo,int vitesse_max,String couleur,String marque,int taille_cadre){
            this.type_de_velo=type_de_velo;
            this.vitesse_max=vitesse_max;
            this.couleur=couleur;
            this.marque=marque;
            this.taille_cadre=taille_cadre;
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

        public void setTaille_cadre(int taille_cadre) {
            this.taille_cadre = taille_cadre;
        }

        public int getVitesse_max() {
            return this.vitesse_max;}

        public String getCouleur() {
            return this.couleur;
        }

        public String getMarque() {
            return this.marque;
        }

        public String getType_de_velo() {
            return this.type_de_velo;
        }

        public int getTaille_cadre() {
            return this.taille_cadre;
        }

        @Override
        public void description() {
            System.out.println("Type de vélo: "+this.type_de_velo);
            System.out.println("Vitesse maximale: "+this.vitesse_max);
            System.out.println("Couleur du vélo: "+this.couleur);
            System.out.println("Marque du vélo: "+this.marque);
            System.out.println("taille de cadre: "+this.taille_cadre);
        }
    }


