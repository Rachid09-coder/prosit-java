import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class AffectationHashMap {

    private HashMap<Employe, Departement> affectations = new HashMap<>();

    // 2. Ajouter une affectation
    public void ajouterEmployeDepartement(Employe e, Departement d) {
        if (!affectations.containsKey(e)) {
            affectations.put(e, d);
            System.out.println("Affectation ajoutée : " + e + " → " + d);
        } else {
            System.out.println("ERREUR : employé déjà affecté !");
        }
    }

    // 3a. Affichage
    public void afficherEmployesEtDepartements() {
        System.out.println("Liste des affectations :");
        for (Map.Entry<Employe, Departement> entry : affectations.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }

    // 4. Suppression d'un employé
    public void supprimerEmploye(Employe e) {
        if (affectations.remove(e) != null)
            System.out.println("Employé supprimé !");
        else
            System.out.println("Employé non trouvé !");
    }

    // 5. Suppression exacte d'une affectation
    public void supprimerEmployeEtDepartement(Employe e, Departement d) {
        if (affectations.containsKey(e) && affectations.get(e).equals(d)) {
            affectations.remove(e);
            System.out.println("Affectation supprimée !");
        } else {
            System.out.println("Affectation inexistante !");
        }
    }

    // 6. Afficher tous les employés
    public void afficherEmployes() {
        affectations.keySet().forEach(System.out::println);
    }

    // 7. Afficher tous les départements
    public void afficherDepartements() {
        affectations.values().forEach(System.out::println);
    }

    // 8. Rechercher employé
    public boolean rechercherEmploye(Employe e) {
        return affectations.containsKey(e);
    }

    // 9. Rechercher département
    public boolean rechercherDepartement(Departement d) {
        return affectations.containsValue(d);
    }

    // 10. Tri des employés
    public TreeMap<Employe, Departement> trierMap() {
        return new TreeMap<>(affectations);
    }
}
