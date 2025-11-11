import java.util.List;

public class Main {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();

        // Ajout d’employés
        societe.ajouterEmploye(new Employe(1, "Gharbi", "Rachid", "Informatique", 3));
        societe.ajouterEmploye(new Employe(2, "Laarbi", "Fedi", "Comptabilité", 2));
        societe.ajouterEmploye(new Employe(3, "Gharbi", "Moemen", "Informatique", 1));
        societe.ajouterEmploye(new Employe(4, "Bellili", "Hamza", "Ressources Humaines", 4));

        System.out.println("----- Liste des employés -----");
        societe.displayEmploye();

        System.out.println("\nRecherche par nom (Gharbi) : " + societe.rechercherEmploye("Gharbi"));

        System.out.println("\n--- Tri naturel (par id) ---");
        societe.trierEmployeParId();
        societe.displayEmploye();

        System.out.println("\n--- Tri par Département, Grade, Nom ---");
        societe.trierEmployeParNomDépartementEtGrade();
        societe.displayEmploye();

        System.out.println("\n--- Recherche avancée : Département Informatique ---");
        List<Employe> informatique = societe.rechercherParDepartement("Informatique");
        for (Employe e : informatique) {
            System.out.println(e);
        }
    }
}
