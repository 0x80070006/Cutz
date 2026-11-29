<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset=".github/assets/banner-dark.svg">
    <img src=".github/assets/banner-light.svg" alt="Cutz" width="100%">
  </picture>
</p>

<p align="center">
  <b>Créez vos propres raccourcis d'écran d'accueil Android : une app ou un lien, avec l'icône de votre choix.</b><br>
  100 % hors ligne · aucune permission Internet · sans services Google · pensé pour GrapheneOS
</p>

<p align="center">
  <a href="https://github.com/0x80070006/Cutz/releases/latest"><img alt="version" src="https://img.shields.io/github/v/release/0x80070006/Cutz?style=flat-square&label=version&color=FF8A7A&labelColor=1B2130"></a>
  <img alt="Android 8+" src="https://img.shields.io/badge/Android-8%2B-1B2130?style=flat-square">
  <img alt="licence GPL-3.0" src="https://img.shields.io/badge/licence-GPL--3.0-1B2130?style=flat-square">
</p>

<p align="center">
  <a href="#installation">Installation</a> ·
  <a href="#fonctionnalités">Fonctionnalités</a> ·
  <a href="#icônes">Icônes</a> ·
  <a href="docs/DEVELOPPEMENT.md">Développement</a>
</p>

<p align="center">
  <img src="docs/screenshots/01-create.png" width="19%" alt="Créer un raccourci">
  <img src="docs/screenshots/02-icon-library.png" width="19%" alt="Banque d'icônes">
  <img src="docs/screenshots/03-my-shortcuts.png" width="19%" alt="Mes raccourcis">
  <img src="docs/screenshots/04-home.png" width="19%" alt="Raccourcis sur l'écran d'accueil">
  <img src="docs/screenshots/05-about.png" width="19%" alt="À propos et licences">
</p>
<p align="center"><sub>Captures réalisées sur un émulateur vierge avec des données de démonstration.</sub></p>

## Pourquoi Cutz

Les launchers ne laissent pas changer l'icône d'une app, et les apps de raccourcis demandent
souvent Internet ou les services Google. Cutz crée des raccourcis épinglés vers une app ou un
site, avec une icône tirée d'une banque de 12 096 icônes ou de votre galerie, sans jamais
toucher au réseau : la permission `INTERNET` est retirée du manifeste.

## Fonctionnalités

| | |
|---|---|
| **Créer** | Cible app installée ou lien web, nom, icône, fond, couleur, forme, taille et marge, avec aperçu en direct. |
| **Banque d'icônes** | 12 096 icônes, recherche plein texte, 18 catégories, filtres par source, section « Récents ». |
| **Votre galerie** | Une photo recadrée en carré, ou l'icône d'origine de l'app. |
| **Mes raccourcis** | Modifier, dupliquer, supprimer, restaurer, ré-épingler. Les raccourcis d'apps désinstallées sont signalés. |
| **Sauvegarde** | Export et import JSON, images de la galerie incluses. |
| **Material 3** | Couleurs dynamiques, thème clair et sombre, interface en français et en anglais. |

### Supprimer un raccourci

Android ne permet pas à une app de retirer une icône épinglée. Cutz la grise sur l'accueil, la
place dans « À retirer manuellement de l'accueil » avec la marche à suivre (appui long ›
Retirer), puis détecte quand vous l'avez retirée. Un raccourci absent de l'accueil est supprimé
directement.

## Installation

1. Téléchargez l'APK depuis la [dernière version](https://github.com/0x80070006/Cutz/releases/latest).
2. Installez-le (autorisez les sources inconnues une fois).

Toutes les dépendances sont open source et résolues depuis `google()` et `mavenCentral()`
uniquement : Cutz est compatible F-Droid, Accrescent et GitHub Releases.

### Compiler

Prérequis : JDK 17+ (celui d'Android Studio convient) et Android SDK 36.

```powershell
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
.\gradlew assembleDebug        # app/build/outputs/apk/debug/app-debug.apk
.\gradlew testDebugUnitTest    # tests unitaires JVM
```

Le build debug a l'identifiant `fr.cutz.debug` et cohabite avec la release. Release signée :
[docs/RELEASE.md](docs/RELEASE.md). Architecture, décisions techniques, pipeline des icônes et
tests : [docs/DEVELOPPEMENT.md](docs/DEVELOPPEMENT.md).

## Icônes

| Pack | Licence | Version figée | Icônes |
|---|---|---|---|
| [Simple Icons](https://github.com/simple-icons/simple-icons) | CC0-1.0 | 16.38.0 | 3 472 |
| [Tabler Icons](https://github.com/tabler/tabler-icons) | MIT | 3.52.0 (outline + filled) | 6 545 |
| [Lucide](https://github.com/lucide-icons/lucide) | ISC | 1.77.0 | 2 079 |

Les icônes sont versionnées dans `app/src/main/assets/` : le build n'accède jamais au réseau.

## Signaler un problème

Ouvrez une [issue](https://github.com/0x80070006/Cutz/issues) avec la version de Cutz, le
modèle du téléphone, la version d'Android et le launcher utilisé (l'épinglage dépend de lui).

## Licence

Code : [GPL-3.0](LICENSE). Les icônes embarquées restent sous la licence de leur pack (CC0-1.0,
MIT, ISC, compatibles GPL-3.0). Leurs textes sont dans `app/src/main/assets/licenses/` et dans
l'écran « À propos ». Les logos sont des marques de leurs propriétaires respectifs.
