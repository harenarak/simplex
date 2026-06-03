import ui.FenetrePrincipale;

public class Main {
    public static void main(String[] args) {
     
        javax.swing.SwingUtilities.invokeLater(() -> {
            FenetrePrincipale fenetre = new FenetrePrincipale();
            fenetre.setVisible(true);
        });
    }
}
