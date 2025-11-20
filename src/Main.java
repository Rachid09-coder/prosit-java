public class Main {
    public static void main(String[] args) {

        // Prosit 9 ---------------------------------
        DepartementHashSet dhs = new DepartementHashSet();

        Departement d1 = new Departement(1, "Informatique", 20);
        Departement d2 = new Departement(2, "RH", 10);
        Departement d3 = new Departement(3, "Finance", 15);

        dhs.ajouterDepartement(d1);
        dhs.ajouterDepartement(d2);
        dhs.ajouterDepartement(d3);

        dhs.afficherDepartements();
        dhs.trierDepartementsParId();
        dhs.trierDepartementsParNomEtNombreEmployes();

        // Prosit 10 --------------------------------
        System.out.println("\n=== AFFECTATIONS ===");

        AffectationHashMap ahm = new AffectationHashMap();

        Employe e1 = new Employe(1, "Rachid");
        Employe e2 = new Employe(2, "Fedi");
        Employe e3 = new Employe(3, "Hamza");

        ahm.ajouterEmployeDepartement(e1, d1);
        ahm.ajouterEmployeDepartement(e2, d2);
        ahm.ajouterEmployeDepartement(e3, d1);

        ahm.afficherEmployesEtDepartements();

        ahm.ajouterEmployeDepartement(e1, d3); // Test double affectation

        ahm.supprimerEmploye(e2);
        ahm.afficherEmployes();

        System.out.println("\nTrié :");
        var mapTrie = ahm.trierMap();
        mapTrie.forEach((emp, dep) -> System.out.println(emp + " → " + dep));
    }
}
