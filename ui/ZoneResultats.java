package ui;

import model.ProblemePL;
import simplex.*;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Zone de résultats (droite) : solution, historique, statistiques
 */
public class ZoneResultats {
    // --- Résultats ---
    private JTextArea aireResultat;

    // --- Historique ---
    private DefaultListModel<String> listModelTableaux;
    private JList<String> listeTableaux;
    private JTable tableauSimplexe;
    private DefaultTableModel modelTableau;
    private List<TableauSimplexe> tableauxHist = new ArrayList<>();

    // --- Données globales ---
    private SimplexeSolver.ResolutionComplete derniereResolution;

    /**
     * Construit la zone des résultats
     */
    public JPanel construire() {
        JTabbedPane onglets = new JTabbedPane();
        onglets.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        onglets.addTab("Solution", construireOngletSolution());
        onglets.addTab("Historique des tableaux", construireOngletHistorique());

        JPanel p = new JPanel(new BorderLayout());
        p.add(onglets);
        return p;
    }

    /**
     * Onglet : Solution
     */
    private JPanel construireOngletSolution() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(new EmptyBorder(12, 12, 12, 12));

        aireResultat = new JTextArea();
        aireResultat.setFont(new Font("Consolas", Font.PLAIN, 14));
        aireResultat.setEditable(false);
        aireResultat.setBorder(new EmptyBorder(10, 10, 10, 10));
        aireResultat.setText("Saisir un probleme pour le resoudre");

        p.add(new JScrollPane(aireResultat), BorderLayout.CENTER);
        return p;
    }

    /**
     * Onglet : Historique des tableaux
     */
    private JPanel construireOngletHistorique() {
        JPanel p = new JPanel(new BorderLayout(8, 0));
        p.setBorder(new EmptyBorder(12, 12, 12, 12));

        // Liste de gauche
        listModelTableaux = new DefaultListModel<>();
        listeTableaux = new JList<>(listModelTableaux);
        listeTableaux.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        listeTableaux.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listeTableaux.setFixedCellHeight(28);
        listeTableaux.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) afficherTableau(listeTableaux.getSelectedIndex());
        });

        JScrollPane scrollListe = new JScrollPane(listeTableaux);
        scrollListe.setPreferredSize(new Dimension(160, 0));
        p.add(scrollListe, BorderLayout.WEST);

        // Tableau de droite
        modelTableau = new DefaultTableModel() {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tableauSimplexe = new JTable(modelTableau);
        tableauSimplexe.setFont(new Font("Consolas", Font.PLAIN, 13));
        tableauSimplexe.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tableauSimplexe.setRowHeight(24);

        JScrollPane scrollTable = new JScrollPane(tableauSimplexe);
        p.add(scrollTable, BorderLayout.CENTER);

        return p;
    }



    // ========== Affichage des résultats ==========

    /**
     * Affiche le résultat d'une résolution
     */
    public void afficherResultat(ResultatSimplexe res, ProblemePL probleme) {
        StringBuilder sb = new StringBuilder();
        if (res.isSolutionTrouvee()) {
            sb.append("Solution optimale trouvee\n");
            double[] sol = res.getSolution();
            for (int i = 0; i < sol.length; i++) {
                sb.append(String.format("  x%d = %.6f%n", i + 1, sol[i]));
            }
            sb.append("\n");
            sb.append(String.format("  Valeur optimale (Z) = %.6f%n", res.getValeurOptimale()));
        } else {
            sb.append("Pas de solution\n");
            sb.append("  ").append(res.getMessageErreur()).append("\n");
        }
        aireResultat.setText(sb.toString());
        aireResultat.setCaretPosition(0);
    }

    /**
     * Charge l'historique des tableaux
     */
    public void chargerHistorique(HistoriqueSimplexe hist) {
        tableauxHist.clear();
        listModelTableaux.clear();
        for (int i = 0; i < hist.getNombreTableaux(); i++) {
            TableauSimplexe t = hist.getTableau(i);
            tableauxHist.add(t);
            listModelTableaux.addElement("Tableau " + t.getNumero());
        }
        if (!tableauxHist.isEmpty()) {
            listeTableaux.setSelectedIndex(tableauxHist.size() - 1);
        }
    }

    /**
     * Affiche un tableau spécifique
     */
    private void afficherTableau(int index) {
        if (index < 0 || index >= tableauxHist.size()) return;
        TableauSimplexe tab = tableauxHist.get(index);
        List<String> noms = tab.getNomsColonnes();
        double[][] mat = tab.getMatrice();
        List<String> base = tab.getBase();
        int nbCols = noms.size();

        String[] colonnes = new String[nbCols + 2];
        colonnes[0] = "Base";
        for (int j = 0; j < nbCols; j++) colonnes[j + 1] = noms.get(j);
        colonnes[nbCols + 1] = "b";

        modelTableau.setColumnIdentifiers(colonnes);
        modelTableau.setRowCount(0);

        for (int i = 0; i < mat.length; i++) {
            Object[] row = new Object[nbCols + 2];
            row[0] = (i < base.size()) ? base.get(i) : "Z";
            for (int j = 0; j <= nbCols; j++) {
                row[j + 1] = String.format("%.4f", mat[i][j]);
            }
            modelTableau.addRow(row);
        }
    }



    /**
     * Efface les résultats
     */
    public void effacer() {
        aireResultat.setText("Saisir un probleme pour le resoudre");
        listModelTableaux.clear();
        modelTableau.setRowCount(0);
        modelTableau.setColumnCount(0);
    }

    // ========== Getters ==========

    public SimplexeSolver.ResolutionComplete getDerniereResolution() {
        return derniereResolution;
    }

    public void setDerniereResolution(SimplexeSolver.ResolutionComplete resolution) {
        this.derniereResolution = resolution;
    }
}
