package simplex;

public class PivotUtils {

    private static final double EPSILON = 1e-9;

    /**
     * Trouve la colonne entrante (coefficient le plus négatif sur la ligne Z).
     * Retourne -1 si optimal.
     */
    public static int trouverColonneEntrante(TableauSimplexe tableau) {
        double[][] mat = tableau.getMatrice();
        int ligneZ = mat.length - 1;
        int nbCols = tableau.getNbColonnesVariables();

        int colonne = -1;
        double minVal = -EPSILON;

        for (int j = 0; j < nbCols; j++) {
            if (mat[ligneZ][j] < minVal) {
                minVal = mat[ligneZ][j];
                colonne = j;
            }
        }
        return colonne;
    }

    /**
     * Trouve la ligne sortante par le test du ratio minimum.
     * Retourne -1 si problème non borné.
     */
    public static int trouverLigneSortante(TableauSimplexe tableau, int colonne) {
        double[][] mat = tableau.getMatrice();
        int nbLignes = tableau.getNbLignesContraintes();
        int nbCols = tableau.getNbColonnesVariables();

        int ligne = -1;
        double minRatio = Double.MAX_VALUE;

        for (int i = 0; i < nbLignes; i++) {
            if (mat[i][colonne] > EPSILON) {
                double ratio = mat[i][nbCols] / mat[i][colonne];
                if (ratio < minRatio - EPSILON) {
                    minRatio = ratio;
                    ligne = i;
                }
            }
        }
        return ligne;
    }

    /**
     * Effectue l'opération de pivot sur le tableau.
     */
    public static void pivoter(TableauSimplexe tableau, int lignePivot, int colonnePivot) {
        double[][] mat = tableau.getMatrice();
        int nbLignes = mat.length;
        int nbCols = mat[0].length;

        double pivot = mat[lignePivot][colonnePivot];

        // Lp' = Lp / pivot
        for (int j = 0; j < nbCols; j++) {
            mat[lignePivot][j] /= pivot;
        }

        // Li' = Li - coeff * Lp'
        for (int i = 0; i < nbLignes; i++) {
            if (i != lignePivot) {
                double coeff = mat[i][colonnePivot];
                for (int j = 0; j < nbCols; j++) {
                    mat[i][j] -= coeff * mat[lignePivot][j];
                }
            }
        }

        // Mettre à jour la base
        tableau.getBase().set(lignePivot, tableau.getNomsColonnes().get(colonnePivot));
    }

    public static int trouverColonneEntrantePhase1(TableauSimplexe tableau) {
    double[][] mat = tableau.getMatrice();
    int ligneW = mat.length - 1;
    int nbCols = tableau.getNbColonnesVariables();

    int colonne = -1;
    double minVal = -EPSILON;

    System.out.print("Ligne W (Phase 1) : ");
    for (int j = 0; j < nbCols; j++) {
        System.out.printf("%.2f ", mat[ligneW][j]);
        if (mat[ligneW][j] < minVal) {
            minVal = mat[ligneW][j];
            colonne = j;
        }
    }
    System.out.println(" -> Min = " + minVal + ", colonne = " + colonne);
    
    return colonne;
    }
}