package model;

import java.util.ArrayList;
import java.util.List;

public class ProblemePL {

    private double[] coefficientsObjectif;
    private TypeOptimisation typeOptimisation;
    private List<Contrainte> contraintes;

    public ProblemePL(double[] coefficientsObjectif, TypeOptimisation typeOptimisation) {
        this.coefficientsObjectif = coefficientsObjectif;
        this.typeOptimisation = typeOptimisation;
        this.contraintes = new ArrayList<>();
    }

    public void ajouterContrainte(Contrainte c) {
        contraintes.add(c);
    }

    public double[] getCoefficientsObjectif() { return coefficientsObjectif; }
    public TypeOptimisation getTypeOptimisation() { return typeOptimisation; }
    public List<Contrainte> getContraintes() { return contraintes; }
}