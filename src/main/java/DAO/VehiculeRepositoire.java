package DAO;
import java.util.List;
import java.util.Optional;

public interface VehiculeRepositoire<T> {

        void ajouter(T element);
        List<T> lister();
        Optional<T> trouverParId(String id);
        boolean modifier(String id, T nouveau);
        boolean supprimer(String id);
    }

