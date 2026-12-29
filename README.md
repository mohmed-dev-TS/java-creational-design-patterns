# 🏗️ Design Patterns in Java

> **Language:** Java  
> **Topic:** Creational, Structural & Behavioral Design Patterns

This project is an educational implementation of eight fundamental **creational, structural, and behavioral design patterns** from the Gang of Four (GoF) catalog. Each pattern is isolated in its own package with a concrete, easy-to-follow example.

---

## 📚 Patterns Covered

| # | Pattern | Category | Package | Real-World Scenario |
|---|---------|----------|---------|---------------------|
| 1 | **Singleton** | Creational | `singleton/` | Database connection manager |
| 2 | **Factory Method** | Creational | `factory/` | Notification system (Email, SMS, Mobile) |
| 3 | **Builder** | Creational | `builder/` | Computer configuration (Gaming, Office) |
| 4 | **Decorator** | Structural | `decorator/` | Beverage ordering system (Coffee + Milk) |
| 5 | **Adapter** | Structural | `adapter/` | Payment system integration (Legacy → Modern) |
| 6 | **Observer** | Behavioral | `Observer/` | Grade publication system (Subject → Students) |
| 7 | **State** | Behavioral | `state/` | Order lifecycle management (Pending → Paid → Shipped → Delivered / Cancelled) |
| 8 | **Strategy** | Behavioral | `strategie/` | Delivery fee calculation (Standard, Express, Free) |

---

## 1 · Singleton — `GestionnaireBD`

**Intent:** Ensure a class has only one instance and provide a global point of access to it.

### Class Diagram

```mermaid
classDiagram
    class GestionnaireBD {
        -String url
        -String utilisiteur
        -boolean connecte
        -static GestionnaireBD instante
        -GestionnaireBD()
        +static getInstance() GestionnaireBD
        +connecter() void
        +deconnecter() void
        +executeRequest(String r) void
        +estConnecte() boolean
    }
```

### How It Works

- The constructor is **private**, preventing external instantiation.
- `getInstance()` uses **lazy initialization**: the single instance is created only on the first call.
- The `Main` class demonstrates that two references (`bd1`, `bd2`) point to the **same object** (`bd1 == bd2` → `true`).

### Key Files

| File | Role |
|------|------|
| [`GestionnaireBD.java`](./singleton/GestionnaireBD.java) | Singleton class — DB connection manager |
| [`Main.java`](./singleton/Main.java) | Demo proving single-instance guarantee |

---

## 2 · Factory Method — Notification System

**Intent:** Define an interface for creating an object, but let subclasses decide which class to instantiate.

### Class Diagram

```mermaid
classDiagram
    class Notification {
        <<interface>>
        +envoyer(String message) void
    }

    class FabriqueNotification {
        <<abstract>>
        +creerNotification()* Notification
        +notifier(String message)* void
    }

    Notification <|.. NotificationEmail
    Notification <|.. NotificationSMS
    Notification <|.. NotificationMobile

    FabriqueNotification <|-- FabriqueEmail
    FabriqueNotification <|-- FabriqueSMS
    FabriqueNotification <|-- FabriqueMobile

    FabriqueEmail ..> NotificationEmail : creates
    FabriqueSMS ..> NotificationSMS : creates
    FabriqueMobile ..> NotificationMobile : creates
```

### How It Works

1. `Notification` is the **product interface** — every notification type implements `envoyer()`.
2. `FabriqueNotification` is the **abstract creator** — it declares `creerNotification()` (the factory method) and `notifier()`.
3. Each **concrete factory** (`FabriqueEmail`, `FabriqueSMS`, `FabriqueMobile`) overrides the factory method to instantiate the matching notification type.
4. Client code in `Main` works through the factory, never directly instantiating product classes.

### Key Files

