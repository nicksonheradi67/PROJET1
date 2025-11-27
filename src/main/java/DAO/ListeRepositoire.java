package DAO;

import Entity.VEHICULE;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ListeRepositoire<T extends VEHICULE> implements VehiculeRepositoire<T> {

    private final List<T> elements = new ArrayList<>();



    public void ajouter(T element) {
        elements.add(element);
    }

    public List<T> lister() {
        return Collections.unmodifiableList(elements);
    }

    @Override
    public Optional<T> trouverParId(String id) {
        return elements.stream().filter(e -> e.getId().equals(id)).findFirst();
    }

    @Override
    public boolean modifier(String id, T nouveau) {
        Optional<T> existant = trouverParId(id);
        if (existant.isPresent()) {
            elements.remove(existant.get());
            elements.add(nouveau);
            return true;
        }
        return false;
    }

    @Override
    public boolean supprimer(String id) {
        return elements.removeIf(e -> e.getId().equals(id));
    }

    // ---------------- Gestion fichier TXT ----------------

    public void sauvegarderDansFichier(String nomFichier) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nomFichier))) {
            for (T v : elements) {
                bw.write(v.getId() + ";" + v.getMarque() + ";" + v.getModele() + ";" + v.getAnnee_fabrication());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void chargerDepuisFichier(String nomFichier, Class<T> clazz) {
        elements.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(nomFichier))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                String[] champs = ligne.split(";");
                String id = champs[0];
                String marque = champs[1];
                String modele = champs[2];
                double prix = Double.parseDouble(champs[3]);

                T vehicule = clazz.getDeclaredConstructor(String.class, String.class, String.class, double.class)
                        .newInstance(id, marque, modele, prix);

                elements.add(vehicule);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fichier non trouvé : " + nomFichier);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}