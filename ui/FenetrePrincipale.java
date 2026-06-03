package ui;

import model.ProblemePL;
import simplex.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Fenêtre principale du solveur Simplexe
 * Orchestre les différentes zones (saisie, résultats)
 */
public class FenetrePrincipale extends JFrame {

    private ZoneSaisie zoneSaisie;
    private ZoneResultats zoneResultats;

    public FenetrePrincipale() {
        super("Solveur Simplexe — Méthode des Deux Phases");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);

        construireInterface();
        configurerEvenements();
    }

    /**
     * Construit l'interface
     */
    private void construireInterface() {
        setLayout(new BorderLayout(0, 0));

        // En-tête
        add(construireEntete(), BorderLayout.NORTH);

        // Zones
        zoneSaisie = new ZoneSaisie();
        zoneResultats = new ZoneResultats();

        // Corps : split gauche/droite
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                zoneSaisie.construire(), zoneResultats.construire());
        split.setDividerLocation(480);
        split.setDividerSize(4);
        split.setBorder(null);
        add(split, BorderLayout.CENTER);
    }

    /**
     * Construit l'en-tête
     */
    private JPanel construireEntete() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(new EmptyBorder(12, 20, 12, 20));

        JLabel titre = new JLabel("Solveur Simplexe  ·  Méthode des Deux Phases");
        titre.setFont(new Font("Segoe UI", Font.BOLD, 18));
        p.add(titre, BorderLayout.WEST);

        return p;
    }

    /**
     * Configure les écouteurs d'événements
     */
    private void configurerEvenements() {
        zoneSaisie.setOnResoudreListener(() -> resoudre());
        zoneSaisie.setOnEffacerListener(() -> effacer());
    }

    /**
     * Lance la résolution
     */
    public void resoudre() {
        try {
            ProblemePL probleme = zoneSaisie.construireProbleme();
            SimplexeSolver.ResolutionComplete resolution = SimplexeSolver.resoudreAvecHistorique(probleme);
            ResultatSimplexe res = resolution.resultat;
            HistoriqueSimplexe hist = resolution.historique;

            zoneResultats.setDerniereResolution(resolution);
            zoneResultats.afficherResultat(res, probleme);
            zoneResultats.chargerHistorique(hist);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Erreur : " + ex.getMessage(), "Erreur de saisie",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Efface tous les champs et résultats
     */
    public void effacer() {
        zoneSaisie.effacer();
        zoneResultats.effacer();
    }

    // ========== Getters ==========

    public ZoneSaisie getZoneSaisie() {
        return zoneSaisie;
    }

    public ZoneResultats getZoneResultats() {
        return zoneResultats;
    }
}