package simplex;

public class Phase1Solver {

    private static final double EPSILON = 1e-6;

    /**
     * Exécute la Phase 1 du simplexe à deux phases.
     * Retourne true si une solution réalisable est trouvée (W ≈ 0).
     */
    public static boolean resoudre(TableauSimplexe tableau, HistoriqueSimplexe historique) {
        historique.ajouter(tableau.copier(historique.getNombreTableaux() + 1));

        int maxIter = 200;
        int iter = 0;

        while (iter < maxIter) {
            int colEntrante = PivotUtils.trouverColonneEntrante(tableau);
            if (colEntrante == -1) {
                // Optimal pour W
                break;
            }

            int ligneSortante = PivotUtils.trouverLigneSortante(tableau, colEntrante);
            if (ligneSortante == -1) {
                // Non borné (ne devrait pas arriver en phase 1)
                break;
            }

            PivotUtils.pivoter(tableau, ligneSortante, colEntrante);
            historique.ajouter(tableau.copier(historique.getNombreTableaux() + 1));
            iter++;
        }

        // Vérifier W ≈ 0
        double[][] mat = tableau.getMatrice();
        int ligneW = mat.length - 1;
        int nbCols = tableau.getNbColonnesVariables();
        double valeurW = mat[ligneW][nbCols];

        return Math.abs(valeurW) < EPSILON;
    }
}