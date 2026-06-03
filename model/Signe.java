package model;

public enum Signe {

    INFERIEUR_OU_EGAL("<="),
    SUPERIEUR_OU_EGAL(">="),
    EGAL("=");

    private final String symbole;

    Signe(String symbole) {
        this.symbole = symbole;
    }

    public String getSymbole() {
        return symbole;
    }
}