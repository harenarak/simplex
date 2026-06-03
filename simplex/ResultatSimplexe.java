package simplex;

public class ResultatSimplexe {

    private double[] solution;
    private double valeurOptimale;
    private int nombreTableaux;
    private boolean solutionTrouvee;
    private String messageErreur;
    private int nbTableauxPhase1;
    private int nbTableauxPhase2;
    private long tempsMs;

    public ResultatSimplexe(double[] solution, double valeurOptimale,
                             int nombreTableaux, boolean solutionTrouvee,
                             String messageErreur, int nbTableauxPhase1,
                             int nbTableauxPhase2, long tempsMs) {
        this.solution = solution;
        this.valeurOptimale = valeurOptimale;
        this.nombreTableaux = nombreTableaux;
        this.solutionTrouvee = solutionTrouvee;
        this.messageErreur = messageErreur;
        this.nbTableauxPhase1 = nbTableauxPhase1;
        this.nbTableauxPhase2 = nbTableauxPhase2;
        this.tempsMs = tempsMs;
    }

    public double[] getSolution() { return solution; }
    public double getValeurOptimale() { return valeurOptimale; }
    public int getNombreTableaux() { return nombreTableaux; }
    public boolean isSolutionTrouvee() { return solutionTrouvee; }
    public String getMessageErreur() { return messageErreur; }
    public int getNbTableauxPhase1() { return nbTableauxPhase1; }
    public int getNbTableauxPhase2() { return nbTableauxPhase2; }
    public long getTempsMs() { return tempsMs; }
}