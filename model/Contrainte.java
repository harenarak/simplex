package model;

public class Contrainte {

    private double[] coefficients;
    private Signe signe;
    private double secondMembre;

    public Contrainte(double[] coefficients, Signe signe, double secondMembre) {
        this.coefficients = coefficients;
        this.signe = signe;
        this.secondMembre = secondMembre;
    }

    public double[] getCoefficients() { return coefficients; }
    public void setCoefficients(double[] coefficients) { this.coefficients = coefficients; }

    public Signe getSigne() { return signe; }
    public void setSigne(Signe signe) { this.signe = signe; }

    public double getSecondMembre() { return secondMembre; }
    public void setSecondMembre(double secondMembre) { this.secondMembre = secondMembre; }
}