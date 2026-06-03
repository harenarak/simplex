package ui;

import model.ProblemePL;
import model.TypeOptimisation;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Zone de saisie (gauche) : variables, objectif, contraintes
 */
public class ZoneSaisie {
    private JComboBox<String> comboType;
    private JPanel panelCoeffsObj;
    private List<JTextField> champsCoeffsObj = new ArrayList<>();
    private JSpinner spinnerNbVars;
    private JPanel panelContraintes;
    private List<LigneContrainte> lignesContraintes = new ArrayList<>();
    
    // Écouteurs
    private Runnable onResoudre;
    private Runnable onEffacer;

    /**
     * Construit le panneau de saisie
     */
    public JPanel construire() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(new EmptyBorder(16, 16, 16, 8));

        p.add(creerSectionNbVars());
        p.add(Box.createVerticalStrut(12));
        p.add(creerSectionObjectif());
        p.add(Box.createVerticalStrut(12));
        p.add(creerSectionContraintes());
        p.add(Box.createVerticalStrut(12));
        p.add(creerBoutons());

        JScrollPane scroll = new JScrollPane(p);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(12);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(scroll);
        return wrapper;
    }

    /**
     * Section : nombre de variables
     */
    private JPanel creerSectionNbVars() {
        JPanel p = creerCartePanel("Nombre de variables");
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        row.setOpaque(false);

        spinnerNbVars = new JSpinner(new SpinnerNumberModel(2, 1, 10, 1));
        spinnerNbVars.setPreferredSize(new Dimension(70, 30));
        spinnerNbVars.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JButton btnAppliquer = creerBoutonSecondaire("Appliquer");
        btnAppliquer.addActionListener(e -> mettreAJourNbVars());

        row.add(new JLabel("Variables de décision :"));
        row.add(spinnerNbVars);
        row.add(btnAppliquer);
        p.add(row);
        return p;
    }

    /**
     * Section : fonction objectif
     */
    private JPanel creerSectionObjectif() {
        JPanel p = creerCartePanel("Fonction Objectif");

        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        row1.setOpaque(false);

        comboType = new JComboBox<>(new String[]{"MAX", "MIN"});
        comboType.setFont(new Font("Segoe UI", Font.BOLD, 13));
        comboType.setPreferredSize(new Dimension(80, 30));
        row1.add(comboType);

        panelCoeffsObj = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        panelCoeffsObj.setOpaque(false);
        p.add(row1);
        p.add(panelCoeffsObj);

        mettreAJourNbVars();
        return p;
    }

    /**
     * Section : contraintes
     */
    private JPanel creerSectionContraintes() {
        JPanel p = creerCartePanel("Contraintes");

        panelContraintes = new JPanel();
        panelContraintes.setLayout(new BoxLayout(panelContraintes, BoxLayout.Y_AXIS));
        panelContraintes.setOpaque(false);
        p.add(panelContraintes);

        JButton btnAjouter = creerBoutonSecondaire("+ Ajouter une contrainte");
        btnAjouter.addActionListener(e -> ajouterLigneContrainte());
        p.add(Box.createVerticalStrut(8));
        p.add(btnAjouter);

        // Ajouter 2 contraintes par défaut
        ajouterLigneContrainte();
        ajouterLigneContrainte();

        return p;
    }

    /**
     * Boutons d'action
     */
    private JPanel creerBoutons() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        p.setOpaque(false);

        JButton btnResoudre = creerBoutonPrimaire("▶  Résoudre");
        JButton btnEffacer = creerBoutonSecondaire("✕  Effacer");

        btnResoudre.addActionListener(e -> {
            if (onResoudre != null) onResoudre.run();
        });
        btnEffacer.addActionListener(e -> {
            if (onEffacer != null) onEffacer.run();
            else effacer();
        });

        p.add(btnResoudre);
        p.add(btnEffacer);
        return p;
    }

    // ========== Helpers UI ==========

    private JPanel creerCartePanel(String titre) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(new EmptyBorder(10, 14, 10, 14));
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lbl = new JLabel(titre);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setBorder(new EmptyBorder(0, 0, 6, 0));
        p.add(lbl);
        return p;
    }

    private JButton creerBoutonPrimaire(String texte) {
        JButton b = new JButton(texte);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setPreferredSize(new Dimension(140, 36));
        return b;
    }

    private JButton creerBoutonSecondaire(String texte) {
        JButton b = new JButton(texte);
        b.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        return b;
    }

    private JTextField creerChampTexte(String valeur, int cols) {
        JTextField tf = new JTextField(valeur, cols);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setHorizontalAlignment(JTextField.CENTER);

        return tf;
    }

    // ========== Getters et setters ==========

    public int getNbVariables() {
        return (int) spinnerNbVars.getValue();
    }

    public List<JTextField> getChampsCoeffsObj() {
        return champsCoeffsObj;
    }

    public TypeOptimisation getTypeOptimisation() {
        return comboType.getSelectedIndex() == 0
                ? TypeOptimisation.MAX : TypeOptimisation.MIN;
    }

    public List<LigneContrainte> getLignesContraintes() {
        return lignesContraintes;
    }

    public void setOnResoudreListener(Runnable action) {
        this.onResoudre = action;
    }

    public void setOnEffacerListener(Runnable action) {
        this.onEffacer = action;
    }

    private void mettreAJourNbVars() {
        int n = (int) spinnerNbVars.getValue();

        champsCoeffsObj.clear();
        panelCoeffsObj.removeAll();
        for (int i = 0; i < n; i++) {
            if (i > 0) panelCoeffsObj.add(new JLabel("+"));
            JTextField tf = creerChampTexte("0", 4);
            champsCoeffsObj.add(tf);
            panelCoeffsObj.add(tf);
            JLabel lbl = new JLabel("x" + (i + 1));
            lbl.setFont(new Font("Segoe UI", Font.ITALIC, 13));
            panelCoeffsObj.add(lbl);
        }
        panelCoeffsObj.revalidate();
        panelCoeffsObj.repaint();

        for (LigneContrainte lc : lignesContraintes) {
            lc.mettreAJourNbVars(n);
        }
        if (panelContraintes != null) {
            panelContraintes.revalidate();
            panelContraintes.repaint();
        }
    }

    private void ajouterLigneContrainte() {
        int n = (int) spinnerNbVars.getValue();
        LigneContrainte lc = new LigneContrainte(n, null);
        lc.setSupprimerAction(() -> {
            lignesContraintes.remove(lc);
            panelContraintes.remove(lc.getPanel());
            panelContraintes.revalidate();
            panelContraintes.repaint();
        });
        lignesContraintes.add(lc);
        panelContraintes.add(lc.getPanel());
        panelContraintes.revalidate();
        panelContraintes.repaint();
    }

    /**
     * Construit un ProblemePL à partir de la saisie
     */
    public ProblemePL construireProbleme() {
        int n = getNbVariables();
        double[] coefs = new double[n];
        for (int i = 0; i < n; i++) {
            coefs[i] = parseDouble(champsCoeffsObj.get(i).getText(), 
                    "Coefficient objectif x" + (i + 1));
        }

        ProblemePL p = new ProblemePL(coefs, getTypeOptimisation());

        for (LigneContrainte lc : lignesContraintes) {
            p.ajouterContrainte(lc.construireContrainte(n));
        }
        return p;
    }

    /**
     * Efface les champs
     */
    public void effacer() {
        for (LigneContrainte lc : lignesContraintes) {
            lc.effacer();
        }
        for (JTextField tf : champsCoeffsObj) {
            tf.setText("0");
        }
    }

    private double parseDouble(String s, String champ) {
        try {
            return Double.parseDouble(s.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Valeur invalide pour " + champ + " : \"" + s + "\"");
        }
    }
}
