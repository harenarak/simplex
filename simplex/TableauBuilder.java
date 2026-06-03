package simplex;

import model.Contrainte;
import model.ProblemePL;
import model.Signe;

import java.util.ArrayList;
import java.util.List;

public class TableauBuilder {

    /**
     * Construit le tableau initial de Phase 1 à partir d'un ProblemePL.
     * Retourne un tableau avec la ligne W (minimisation des artificielles).
     */
    public static TableauSimplexe construire(ProblemePL probleme) {
        List<Contrainte> contraintes = probleme.getContraintes();
        int n = probleme.getCoefficientsObjectif().length; // variables de décision
        int m = contraintes.size();

        // Compter variables d'écart/excès et artificielles
        int nbEcart = 0;
        int nbArtificielle = 0;

        for (Contrainte c : contraintes) {
            if (c.getSigne() == Signe.INFERIEUR_OU_EGAL) {
                nbEcart++;
            } else if (c.getSigne() == Signe.SUPERIEUR_OU_EGAL) {
                nbEcart++;      // variable d'excès
                nbArtificielle++;
            } else { // EGAL
                nbArtificielle++;
            }
        }

        // Générer les noms des colonnes
        List<String> nomsColonnes = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            nomsColonnes.add("x" + (i + 1));
        }

        // Noms des variables d'écart/excès par contrainte
        int[] indexEcartParContrainte = new int[m];
        int[] indexArtParContrainte = new int[m];
        int ecartCount = 1;
        int artCount = 1;

        List<String> nomsEcart = new ArrayList<>();
        List<String> nomsArt = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            Signe s = contraintes.get(i).getSigne();
            if (s == Signe.INFERIEUR_OU_EGAL) {
                indexEcartParContrainte[i] = ecartCount++;
                indexArtParContrainte[i] = -1;
                nomsEcart.add("s" + indexEcartParContrainte[i]);
            } else if (s == Signe.SUPERIEUR_OU_EGAL) {
                indexEcartParContrainte[i] = ecartCount++;
                indexArtParContrainte[i] = artCount++;
                nomsEcart.add("s" + indexEcartParContrainte[i]);
                nomsArt.add("a" + indexArtParContrainte[i]);
            } else {
                indexEcartParContrainte[i] = -1;
                indexArtParContrainte[i] = artCount++;
                nomsArt.add("a" + indexArtParContrainte[i]);
            }
        }

        nomsColonnes.addAll(nomsEcart);
        nomsColonnes.addAll(nomsArt);

        int totalCols = nomsColonnes.size();
        // +1 pour colonne b
        int nbLignes = m + 1; // contraintes + ligne W

        double[][] matrice = new double[nbLignes][totalCols + 1];

        // Remplir les lignes contraintes
        for (int i = 0; i < m; i++) {
            Contrainte c = contraintes.get(i);
            double[] coefs = c.getCoefficients();

            // Variables de décision
            for (int j = 0; j < n; j++) {
                matrice[i][j] = coefs[j];
            }

            Signe s = c.getSigne();
            if (s == Signe.INFERIEUR_OU_EGAL) {
                // +s
                int idxS = n + getEcartLocalIndex(nomsColonnes, n, indexEcartParContrainte[i]);
                matrice[i][idxS] = 1.0;
            } else if (s == Signe.SUPERIEUR_OU_EGAL) {
                // -s + a
                int idxS = n + getEcartLocalIndex(nomsColonnes, n, indexEcartParContrainte[i]);
                matrice[i][idxS] = -1.0;
                int idxA = nomsColonnes.indexOf("a" + indexArtParContrainte[i]);
                matrice[i][idxA] = 1.0;
            } else {
                // +a
                int idxA = nomsColonnes.indexOf("a" + indexArtParContrainte[i]);
                matrice[i][idxA] = 1.0;
            }

            // Second membre
            matrice[i][totalCols] = c.getSecondMembre();
        }

        // Construire la base initiale
        List<String> base = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            Signe s = contraintes.get(i).getSigne();
            if (s == Signe.INFERIEUR_OU_EGAL) {
                base.add("s" + indexEcartParContrainte[i]);
            } else {
                base.add("a" + indexArtParContrainte[i]);
            }
        }

        // Construire ligne W = somme des artificielles (on minimise, donc W = -sum(ai))
        // Ligne W : pour chaque colonne artificielle, coefficient = 1, puis éliminer la base
        int ligneW = m;
        for (String nomArt : nomsArt) {
            int idxA = nomsColonnes.indexOf(nomArt);
            matrice[ligneW][idxA] = 1.0;
        }
        // Éliminer les artificielles de la base de la ligne W
        for (int i = 0; i < m; i++) {
            Signe s = contraintes.get(i).getSigne();
            if (s == Signe.SUPERIEUR_OU_EGAL || s == Signe.EGAL) {
                // Soustraire la ligne i de W
                for (int j = 0; j <= totalCols; j++) {
                    matrice[ligneW][j] -= matrice[i][j];
                }
            }
        }

        return new TableauSimplexe(matrice, nomsColonnes, base, 1);
    }

    private static int getEcartLocalIndex(List<String> nomsColonnes, int n, int numEcart) {
        return nomsColonnes.indexOf("s" + numEcart) - n;
    }
}