| File | Role |
|------|------|
| [`Notification.java`](./factory/Notification.java) | Product interface |
| [`NotificationEmail.java`](./factory/NotificationEmail.java) | Concrete product — Email |
| [`NotificationSMS.java`](./factory/NotificationSMS.java) | Concrete product — SMS |
| [`NotificationMobile.java`](./factory/NotificationMobile.java) | Concrete product — Mobile push |
| [`FabriqueNotification.java`](./factory/FabriqueNotification.java) | Abstract creator (factory) |
| [`FabriqueEmail.java`](./factory/FabriqueEmail.java) | Concrete factory — Email |
| [`FabriqueSMS.java`](./factory/FabriqueSMS.java) | Concrete factory — SMS |
| [`FabriqueMobile.java`](./factory/FabriqueMobile.java) | Concrete factory — Mobile |
| [`Main.java`](./factory/Main.java) | Demo — sends notifications via each channel |

---

## 3 · Builder — Computer Configuration

**Intent:** Separate the construction of a complex object from its representation, so the same construction process can create different representations.

### Class Diagram

```mermaid
classDiagram
    class Ordinateur {
        -String processeur
        -String carteGraphique
        -int ram
        -int disqueDur
        +afficherConfiguration() void
        +getters / setters
    }

    class ConstructeurOrdinateur {
        <<abstract>>
        #Ordinateur ordinateur
        +reinitialiser() void
        +definirProcesseur(String p) void
        +definirRam(int r) void
        +definirDisque(int d) void
        +definirCarteGraphique(String c) void
        +construire()* Ordinateur
    }

    ConstructeurOrdinateur <|-- ConstructeurGaming
    ConstructeurOrdinateur <|-- ConstructeurBureautique
    ConstructeurOrdinateur --> Ordinateur : builds
```

### How It Works

1. `Ordinateur` is the **product** — a computer with CPU, GPU, RAM, and disk.
2. `ConstructeurOrdinateur` is the **abstract builder** — it exposes step-by-step methods (`definirProcesseur`, `definirRam`, etc.) and an abstract `construire()`.
3. **Concrete builders** (`ConstructeurGaming`, `ConstructeurBureautique`) override `construire()` to initialize and return a configured `Ordinateur`.
4. A client (or director) can call the builder steps in any order, then call `construire()` to get the final product.

### Key Files

| File | Role |
|------|------|
| [`Ordinateur.java`](./builder/Ordinateur.java) | Product class — the computer |
| [`ConstructeurOrdinateur.java`](./builder/ConstructeurOrdinateur.java) | Abstract builder |
| [`ConstructeurGaming.java`](./builder/ConstructeurGaming.java) | Concrete builder — Gaming PC |
| [`ConstructeurBureautique.java`](./builder/ConstructeurBureautique.java) | Concrete builder — Office PC |

---

## 4 · Decorator — Beverage Ordering System

**Intent:** Attach additional responsibilities to an object dynamically, providing a flexible alternative to subclassing for extending functionality.

### Class Diagram

```mermaid
classDiagram
    class Boisson {
        <<interface>>
        +description() String
        +cout() double
    }

    class cafe {
        +String nom
        +double prix
        +description() String
        +cout() double
    }

    class DecorateurBoisson {
        <<abstract>>
        +Boisson boisson
        +DecorateurBoisson(Boisson b)
        +cout()* double
        +description()* String
    }

    class Lait {
        +double supplement
        +Lait(Boisson b)
        +cout() double
        +description() String
    }

    Boisson <|.. cafe
    DecorateurBoisson --> Boisson : wraps
    DecorateurBoisson <|-- Lait
```

### How It Works

1. `Boisson` is the **component interface** — every beverage defines `description()` and `cout()`.
2. `cafe` is the **concrete component** — represents a base coffee with a `nom` and `prix`.
3. `DecorateurBoisson` is the **abstract decorator** — holds a reference to a wrapped `Boisson` and declares abstract `cout()` and `description()` methods.
4. `Lait` is a **concrete decorator** — extends `DecorateurBoisson`, adds a `supplement` cost to `boisson.cout()`, and appends `"avec lait"` along with the total price to the description.

### Key Files

