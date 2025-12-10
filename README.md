# 📘 TP3 – Patron de Conception Bridge

**Année universitaire :** 2025–2026  
**Enseignante :** N. OUERHANI

## 🎯 Objectif

Comprendre et implémenter le patron de conception **Bridge** en Java, à travers deux exercices pratiques illustrant la séparation entre abstraction et implémentation.

## 📂 Structure du projet

```
TP3_DesignPattern/
└── src/main/java/com/poly
    ├── exercice1
    │   ├── Community_Manager.java
    │   ├── Developpeur.java
    │   ├── Entreprise.java
    │   ├── EntrepriseTest.java
    │   ├── Proxym.java
    │   ├── Salarie.java
    │   ├── Satoripop.java
    │   ├── Specialiste_RH.java
    │   └── Vermeg.java
    │
    └── exercice2
        ├── Ampoule.java
        ├── Appareil.java
        ├── Climatiseur.java
        ├── Radio.java
        ├── Telecommande.java
        ├── TelecommandeAvancee.java
        ├── TelecommandeBasique.java
        ├── TestSystemeTelecommande.java
        └── TV.java
```

---

## 🧩 Exercice 1 – Entreprise & Salariés (Bridge)

### 📌 Énoncé

Modéliser un système où **les entreprises** et **les salariés** évoluent indépendamment grâce au patron Bridge.

#### Entreprises modélisées :

- 🏢 Vermeg  
- 🏢 Proxym  
- 🏢 Satoripop *(à ajouter)*

#### Types de salariés :

- 👨‍💻 Développeur  
- 👩‍💼 Spécialiste RH  
- 📱 Community Manager *(à ajouter)*

### 🛠 Implémentation demandée

#### 1. Classe abstraite `Entreprise`

- Attribut(s) et constructeur paramétré
- Getters / Setters
- Méthode abstraite `travailleChez()`

#### 2. Interface `Salarie`

- Méthode : `String monTravail()`

#### 3. Ajouts à réaliser

- Nouveau salarié : `Community_Manager`
- Nouvelle entreprise : `Satoripop`

#### 4. Classe de test

- `EntrepriseTest` : tester différentes combinaisons entreprise/salarié

#### 📝 Exemple de sortie

```
Vermeg est mon entreprise et je suis spécialiste des ressources humaines.
```

---

## 🧩 Exercice 2 – Télécommandes & Appareils (Bridge)

### 📌 Énoncé

Créer un système de télécommandes capable de contrôler plusieurs appareils sans dépendre d'eux, illustrant parfaitement le patron Bridge.

### 🏗 Architecture

#### Interface `Appareil`

- `allumer()`
- `eteindre()`

#### Appareils concrets

- `TV`
- `Radio`
- `Ampoule`
- `Climatiseur` *(à ajouter)*

#### Abstraction : `Telecommande`

- Contient une référence vers un `Appareil`

#### Implémentations

- `TelecommandeBasique` → allumer / éteindre
- `TelecommandeAvancee` → ajoute `changerVolume(int volume)`  
  *(Volume applicable seulement pour TV et Radio)*

#### Classe de test

- `TestSystemeTelecommande`

---

## ▶️ Exécution du projet

### Dans IntelliJ IDEA

1. **Exercice 1**  
   Exécuter : `src/main/java/com/poly/exercice1/EntrepriseTest.java`

2. **Exercice 2**  
   Exécuter : `src/main/java/com/poly/exercice2/TestSystemeTelecommande.java`

---

## 📦 Technologies utilisées

- **Java** (JDK 17 ou 21)
- **Paradigme Orienté Objet**
- **Patron de conception Bridge**
- **IntelliJ IDEA** (structure projet)

---

## 👩‍🏫 Enseignante

**N. OUERHANI** – Année universitaire 2025–2026
