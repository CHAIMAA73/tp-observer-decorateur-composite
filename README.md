# Activité Pratique N°2 – Patterns Observer, Décorateur et Composite

**Réalisé par :** Chaimaa Zandar – GLSID3, ENSET Mohammedia
**Encadrant :** Pr. Mohamed YOUSSFI

**Vidéos de référence :**
- Observer : [YouTube](https://www.youtube.com/watch?v=1J0szjiMuJQ)
- Décorateur et Composite : [YouTube](https://www.youtube.com/watch?v=FWFW_40nNmY)

---

## 1. Objectif

Reprendre et implémenter en Java trois design patterns du GoF :
- **Observer** (pattern comportemental) : notifier automatiquement plusieurs objets lors du changement d'état d'un autre objet ;
- **Décorateur** (pattern structurel) : ajouter dynamiquement des responsabilités à un objet par composition ;
- **Composite** (pattern structurel) : manipuler de la même manière des objets simples et des groupes d'objets organisés en arborescence.

## 2. Structure du projet

Le projet est un projet **Maven multi-modules** : un module par pattern.

```
tp-observer-decorateur-composite
├── pom.xml                         (projet parent, packaging pom)
├── captures
│   ├── observer.png
│   ├── decorateur.png
│   └── composite.png
├── observer
│   ├── pom.xml
│   └── src/main/java/ma/enset/observer
│       ├── Observable.java
│       ├── ObservableImpl.java
│       ├── Observer.java
│       ├── ObserverImpl1.java
│       ├── ObserverImpl2.java
│       └── Main.java
├── decorateur
│   ├── pom.xml
│   └── src/main/java/ma/enset/decorateur
│       ├── composants
│       │   ├── Boisson.java
│       │   ├── Espresso.java
│       │   ├── Deca.java
│       │   └── Sumatra.java
│       ├── decorateurs
│       │   ├── DecorateurIngredient.java
│       │   ├── Caramel.java
│       │   ├── Chocolat.java
│       │   └── Noisette.java
│       └── Main.java
├── composite
│   ├── pom.xml
│   └── src/main/java/ma/enset/composite
│       ├── Component.java
│       ├── File.java
│       ├── Folder.java
│       └── Main.java
└── README.md
```

---

## 3. Pattern Observer

### 3.1 Principe
Le pattern **Observer** définit une relation **un-à-plusieurs** entre un objet observable (le sujet) et des observateurs. Quand le sujet change d'état, tous les observateurs abonnés sont notifiés automatiquement. Le sujet ne connaît ses observateurs qu'à travers l'interface `Observer` : ils sont **faiblement couplés**.

### 3.2 Diagramme de classes

```mermaid
classDiagram
    class Observable {
        <<interface>>
        +subscribe(Observer observer) void
        +unsubscribe(Observer observer) void
        +notifyObservers() void
    }
    class ObservableImpl {
        -List~Observer~ observers
        -int state
        +getState() int
        +setState(int state) void
    }
    class Observer {
        <<interface>>
        +update(Observable observable) void
    }
    class ObserverImpl1 {
        +update(Observable observable) void
    }
    class ObserverImpl2 {
        -List~Integer~ history
        +update(Observable observable) void
    }
    Observable <|.. ObservableImpl
    Observer <|.. ObserverImpl1
    Observer <|.. ObserverImpl2
    ObservableImpl o--> Observer : notifie
```

### 3.3 Implémentation
- `Observable` : interface avec `subscribe`, `unsubscribe` et `notifyObservers`.
- `ObservableImpl` : garde la liste des observateurs et un état entier ; la méthode `setState()` modifie l'état puis appelle `notifyObservers()`.
- `Observer` : interface avec la méthode `update(Observable observable)`.
- `ObserverImpl1` : affiche le nouvel état reçu.
- `ObserverImpl2` : conserve l'historique des états et affiche leur moyenne.

```java
public void setState(int state) {
    this.state = state;
    notifyObservers();
}

@Override
public void notifyObservers() {
    for (Observer observer : observers) {
        observer.update(this);
    }
}
```

### 3.4 Test
Les deux observateurs sont abonnés, puis l'état passe à 10 et à 20. Après le désabonnement de `ObserverImpl1`, seul `ObserverImpl2` reçoit l'état 60.

![Test Observer](captures/observer.png)

*Figure 1 : Exécution du pattern Observer (notification et désabonnement)*

---

## 4. Pattern Décorateur

### 4.1 Principe
Le pattern **Décorateur** permet d'ajouter des fonctionnalités à un objet **sans modifier sa classe** et **sans multiplier les sous-classes**. Un décorateur hérite du même type que l'objet décoré et contient une référence vers lui : il délègue l'appel puis ajoute son propre comportement. Les décorateurs peuvent être empilés.

Exemple : des **boissons** (Espresso, Déca, Sumatra) auxquelles on ajoute des **suppléments** (Caramel, Chocolat, Noisette). Chaque supplément ajoute sa description et son prix.

### 4.2 Diagramme de classes

```mermaid
classDiagram
    class Boisson {
        <<abstract>>
        #String description
        +getDescription() String
        +cout()* double
    }
    class Espresso {
        +cout() double
    }
    class Deca {
        +cout() double
    }
    class Sumatra {
        +cout() double
    }
    class DecorateurIngredient {
        <<abstract>>
        #Boisson boisson
        +getDescription()* String
    }
    class Caramel {
        +getDescription() String
        +cout() double
    }
    class Chocolat {
        +getDescription() String
        +cout() double
    }
    class Noisette {
        +getDescription() String
        +cout() double
    }
    Boisson <|-- Espresso
    Boisson <|-- Deca
    Boisson <|-- Sumatra
    Boisson <|-- DecorateurIngredient
    DecorateurIngredient o--> Boisson : décore
    DecorateurIngredient <|-- Caramel
    DecorateurIngredient <|-- Chocolat
    DecorateurIngredient <|-- Noisette
```

### 4.3 Implémentation
- `Boisson` : classe abstraite avec une description et la méthode abstraite `cout()`.
- `Espresso`, `Deca`, `Sumatra` : boissons de base (12, 10 et 15 DH).
- `DecorateurIngredient` : décorateur abstrait qui **hérite** de `Boisson` et **contient** une `Boisson`.
- `Caramel` (+3 DH), `Chocolat` (+4 DH), `Noisette` (+5 DH) : décorateurs concrets.

```java
public class Chocolat extends DecorateurIngredient {
    public Chocolat(Boisson boisson) { super(boisson); }

    @Override
    public String getDescription() { return boisson.getDescription() + ", Chocolat"; }

    @Override
    public double cout() { return boisson.cout() + 4; }
}
```

Les décorateurs s'empilent à l'exécution :
```java
Boisson b4 = new Noisette(new Caramel(new Chocolat(new Espresso())));
```

### 4.4 Test

![Test Décorateur](captures/decorateur.png)

*Figure 2 : Exécution du pattern Décorateur (boissons et suppléments empilés)*

---

## 5. Pattern Composite

### 5.1 Principe
Le pattern **Composite** organise des objets en **structure arborescente** et permet de traiter de la même façon un élément simple (**feuille**) et un groupe d'éléments (**composite**). Le client manipule uniquement le type commun `Component`, et les traitements se propagent récursivement dans l'arbre.

Exemple : un **système de fichiers**, où un dossier peut contenir des fichiers et d'autres dossiers.

### 5.2 Diagramme de classes

```mermaid
classDiagram
    class Component {
        <<abstract>>
        #String name
        +getName() String
        +print(String indentation)* void
        +getSize()* int
    }
    class File {
        -int size
        +print(String indentation) void
        +getSize() int
    }
    class Folder {
        -List~Component~ components
        +addComponent(Component c) void
        +removeComponent(Component c) void
        +getComponents() List~Component~
        +print(String indentation) void
        +getSize() int
    }
    Component <|-- File
    Component <|-- Folder
    Folder o--> "*" Component : contient
```

### 5.3 Implémentation
- `Component` : classe abstraite commune avec un nom et les méthodes `print()` et `getSize()`.
- `File` (feuille) : affiche son nom et retourne sa propre taille.
- `Folder` (composite) : contient une liste de `Component` ; `print()` et `getSize()` parcourent ses enfants de façon **récursive**.

```java
@Override
public int getSize() {
    int total = 0;
    for (Component component : components) {
        total += component.getSize();
    }
    return total;
}
```

### 5.4 Test
L'arborescence est affichée avec indentation, et la taille de chaque dossier est calculée automatiquement à partir de son contenu (1286 Ko au total). Le dossier `Images` est ensuite supprimé avec `removeComponent()`.

![Test Composite](captures/composite.png)

*Figure 3 : Exécution du pattern Composite (arborescence de fichiers et dossiers)*

---

## 6. Conclusion

Cette activité a permis d'implémenter trois patterns qui répondent à des problèmes de conception différents :
- **Observer** : diffuser automatiquement un changement d'état à plusieurs objets, avec un faible couplage entre le sujet et ses observateurs ;
- **Décorateur** : enrichir un objet dynamiquement par composition, en évitant l'explosion du nombre de sous-classes ;
- **Composite** : représenter des hiérarchies et traiter de manière uniforme les éléments simples et les groupes d'éléments.

Ces trois patterns reposent sur la programmation orientée interfaces et la composition, ce qui rend le code plus modulaire, plus réutilisable et plus facile à faire évoluer.