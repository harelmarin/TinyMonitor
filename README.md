<p align="center">
  <img src="assets/image/logo.png" width="100" height="100" alt="TinyMonitor Logo">
  <h1 align="center">TinyMonitor</h1>
</p>

---

## 📸 Aperçu

<p align="center">
  <img src="assets/image/TinyMonitor.png" width="600" alt="TinyMonitor Screenshot">
</p>

---

**TinyMonitor** est un moniteur système léger, performant et élégant conçu en Java. Il offre une vue en temps réel des ressources essentielles de votre machine (CPU, RAM, Disque) dans une interface minimaliste et moderne.

![GitHub Actions](https://img.shields.io/badge/Build-Multi--OS-blue?style=for-the-badge&logo=github-actions)
![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=java)
![Platform](https://img.shields.io/badge/Platform-Windows%20%7C%20macOS-lightgrey?style=for-the-badge)

---

## ✨ Fonctionnalités

- 🚀 **Léger & Rapide** : Consommation de ressources minimale.
- 💻 **Multi-plateforme** : Disponible sur Windows (.exe) et macOS (.dmg).
- 📈 **Suivi en temps réel** :
  - **CPU** : Utilisation globale du processeur.
  - **RAM** : Mémoire vive utilisée et disponible.
  - **Disque** : Espace de stockage utilisé.
- 🌑 **Design Premium** : Interface sombre (Dark Mode) avec une esthétique soignée basée sur JavaFX.

---

## 🚀 Installation & Utilisation

### 📦 Téléchargement (Recommandé)

Le projet dispose d'une chaîne d'intégration continue via **GitHub Actions** qui génère automatiquement les exécutables à chaque mise à jour.

1. Rendez-vous dans l'onglet **Actions** de ce dépôt.
2. Cliquez sur le dernier build réussi de "**Multi-OS Build (EXE & DMG)**".
3. Dans la section **Artifacts** en bas de page, téléchargez la version correspondant à votre système :
   - `TinyMonitor-windows-latest` pour Windows (.exe).
   - `TinyMonitor-macos-latest` pour macOS (.dmg).
4. Installez et lancez l'application.

### 🛠️ Build Local (Développement)

Si vous souhaitez compiler le projet vous-même :

#### Prérequis
- **JDK 21** ou supérieur.
- **Maven** installé.

#### Étapes
1. Clonez le dépôt :
   ```bash
   git clone https://github.com/harelmarin/TinyMonitor.git
   cd TinyMonitor
   ```
2. Compilez le projet :
   ```bash
   mvn clean package
   ```
3. Lancez l'application :
   ```bash
   mvn javafx:run
   ```

*(Le fichier JAR exécutable se trouvera dans le dossier `target/`.)*

---

## 🛠️ Stack Technique

- **Langage** : Java 21
- **Interface Graphique** : JavaFX
- **Système de Build** : Maven
- **Données Système** : [OSHI](https://github.com/oshi/oshi)
- **CI/CD Automation** : GitHub Actions
  - Utilise `jpackage` pour générer des installateurs natifs (`.exe` pour Windows, `.dmg` pour macOS).
  - Génère automatiquement des **Artifacts** à chaque push sur la branche `main`.

---

