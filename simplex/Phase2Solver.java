package simplex;

import model.ProblemePL;
import model.TypeOptimisation;

import java.util.ArrayList;
import java.util.List;

public class Phase2Solver {

    private static final double EPSILON = 1e-6;

    /**
     * Prépare et exécute la Phase 2.
     * - Supprime les colonnes artificielles
     * - Reconstruit la vraie ligne Z
     * - Continue le simplexe
     */
    public static boolean resoudre(TableauSimplexe tableau, ProblemePL probleme,
                                    HistoriqueSimplexe historique) {
        supprimerColonnesArtificielles(tableau);
        construireLigneZ(tableau, probleme);
        historique.ajouter(tableau.copier(historique.getNombreTableaux() + 1));

        int maxIter = 200;
        int iter = 0;
        boolean nonBorne = false;

        while (iter < maxIter) {
            int colEntrante = PivotUtils.trouverColonneEntrante(tableau);
            if (colEntrante == -1) {
                break; // Optimal
            }

            int ligneSortante = PivotUtils.trouverLigneSortante(tableau, colEntrante);
            if (ligneSortante == -1) {
                nonBorne = true;
                break;
            }

            PivotUtils.pivoter(tableau, ligneSortante, colEntrante);
            historique.ajouter(tableau.copier(historique.getNombreTableaux() + 1));
            iter++;
        }

        return !nonBorne;
    }

    /**
     * Supprime toutes les colonnes artificielles du tableau.
     */
    private static void supprimerColonnesArtificielles(TableauSimplexe tableau) {
        List<String> noms = tableau.getNomsColonnes();
        double[][] mat = tableau.getMatrice();

        List<Integer> indicesASupprimer = new ArrayList<>();
        for (int j = 0; j < noms.size(); j++) {
            if (noms.get(j).startsWith("a")) {
                indicesASupprimer.add(j);
            }
        }

        if (indicesASupprimer.isEmpty()) return;

        int nbLignes = mat.length;
        int nbColsOld = mat[0].length;
        int nbColsNew = nbColsOld - indicesASupprimer.size();

        double[][] newMat = new double[nbLignes][nbColsNew];
        List<String> newNoms = new ArrayList<>();

        int newJ = 0;
        for (int j = 0; j < nbColsOld - 1; j++) { // -1 pour ignorer colonne b temporairement
            if (!indicesASupprimer.contains(j)) {
                newNoms.add(noms.get(j));
                for (int i = 0; i < nbLignes; i++) {
                    newMat[i][newJ] = mat[i][j];
                }
                newJ++;
            }
        }
        // Copier colonne b
        for (int i = 0; i < nbLignes; i++) {
            newMat[i][newJ] = mat[i][nbColsOld - 1];
        }

        // Mettre à jour la matrice et les noms en place
        noms.clear();
        noms.addAll(newNoms);
        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColsNew; j++) {
                mat[i][j] = newMat[i][j];
            }
        }
        // Mettre les cases restantes à 0 si l'ancienne matrice était plus grande
        // (Java garde les anciennes valeurs — on doit reconstruire la référence)
        // On reconstruit la matrice via réflexion ou on recrée le tableau
        remplacerMatrice(tableau, newMat, newNoms);
    }

    private static void remplacerMatrice(TableauSimplexe tableau, double[][] newMat, List<String> newNoms) {
        double[][] mat = tableau.getMatrice();
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < newMat[0].length; j++) {
                mat[i][j] = newMat[i][j];
            }
            // Mettre à zéro les colonnes en trop
            for (int j = newMat[0].length; j < mat[0].length; j++) {
                mat[i][j] = 0;
            }
        }
        tableau.getNomsColonnes().clear();
        tableau.getNomsColonnes().addAll(newNoms);
    }

    /**
     * Reconstruit la ligne Z à partir des coefficients de la fonction objectif.
     * Z = c1*x1 + c2*x2 + ... → ligne Z : -c1, -c2, ... (pour maximisation)
     * Pour minimisation on laisse +ci.
     */
    private static void construireLigneZ(TableauSimplexe tableau, ProblemePL probleme) {
        double[][] mat = tableau.getMatrice();
        int ligneZ = mat.length - 1;
        int n = probleme.getCoefficientsObjectif().length;
        List<String> noms = tableau.getNomsColonnes();
        int nbCols = noms.size();

        // Réinitialiser la ligne Z
        for (int j = 0; j <= nbCols; j++) {
            mat[ligneZ][j] = 0;
        }

        boolean isMax = probleme.getTypeOptimisation() == TypeOptimisation.MAX;

        for (int i = 0; i < n; i++) {
            double c = probleme.getCoefficientsObjectif()[i];
            // Pour MAX : ligne Z = -c (on cherche coefficients négatifs à entrer)
            // Pour MIN : ligne Z = +c
            mat[ligneZ][i] = isMax ? -c : c;
        }

        // Éliminer les variables de base de la ligne Z
        List<String> base = tableau.getBase();
        for (int i = 0; i < base.size(); i++) {
            String varBase = base.get(i);
            int colBase = noms.indexOf(varBase);
            if (colBase >= 0 && Math.abs(mat[ligneZ][colBase]) > 1e-9) {
                double coeff = mat[ligneZ][colBase];
                for (int j = 0; j <= nbCols; j++) {
                    mat[ligneZ][j] -= coeff * mat[i][j];
                }
            }
        }
    }
}