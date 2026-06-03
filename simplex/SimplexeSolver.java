package simplex;

import model.ProblemePL;

import java.util.List;

public class SimplexeSolver {

    /**
     * Résout un problème de programmation linéaire par la méthode des deux phases.
     */
    public static ResultatSimplexe resoudre(ProblemePL probleme) {
        long debut = System.currentTimeMillis();
        HistoriqueSimplexe historique = new HistoriqueSimplexe();

        // Phase 0 : construire le tableau initial
        TableauSimplexe tableau = TableauBuilder.construire(probleme);

        // Phase 1 : trouver une solution réalisable
        boolean realisable = Phase1Solver.resoudre(tableau, historique);
        int nbPhase1 = historique.getNombreTableaux();

        if (!realisable) {
            long fin = System.currentTimeMillis();
            return new ResultatSimplexe(null, 0, historique.getNombreTableaux(),
                    false, "Pas de solution réalisable (W > 0 en fin de Phase 1)",
                    nbPhase1, 0, fin - debut);
        }

        // Phase 2 : optimiser la vraie fonction objectif
        boolean borne = Phase2Solver.resoudre(tableau, probleme, historique);
        int nbPhase2 = historique.getNombreTableaux() - nbPhase1;

        long fin = System.currentTimeMillis();

        if (!borne) {
            return new ResultatSimplexe(null, 0, historique.getNombreTableaux(),
                    false, "Problème non borné",
                    nbPhase1, nbPhase2, fin - debut);
        }

        // Extraire la solution
        int n = probleme.getCoefficientsObjectif().length;
        double[] solution = extraireSolution(tableau, n);
        double valeurOptimale = extraireValeurOptimale(tableau, probleme);

        return new ResultatSimplexe(solution, valeurOptimale, historique.getNombreTableaux(),
                true, null, nbPhase1, nbPhase2, fin - debut);
    }

    /**
     * Résout et retourne aussi l'historique (pour l'UI).
     */
    public static ResolutionComplete resoudreAvecHistorique(ProblemePL probleme) {
        long debut = System.currentTimeMillis();
        HistoriqueSimplexe historique = new HistoriqueSimplexe();

        TableauSimplexe tableau = TableauBuilder.construire(probleme);
        boolean realisable = Phase1Solver.resoudre(tableau, historique);
        int nbPhase1 = historique.getNombreTableaux();

        if (!realisable) {
            long fin = System.currentTimeMillis();
            ResultatSimplexe res = new ResultatSimplexe(null, 0, historique.getNombreTableaux(),
                    false, "Pas de solution réalisable (W > 0 en fin de Phase 1)",
                    nbPhase1, 0, fin - debut);
            return new ResolutionComplete(res, historique);
        }

        boolean borne = Phase2Solver.resoudre(tableau, probleme, historique);
        int nbPhase2 = historique.getNombreTableaux() - nbPhase1;

        long fin = System.currentTimeMillis();

        if (!borne) {
            ResultatSimplexe res = new ResultatSimplexe(null, 0, historique.getNombreTableaux(),
                    false, "Problème non borné", nbPhase1, nbPhase2, fin - debut);
            return new ResolutionComplete(res, historique);
        }

        int n = probleme.getCoefficientsObjectif().length;
        double[] solution = extraireSolution(tableau, n);
        double valeurOptimale = extraireValeurOptimale(tableau, probleme);

        ResultatSimplexe resultat = new ResultatSimplexe(solution, valeurOptimale,
                historique.getNombreTableaux(), true, null, nbPhase1, nbPhase2, fin - debut);
        return new ResolutionComplete(resultat, historique);
    }

    private static double[] extraireSolution(TableauSimplexe tableau, int n) {
        double[] solution = new double[n];
        List<String> noms = tableau.getNomsColonnes();
        List<String> base = tableau.getBase();
        double[][] mat = tableau.getMatrice();
        int nbCols = noms.size();

        for (int i = 0; i < base.size(); i++) {
            String var = base.get(i);
            int idx = noms.indexOf(var);
            if (idx >= 0 && idx < n) {
                solution[idx] = mat[i][nbCols];
            }
        }
        return solution;
    }

    private static double extraireValeurOptimale(TableauSimplexe tableau, ProblemePL probleme) {
    double[][] mat = tableau.getMatrice();
    int ligneZ = mat.length - 1;
    int nbCols = tableau.getNbColonnesVariables();
    
    double val = mat[ligneZ][nbCols];
    // La colonne b de la ligne Z contient directement Z (après élimination de la base)
    // Pour MAX : les coefficients sont -c, donc après pivot la colonne b = Z (positif)
    // Pas besoin de négater — la valeur est déjà correcte
    return val;
    }

    /** Conteneur pour le résultat + historique */
    public static class ResolutionComplete {
        public final ResultatSimplexe resultat;
        public final HistoriqueSimplexe historique;

        public ResolutionComplete(ResultatSimplexe resultat, HistoriqueSimplexe historique) {
            this.resultat = resultat;
            this.historique = historique;
        }
    }
}