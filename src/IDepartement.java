public interface IDepartement<T> {
    void ajouterDepartement(T d);
    boolean rechercherDepartement(String nomDepartement);
    boolean rechercherDepartement(T d);
    void supprimerDepartement(T d);
    void afficherDepartements();
    void trierDepartementsParId();
    void trierDepartementsParNomEtNombreEmployes();
}