| File | Role |
|------|------|
| [`Boisson.java`](./decorator/Boisson.java) | Component interface |
| [`cafe.java`](./decorator/cafe.java) | Concrete component — Coffee |
| [`DecorateurBoisson.java`](./decorator/DecorateurBoisson.java) | Abstract decorator |
| [`Lait.java`](./decorator/Lait.java) | Concrete decorator — Milk add-on |

---

## 5 · Adapter — Payment System Integration

**Intent:** Convert the interface of a class into another interface clients expect, allowing incompatible classes to work together.

### Class Diagram

```mermaid
classDiagram
    class paiement {
        <<interface>>
        +payer(double montant) boolean
    }

    class AncienSystemePaiement {
        -double solde
        +effecteurPaiment(double somme) boolean
        +verifierSolde() double
    }

    class AdaptateurPaiement {
        -AncienSystemePaiement ancienSysteme
        +AdaptateurPaiement(AncienSystemePaiement a)
        +payer(double montant) boolean
    }

    AdaptateurPaiement ..> paiement : target interface
    AdaptateurPaiement --> AncienSystemePaiement : wraps
```

### How It Works

1. `paiement` is the **target interface** — defines the modern `payer(double montant)` contract expected by clients.
2. `AncienSystemePaiement` is the **adaptee** — the legacy payment class exposing `effecteurPaiment(double somme)` and `verifierSolde()`.
3. `AdaptateurPaiement` is the **adapter** — wraps an `AncienSystemePaiement` instance and exposes `payer(double montant)`, delegating the payment call to the legacy `effecteurPaiment()` method.

### Key Files

| File | Role |
|------|------|
| [`paiement.java`](./adapter/paiement.java) | Target interface |
| [`AncienSystemePaiement.java`](./adapter/AncienSystemePaiement.java) | Adaptee — Legacy payment system |
| [`AdaptateurPaiement.java`](./adapter/AdaptateurPaiement.java) | Adapter bridging legacy to modern |

---

## 6 · Observer — Grade Publication System

**Intent:** Define a one-to-many dependency between objects so that when one object changes state, all its dependents are notified and updated automatically.

### Class Diagram

```mermaid
classDiagram
    class Observateur {
        <<interface>>
        +actualiser(String message) void
    }

    class Etudiant {
        +actualiser(String message) void
    }

    class PublicationNotes {
        ~List~Observateur~ observateurs
        ~String module
        +ajouterObservateur(Observateur o) void
        +supprimerObservateur(Observateur o) void
        +notifierObservateur(String m) void
        +publierNote(String nom, double note) void
    }

    Observateur <|.. Etudiant
    PublicationNotes o--> Observateur : notifies
```

### How It Works

1. `Observateur` is the **observer interface** — declares `actualiser(String message)` for receiving updates.
2. `Etudiant` is a **concrete observer** — implements `actualiser()` to print the notification message received.
3. `PublicationNotes` is the **subject** — maintains a list of `observateurs`, supports `ajouterObservateur()` and `supprimerObservateur()`, and broadcasts updates via `notifierObservateur()`.
4. Calling `publierNote(nom, note)` automatically notifies all subscribed students, as shown in `Main`.

### Key Files

| File | Role |
|------|------|
| [`Observateur.java`](./Observer/Observateur.java) | Observer interface |
| [`Etudiant.java`](./Observer/Etudiant.java) | Concrete observer — Student |
| [`PublicationNotes.java`](./Observer/PublicationNotes.java) | Subject — Grade publisher |
| [`Main.java`](./Observer/Main.java) | Demo — subscribes students and publishes a grade |

---

## 7 · State — Order Lifecycle Management

**Intent:** Allow an object to alter its behavior when its internal state changes, making it appear as if the object changed its class.

### Class Diagram

