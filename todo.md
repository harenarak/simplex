# Projet Java - Solveur Simplexe (Méthode des Deux Phases)

## Objectif

Créer une application Java Swing permettant :

- Saisie d'un problème de programmation linéaire
- Support des contraintes :
  - <=
  - >=
  - =
- Support :
  - Maximisation
  - Minimisation
- Génération automatique :
  - Variables d'écart
  - Variables d'excès
  - Variables artificielles
- Méthode du simplexe à deux phases
- Historique complet des tableaux
- Navigation entre les tableaux
- Affichage de la solution finale

---

# Phase 0 - Structure du projet

## Packages

```text
src/
│
├── model/
├── simplex/
├── ui/
├── util/
└── Main.java
```

---

# Phase 1 - Modèle métier

## 1. Enum Signe

```java
INFERIEUR_OU_EGAL
SUPERIEUR_OU_EGAL
EGAL
```

### TODO

- [ ] créer Signe.java

---

## 2. Enum TypeOptimisation

```java
MAX
MIN
```

### TODO

- [ ] créer TypeOptimisation.java

---

## 3. Classe Contrainte

### Attributs

```java
double[] coefficients
Signe signe
double secondMembre
```

### TODO

- [ ] constructeur
- [ ] getters

---

## 4. Classe ProblemePL

### Attributs

```java
double[] coefficientsObjectif
TypeOptimisation typeOptimisation
List<Contrainte> contraintes
```

### Méthodes

```java
ajouterContrainte()
```

### TODO

- [ ] constructeur
- [ ] getters
- [ ] ajouterContrainte()

---

# Phase 2 - Représentation d'un tableau

## Classe TableauSimplexe

### Attributs

```java
double[][] matrice

List<String> nomsColonnes

List<String> base

int numero
```

Exemple :

```text
Base  x  y  s1 a1 a2 | b
a1    1  1  0  1  0 | 4
a2    1  2 -1  0  1 | 6
W     2  3 -1  0  0 |-10
```

### TODO

- [ ] constructeur
- [ ] getters
- [ ] affichage console

---

# Phase 3 - Historique

## Classe HistoriqueSimplexe

### Attributs

```java
List<TableauSimplexe> tableaux
```

### Méthodes

```java
ajouter()
getTableau()
getNombreTableaux()
```

### TODO

- [ ] implémentation complète

---

# Phase 4 - Opérations élémentaires

## Classe PivotUtils

### TODO

### Trouver colonne entrante

```java
int trouverColonneEntrante()
```

---

### Trouver ligne sortante

```java
int trouverLigneSortante()
```

---

### Effectuer pivot

```java
void pivoter()
```

Rappel :

```text
Lp' = Lp / pivot

Li' = Li - coefficient * Lp'
```

---

# Phase 5 - Génération automatique du tableau

## Classe TableauBuilder

Entrée :

```java
ProblemePL
```

Sortie :

```java
TableauSimplexe
```

---

## Détection automatique

### <=

Ajouter :

```text
+s
```

---

### >=

Ajouter :

```text
-s + a
```

---

### =

Ajouter :

```text
+a
```

---

## TODO

- [ ] compter variables d'écart
- [ ] compter artificielles
- [ ] générer noms colonnes
- [ ] générer matrice initiale

---

# Phase 6 - Phase 1

## Classe Phase1Solver

Objectif :

```text
Min somme(ai)

ou

Max -somme(ai)
```

---

## TODO

- [ ] construire ligne W
- [ ] éliminer artificielles de la ligne W
- [ ] exécuter simplexe
- [ ] enregistrer chaque tableau

---

## Condition d'arrêt

```text
W = 0
```

---

## Vérification

Si :

```text
W > 0
```

Alors :

```text
Pas de solution réalisable
```

---

# Phase 7 - Phase 2

## Classe Phase2Solver

### TODO

- [ ] supprimer colonnes artificielles
- [ ] reconstruire Z
- [ ] remettre la vraie fonction objectif
- [ ] continuer le simplexe

---

## Résultat

```text
x1
x2
...
xn

Valeur optimale
```

---

# Phase 8 - Solveur principal

