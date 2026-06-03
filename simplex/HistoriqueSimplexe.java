package simplex;

import java.util.ArrayList;
import java.util.List;

public class HistoriqueSimplexe {

    private List<TableauSimplexe> tableaux;

    public HistoriqueSimplexe() {
        this.tableaux = new ArrayList<>();
    }

    public void ajouter(TableauSimplexe tableau) {
        tableaux.add(tableau);
    }

    public TableauSimplexe getTableau(int index) {
        return tableaux.get(index);
    }

    public int getNombreTableaux() {
        return tableaux.size();
    }

    public List<TableauSimplexe> getTousTableaux() {
        return tableaux;
    }
}