```mermaid
classDiagram
    class EtatCommande {
        <<interface>>
        +payer(Commande c) void
        +expedier(Commande c) void
        +livrer(Commande c) void
        +annuler(Commande c) void
    }

    class Commande {
        -int numero
        -double montant
        -EtatCommande etat
        +Commande(int numero, double montant)
        +changerEtat(EtatCommande e) void
        +payer() void
        +expedier() void
        +livrer() void
        +annuler() void
        +afficherEtat() void
    }

    Commande --> EtatCommande : delegates to
    EtatCommande <|.. EnAttente
    EtatCommande <|.. Payee
    EtatCommande <|.. Expediee
    EtatCommande <|.. Livree
    EtatCommande <|.. Annulee
```

### How It Works

1. `EtatCommande` is the **state interface** — defines the order actions (`payer`, `expedier`, `livrer`, `annuler`).
2. `Commande` is the **context** — starts in `EnAttente` and delegates all lifecycle actions to its current `etat` object, exposing `changerEtat()` for transitions.
3. **Concrete states** (`EnAttente`, `Payee`, `Expediee`, `Livree`, `Annulee`) handle valid transitions (e.g., `EnAttente` → `Payee` → `Expediee` → `Livree`, or cancellation into `Annulee`) and reject invalid ones.
4. `Main` demonstrates three scenarios: a normal order lifecycle, order cancellation, and a forbidden transition (`payer` then `livrer` without shipping).

### Key Files

| File | Role |
|------|------|
| [`EtatCommande.java`](./state/EtatCommande.java) | State interface |
| [`Commande.java`](./state/Commande.java) | Context — Order holding current state |
| [`EnAttente.java`](./state/EnAttente.java) | Concrete state — Pending |
| [`Payee.java`](./state/Payee.java) | Concrete state — Paid |
| [`Expediee.java`](./state/Expediee.java) | Concrete state — Shipped |
| [`Livree.java`](./state/Livree.java) | Concrete state — Delivered |
| [`Annulee.java`](./state/Annulee.java) | Concrete state — Cancelled |
| [`Main.java`](./state/Main.java) | Demo — normal cycle, cancellation, and invalid transition |

---

## 8 · Strategy — Delivery Fee Calculation

**Intent:** Define a family of algorithms, encapsulate each one, and make them interchangeable so the algorithm can vary independently from clients that use it.

### Class Diagram

```mermaid
classDiagram
    class StrategieLivraison {
        <<interface>>
        +calculerFrais(double distance) double
    }

    class Commande {
        ~int numero
        ~double montant
        ~double distance
        ~StrategieLivraison startegie
        +definierStrategie(StrategieLivraison s) void
        +calculerFrais() double
        +calculerTotal() double
    }

    Commande --> StrategieLivraison : uses
    StrategieLivraison <|.. LivraisonStandard
    StrategieLivraison <|.. LivraisonExpress
    StrategieLivraison <|.. LivraisonGratuit
```

### How It Works

1. `StrategieLivraison` is the **strategy interface** — declares `calculerFrais(double distance)`.
2. **Concrete strategies** (`LivraisonStandard`, `LivraisonExpress`, `LivraisonGratuit`) implement different delivery fee calculations (10, 30, and 0 respectively).
3. `Commande` is the **context** — holds a `StrategieLivraison` reference configurable via `definierStrategie()` and delegates fee calculation in `calculerFrais()`.
4. `Main` creates three orders and assigns a different shipping strategy to each at runtime.

### Key Files

| File | Role |
|------|------|
| [`StrategieLivraison.java`](./strategie/StrategieLivraison.java) | Strategy interface |
| [`LivraisonStandard.java`](./strategie/LivraisonStandard.java) | Concrete strategy — Standard delivery (10) |
| [`LivraisonExpress.java`](./strategie/LivraisonExpress.java) | Concrete strategy — Express delivery (30) |
| [`LivraisonGratuit.java`](./strategie/LivraisonGratuit.java) | Concrete strategy — Free delivery (0) |
| [`Commande.java`](./strategie/Commande.java) | Context — Order using a delivery strategy |
| [`Main.java`](./strategie/Main.java) | Demo — calculates fees across all strategies |

