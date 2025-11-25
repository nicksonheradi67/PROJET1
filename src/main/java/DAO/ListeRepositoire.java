package DAO;

import Entity.VEHICULE;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ListeRepositoire <T extends VEHICULE> implements VehiculeRepositoire<T> {
        private final List<T> elements = new ArrayList<>();

         public void ajouter(T element) { elements.add(element); }
         public List<T> lister() { return Collections.unmodifiableList(elements); }

        @Override public Optional<T> trouverParId(String id) {
            return elements.stream().filter(e -> e.getId().equals(id)).findFirst();
        }

        @Override public boolean modifier(String id, T nouveau) {
            Optional<T> existant = trouverParId(id);
            if (existant.isPresent()) {
                elements.remove(existant.get());
                elements.add(nouveau);
                return true;
            }
            return false;
        }

        @Override public boolean supprimer(String id) {
            return elements.removeIf(e -> e.getId().equals(id));
        }
    }

