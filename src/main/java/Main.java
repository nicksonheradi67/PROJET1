public class Main {
    public static void main(String[] args) {


        Camion camion1 =new Camion(
                "canter",
                "essence",
                "4545AB09",
                "vert",
                "toyota");
        camion1.setType_carburant("mazout");

        Voiture juke =new Voiture(
                4,
                "essence",
                "1234AB77",
                "rouge",
                "toyota");
        juke.setCouleur("noir");

        Velo escape3=new Velo(
                "electrique",
                35,
                "noir",
                "Giant",
                22);
        escape3.setTaille_cadre(10);
        escape3.setCouleur("rouge");
        Moto boxer=new Moto(
                2,
                "rouge",
                136,
                "BMW",
                "R 1250 GS");

        boxer.setCouleur("noir");



        System.out.println("\n  INFORMATION DU CAMION1    \n");
        camion1.description();
        System.out.println("\n    INFORMATION DE LA VOITURE JUKE    \n");
        juke.description();
        System.out.println(" \n   INFORMATION DU VELO3    \n");
        escape3.description();
        System.out.println("\n    INFORMATION DE LA MOTO BOXER    \n");
        boxer.description();






    }
}