---

## 🗂️ Project Structure

```
tp_5_designPattern/
├── singleton/
│   ├── GestionnaireBD.java      # Singleton DB manager
│   └── Main.java                # Demo
├── factory/
│   ├── Notification.java        # Product interface
│   ├── NotificationEmail.java   # Concrete product
│   ├── NotificationSMS.java     # Concrete product
│   ├── NotificationMobile.java  # Concrete product
│   ├── FabriqueNotification.java# Abstract factory
│   ├── FabriqueEmail.java       # Concrete factory
│   ├── FabriqueSMS.java         # Concrete factory
│   ├── FabriqueMobile.java      # Concrete factory
│   └── Main.java                # Demo
├── builder/
│   ├── Ordinateur.java          # Product
│   ├── ConstructeurOrdinateur.java # Abstract builder
│   ├── ConstructeurGaming.java  # Concrete builder
│   └── ConstructeurBureautique.java # Concrete builder
├── decorator/
│   ├── Boisson.java             # Component interface
│   ├── cafe.java                # Concrete component
│   ├── DecorateurBoisson.java   # Abstract decorator
│   └── Lait.java                # Concrete decorator
├── adapter/
│   ├── paiement.java            # Target interface
│   ├── AncienSystemePaiement.java # Adaptee (legacy system)
│   └── AdaptateurPaiement.java  # Adapter
├── Observer/
│   ├── Observateur.java         # Observer interface
│   ├── Etudiant.java            # Concrete observer
│   ├── PublicationNotes.java    # Subject
│   └── Main.java                # Demo
├── state/
│   ├── EtatCommande.java        # State interface
│   ├── Commande.java            # Context
│   ├── EnAttente.java           # Concrete state
│   ├── Payee.java               # Concrete state
│   ├── Expediee.java            # Concrete state
│   ├── Livree.java              # Concrete state
│   ├── Annulee.java             # Concrete state
│   └── Main.java                # Demo
├── strategie/
│   ├── StrategieLivraison.java  # Strategy interface
│   ├── LivraisonStandard.java   # Concrete strategy
│   ├── LivraisonExpress.java    # Concrete strategy
│   ├── LivraisonGratuit.java    # Concrete strategy
│   ├── Commande.java            # Context
│   └── Main.java                # Demo
└── README.md
```

---

## ▶️ How to Run

### Prerequisites

- **Java JDK** 8 or higher
- Any Java IDE (IntelliJ IDEA, Eclipse, VS Code) or the command line

### Running from the command line

```bash
# Compile and run the Singleton demo
javac singleton/*.java
java singleton.Main

# Compile and run the Factory Method demo
javac factory/*.java
java factory.Main

# Compile and run the Observer demo
javac Observer/*.java
java Observer.Main

# Compile and run the State demo
javac state/*.java
java state.Main

# Compile and run the Strategy demo
javac strategie/*.java
java strategie.Main
```

---

## 🎓 Learning Objectives

By studying this project you will understand:

- ✅ How the **Singleton** pattern guarantees a unique instance across the application
- ✅ How the **Factory Method** pattern decouples object creation from the client, following the Open/Closed Principle
- ✅ How the **Builder** pattern simplifies the construction of complex objects with many optional parameters
- ✅ How the **Decorator** pattern adds responsibilities to objects dynamically without modifying their original classes
- ✅ How the **Adapter** pattern bridges incompatible interfaces so legacy and modern components can work together
- ✅ How the **Observer** pattern establishes a one-to-many subscription mechanism for automatic notifications
- ✅ How the **State** pattern encapsulates state-specific behavior and transitions cleanly into dedicated classes
- ✅ How the **Strategy** pattern makes interchangeable algorithms easy to swap at runtime

---

## 📖 References

- *Design Patterns: Elements of Reusable Object-Oriented Software* — Gamma, Helm, Johnson, Vlissides (Gang of Four)
- [Refactoring Guru — Design Patterns](https://refactoring.guru/design-patterns)
