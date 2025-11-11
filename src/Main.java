public class Main {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();

        // Ajout des employés (mêmes données que Prosit 8)
        Employe e1 = new Employe(1, "Gharbi", "Rachid", "Informatique", 3);
        Employe e2 = new Employe(2, "Behi", "Hazem", "Comptabilité", 2);
        Employe e3 = new Employe(3, "Laarbi", "Ahmed", "Informatique", 1);
        Employe e4 = new Employe(4, "Laarbi", "Fedi", "Ressources Humaines", 4);
        Employe e5 = new Employe(5, "Maamer", "Senda", "Informatique", 2);
        Employe e6 = new Employe(6, "Ben Hmida", "Ahmed", "Marketing", 1);

        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);
        societe.ajouterEmploye(e4);
        societe.ajouterEmploye(e5);
        societe.ajouterEmploye(e6);

        System.out.println("----- Liste initiale des employés -----");
        societe.displayEmploye();

        System.out.println("\nRecherche par nom (Gharbi) : " + societe.rechercherEmploye("Gharbi"));
        System.out.println("Recherche par objet (e1) : " + societe.rechercherEmploye(e1));

        System.out.println("\n----- Tri par ID (Comparable) -----");
        societe.trierEmployeParId();
        societe.displayEmploye();

        System.out.println("\n----- Tri par Département, Grade, Nom (Comparator) -----");
        societe.trierEmployeParNomDépartementEtGrade();
        societe.displayEmploye();

        System.out.println("\nSuppression de l’employé e2 (Behi)");
        societe.supprimerEmploye(e2);
        societe.displayEmploye();

        System.out.println("\nTest d’égalité (equals) entre e1 et un nouvel employé identique :");
        Employe e7 = new Employe(1, "Gharbi", "Rachid", "Informatique", 3);
        System.out.println("e1.equals(e7) ? " + e1.equals(e7));
    }
}
