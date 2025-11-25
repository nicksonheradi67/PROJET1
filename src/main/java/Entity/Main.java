package Entity;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<VEHICULE> parc = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        boolean continuer = true;
                while (continuer) {
                    System.out.println("\n1. Ajouter un véhicule");
                    System.out.println("2. Afficher véhicules");
                    System.out.println("3. Modifier un véhicule");
                    System.out.println("4. Supprimer un véhicule");
                    System.out.println("5. Quitter");
                    int choix = sc.nextInt();
                    sc.nextLine(); // vider le buffer
                    switch (choix) {
                        case 1 -> ajouterVehicule();
                        case 2 -> afficherVehicules();
                        case 3 -> modifierVehicule();
                        case 4 -> supprimerVehicule();
                        case 5 -> continuer = false;
                        default -> System.out.println("Choix invalide !");
                    }
                }
            }

            private static void ajouterVehicule() {
                System.out.println("Type de véhicule (Voiture, Moto, Camion, Velo) :");
                String type = sc.nextLine();
                System.out.println("Nom du véhicule :");
                String nom = sc.nextLine();
                System.out.println("Taille :");
                double taille = sc.nextDouble();
                sc.nextLine();

                VEHICULE v;
                switch (type.toLowerCase()) {
                    case "voiture" -> v = new Voiture(4,"essence","4321AS44","jaune","nissan");
                    case "moto" -> v = new Moto(3,"noir",120,"boxer","R1250");
                    case "camion" -> v = new Camion("toyota","mazout","0987AB23","blanc","canter");
                    case "velo" -> v = new Velo("course",80,"noir","4X4",20);
                    default -> {
                        System.out.println("Type inconnu !");
                        return;
                    }
                }
                parc.add(v);
                System.out.println("Véhicule ajouté !");
            }

            private static void afficherVehicules() {
                if (parc.isEmpty()) {
                    System.out.println("Aucun véhicule dans le parc.");
                } else {
                    for (int i = 0; i < parc.size(); i++) {
                        System.out.println((i + 1));
                        parc.get(i).description();
                    }
                }
            }

            private static void modifierVehicule() {
                afficherVehicules();
                System.out.println("Numéro du véhicule à modifier :");
                int num = sc.nextInt() - 1;
                sc.nextLine();
                if (num >= 0 && num < parc.size()) {
                    System.out.println("Nouveau nom :");
                    String nom = sc.nextLine();
                    parc.get(num).setMarque("nissan");
                    System.out.println("Véhicule modifié !");
                } else {
                    System.out.println("Numéro invalide !");
                }
            }

            private static void supprimerVehicule() {
                afficherVehicules();
                System.out.println("Numéro du véhicule à supprimer :");
                int num = sc.nextInt() - 1;
                sc.nextLine();
                if (num >= 0 && num < parc.size()) {
                    parc.remove(num);
                    System.out.println("Véhicule supprimé !");
                } else {
                    System.out.println("Numéro invalide !");
                }     }
    }








