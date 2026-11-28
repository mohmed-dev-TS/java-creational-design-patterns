# 🏗️ TP 5 — Design Patterns in Java

> **Language:** Java  
> **Topic:** Creational Design Patterns

This project is an educational implementation of three fundamental **creational design patterns** from the Gang of Four (GoF) catalog. Each pattern is isolated in its own package with a concrete, easy-to-follow example.

---

## 📚 Patterns Covered

| # | Pattern | Package | Real-World Scenario |
|---|---------|---------|---------------------|
| 1 | **Singleton** | `singleton/` | Database connection manager |
| 2 | **Factory Method** | `factory/` | Notification system (Email, SMS, Mobile) |
| 3 | **Builder** | `builder/` | Computer configuration (Gaming, Office) |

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
```

---

## 🎓 Learning Objectives

By studying this project you will understand:

- ✅ How the **Singleton** pattern guarantees a unique instance across the application
- ✅ How the **Factory Method** pattern decouples object creation from the client, following the Open/Closed Principle
- ✅ How the **Builder** pattern simplifies the construction of complex objects with many optional parameters

---

## 📖 References

- *Design Patterns: Elements of Reusable Object-Oriented Software* — Gamma, Helm, Johnson, Vlissides (Gang of Four)
- [Refactoring Guru — Design Patterns](https://refactoring.guru/design-patterns)
