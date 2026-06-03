package simplex;

import java.util.List;
import java.util.ArrayList;

public class TableauSimplexe {

    private double[][] matrice;
    private List<String> nomsColonnes;
    private List<String> base;
    private int numero;

    public TableauSimplexe(double[][] matrice, List<String> nomsColonnes, List<String> base, int numero) {
        // Deep copy matrice
        this.matrice = new double[matrice.length][];
        for (int i = 0; i < matrice.length; i++) {
            this.matrice[i] = matrice[i].clone();
        }
        this.nomsColonnes = new ArrayList<>(nomsColonnes);
        this.base = new ArrayList<>(base);
        this.numero = numero;
    }

    public double[][] getMatrice() { return matrice; }
    public List<String> getNomsColonnes() { return nomsColonnes; }
    public List<String> getBase() { return base; }
    public int getNumero() { return numero; }

    /** Nombre de lignes de contraintes (hors ligne objectif) */
    public int getNbLignesContraintes() {
        return matrice.length - 1;
    }

    /** Nombre de colonnes (hors colonne b) */
    public int getNbColonnesVariables() {
        return nomsColonnes.size();
    }

    public void afficherConsole() {
        int nbCols = nomsColonnes.size();
        System.out.println("=== Tableau " + numero + " ===");
        System.out.printf("%-6s", "Base");
        for (String col : nomsColonnes) {
            System.out.printf("%-8s", col);
        }
        System.out.printf("%-8s%n", "b");

        for (int i = 0; i < matrice.length; i++) {
            String label = (i < base.size()) ? base.get(i) : "Z";
            System.out.printf("%-6s", label);
            for (int j = 0; j <= nbCols; j++) {
                System.out.printf("%-8.4f", matrice[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }

    /** Retourne une copie profonde de ce tableau */
    public TableauSimplexe copier(int nouveauNumero) {
        return new TableauSimplexe(matrice, nomsColonnes, base, nouveauNumero);
    }
}