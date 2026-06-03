package ui;

import model.Contrainte;
import model.Signe;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Représente une ligne de contrainte dans l'interface
 */
public class LigneContrainte {
    private JPanel panelLigne;
    private List<JTextField> champsCoeffs;
    private JComboBox<String> comboSigne;
    private JTextField champB;
    private JButton btnSupprimer;
    private Runnable onSupprimer;

    public LigneContrainte(int nbVars, Runnable onSupprimer) {
        this.onSupprimer = onSupprimer;
        this.champsCoeffs = new ArrayList<>();
        construire(nbVars);
    }

    private void construire(int nbVars) {
        panelLigne = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        panelLigne.setOpaque(false);

        // Coefficients
        for (int i = 0; i < nbVars; i++) {
            if (i > 0) panelLigne.add(new JLabel("+"));
            JTextField tf = new JTextField("0", 3);
            tf.setHorizontalAlignment(JTextField.CENTER);
            champsCoeffs.add(tf);
            panelLigne.add(tf);
            JLabel lbl = new JLabel("x" + (i + 1));
            lbl.setFont(new Font("Segoe UI", Font.ITALIC, 12));
            panelLigne.add(lbl);
        }

        // Signe
        comboSigne = new JComboBox<>(new String[]{"≤", "≥", "="});
        comboSigne.setPreferredSize(new Dimension(50, 28));
        panelLigne.add(comboSigne);

        // b
        champB = new JTextField("0", 4);
        champB.setHorizontalAlignment(JTextField.CENTER);
        panelLigne.add(champB);

        // Bouton supprimer
        btnSupprimer = new JButton("✕");
        btnSupprimer.setPreferredSize(new Dimension(30, 28));
        btnSupprimer.addActionListener(e -> {
            if (onSupprimer != null) onSupprimer.run();
        });
        panelLigne.add(btnSupprimer);
    }

    public JPanel getPanel() {
        return panelLigne;
    }

    public void setSupprimerAction(Runnable action) {
        this.onSupprimer = action;
    }

    public void mettreAJourNbVars(int nbVars) {
        int oldSize = champsCoeffs.size();
        if (nbVars == oldSize) return;

        panelLigne.removeAll();

        champsCoeffs.clear();
        for (int i = 0; i < nbVars; i++) {
            if (i > 0) panelLigne.add(new JLabel("+"));
            JTextField tf = new JTextField("0", 3);
            tf.setHorizontalAlignment(JTextField.CENTER);
            champsCoeffs.add(tf);
            panelLigne.add(tf);
            JLabel lbl = new JLabel("x" + (i + 1));
            lbl.setFont(new Font("Segoe UI", Font.ITALIC, 12));
            panelLigne.add(lbl);
        }

        panelLigne.add(comboSigne);
        panelLigne.add(champB);
        panelLigne.add(btnSupprimer);

        panelLigne.revalidate();
        panelLigne.repaint();
    }

    public Contrainte construireContrainte(int nbVars) {
        double[] coefs = new double[nbVars];
        for (int i = 0; i < nbVars; i++) {
            try {
                coefs[i] = Double.parseDouble(champsCoeffs.get(i).getText().trim());
            } catch (NumberFormatException e) {
                coefs[i] = 0;
            }
        }

        String signeStr = (String) comboSigne.getSelectedItem();
        Signe signe = "≤".equals(signeStr) ? Signe.INFERIEUR_OU_EGAL : ("≥".equals(signeStr) ? Signe.SUPERIEUR_OU_EGAL : Signe.EGAL);

        double b;
        try {
            b = Double.parseDouble(champB.getText().trim());
        } catch (NumberFormatException e) {
            b = 0;
        }

        return new Contrainte(coefs, signe, b);
    }

    public void effacer() {
        for (JTextField tf : champsCoeffs) {
            tf.setText("0");
        }
        champB.setText("0");
        comboSigne.setSelectedIndex(0);
    }

    public void remplir(Contrainte c) {
        double[] coefs = c.getCoefficients();
        for (int i = 0; i < coefs.length && i < champsCoeffs.size(); i++) {
            champsCoeffs.get(i).setText(String.valueOf((int) coefs[i]));
        }
        champB.setText(String.valueOf((int) c.getSecondMembre()));

        String signe = c.getSigne() == Signe.INFERIEUR_OU_EGAL ? "≤" : (c.getSigne() == Signe.SUPERIEUR_OU_EGAL ? "≥" : "=");
        comboSigne.setSelectedItem(signe);
    }
}
