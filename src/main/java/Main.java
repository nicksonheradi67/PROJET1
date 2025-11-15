public class Main {
    public static void main(String[] args){
        VEHICULE V1= new VEHICULE(
                "NISSAN",
                "0001 AB 09",
                "X TRAIL",
                "JN1TANT32A0123456",
                "V6");
        V1.description();
        Camion camion1 =new Camion(4,"essence",75,"vert","toyota");
        camion1.description();
        Voiture juke =new Voiture(4,"essence",80,"rouge","toyota");

        Velo escape3=new Velo("electrique",35,"noir","Giant");




    }
}