## Classe SimplexeSolver

### Méthode

```java
ResultatSimplexe resoudre(ProblemePL probleme)
```

---

## Enchaînement

```text
Construire tableau

↓

Phase 1

↓

Phase 2

↓

Résultat
```

---

# Phase 9 - Résultat

## Classe ResultatSimplexe

### Attributs

```java
double[] solution

double valeurOptimale

int nombreTableaux

boolean solutionTrouvee
```

### TODO

- [ ] constructeur
- [ ] getters

---

# Phase 10 - Interface Swing

## Fenêtre principale

### Zone fonction objectif

```text
MAX/MIN

3x + 2y
```

---

### Zone contraintes

Table :

```text
Coeff x1
Coeff x2
Coeff x3

Signe

Second membre
```

Bouton :

```text
Ajouter contrainte
```

---

### Boutons

```text
Résoudre

Effacer

Charger exemple
```

---

# Phase 11 - Visualisation des tableaux

## Onglet

```text
Historique
```

---

### JList

```text
Tableau 1
Tableau 2
Tableau 3
...
```

---

### Sélection

Quand l'utilisateur clique :

```text
Tableau 7
```

Afficher :

```text
Le tableau 7
```

dans un JTable.

---

## TODO

- [ ] JList
- [ ] JTable
- [ ] synchronisation sélection

---

# Phase 12 - Statistiques

Afficher :

```text
Nombre de tableaux : 12

Phase 1 : 5 tableaux

Phase 2 : 7 tableaux

Temps : 15 ms
```

---

# Phase 13 - Export

## Export CSV

### TODO

- [ ] exporter historique

---

## Export PDF

### TODO

- [ ] exporter tous les tableaux

---

# Phase 14 - Exemples intégrés

Menu :

```text
Exemple 1

Exemple 2

Exemple 3
```

---

# Phase 15 - Tests

## Cas à vérifier

### <= uniquement

- [ ] OK

---

### >= uniquement

- [ ] OK

---

### = uniquement

- [ ] OK

---

### Mélange

- [ ] OK

---

### Maximisation

- [ ] OK

---

### Minimisation

- [ ] OK

---

### Solution impossible

- [ ] OK

---

### Solutions multiples

- [ ] OK

---

### Problème non borné

- [ ] OK

---

# Version 1 terminée

Fonctionnalités finales :

- [ ] Génération automatique des tableaux
- [ ] Deux phases
- [ ] Historique complet
- [ ] Navigation tableau par tableau
- [ ] Résultat final
- [ ] Interface Swing
- [ ] Export PDF/CSV

# Transformation des contraintes

Avant de construire le premier tableau, chaque contrainte doit être transformée.

## Cas 1 : <=

Exemple :

x + y <= 4

Transformation :

x + y + s1 = 4

Règle :

- ajouter une variable d'écart (+s)
- pas de variable artificielle

Base initiale :

s1

---

## Cas 2 : >=

Exemple :

x + 2y >= 6

Transformation :

x + 2y - s1 + a1 = 6

Règle :

- ajouter une variable d'excès (-s)
- ajouter une variable artificielle (+a)

Base initiale :

a1

---

## Cas 3 : =

Exemple :

x + y = 4

Transformation :

x + y + a1 = 4

Règle :

- pas de variable d'écart
- pas de variable d'excès
- ajouter une variable artificielle

Base initiale :

a1

---

# Détermination automatique

Pour chaque contrainte :

SI signe == <=

    ajouter variable d'écart

SI signe == >=

    ajouter variable d'excès
    ajouter variable artificielle

SI signe == =

    ajouter variable artificielle

---

# Variables à compter

Le programme doit compter :

nombreVariablesDecision

nombreVariablesEcart

nombreVariablesExces

nombreVariablesArtificielles

---

# Exemple

Problème :

x + y = 4
x + 2y >= 6
2x + y <= 8

Variables générées :

a1
s1
a2
s2

Tableau :

x y s1 s2 a1 a2 | b

1 1  0  0  1  0 | 4
1 2 -1  0  0  1 | 6
2 1  0  1  0  0 | 8