# Gravity Minigame

Deux facons de transformer GravityChanger (https://github.com/Gaider10/GravityChanger)
en minijeu ou la gravite change automatiquement a intervalle regulier.

## 1. `datapack/` - aucune compilation necessaire

Un datapack qui pilote la commande `/gravity randomise` deja fournie par le mod.
Aucun code Java, aucune compilation : copiez le dossier dans `<monde>/datapacks/`
puis `/reload`. Voir `datapack/README.md` pour les commandes disponibles.

C'est la solution la plus simple si vous voulez juste jouer.

## 2. `fabric-mod/` - un vrai mod Fabric a compiler (Gradle / IntelliJ)

Un mod addon en Java qui ajoute les commandes `/gravitygame start [secondes]`
et `/gravitygame stop`, et declenche automatiquement `/gravity randomise @a`
via une boucle de tick serveur (`ServerTickEvents.END_SERVER_TICK`).

C'est ce dossier qu'il faut ouvrir pour que "ca compile dans IntelliJ".

### Ouvrir et compiler dans IntelliJ IDEA

1. `File > Open...` puis selectionnez le dossier `fabric-mod/` (pas le repo entier).
2. IntelliJ detecte le fichier `build.gradle` et propose d'importer le projet
   Gradle : acceptez ("Trust Project" puis "Import Gradle Project" si demande).
3. Attendez la fin de la synchronisation Gradle : elle va telecharger Minecraft,
   les mappings Yarn, Fabric API, Fabric Loom, et GravityChanger (via le maven
   Modrinth). **Cette etape a besoin d'un acces internet complet** (elle
   n'a pas pu etre faite dans l'environnement ou ce projet a ete genere, qui
   n'a pas acces aux serveurs de Mojang/Fabric/Gradle) : c'est normal et
   attendu que ce soit IntelliJ, chez vous, qui fasse cette premiere synchro.
4. Une fois la synchro terminee, lancez la tache Gradle `build` (panneau
   Gradle a droite, ou `./gradlew build` dans un terminal) pour compiler le
   `.jar` du mod, qui se retrouve dans `fabric-mod/build/libs/`.
5. Placez ce `.jar`, ainsi que GravityChanger, Fabric API et Cloth Config,
   dans le dossier `mods/` de votre installation Fabric.

### Si la synchro Gradle echoue ou qu'un import est en erreur

Ce code n'a pas pu etre compile ni teste dans l'environnement qui l'a genere
(pas d'acces reseau aux depots Mojang/Fabric/Gradle depuis cet environnement).
Les noms de classes et de methodes utilises (`CommandRegistrationCallback`,
`ServerTickEvents`, `PlayerManager#broadcast`, etc.) sont corrects pour les
mappings Yarn de Minecraft 1.18.1 a ma connaissance, mais peuvent legerement
varier. Dans ce cas :

- Verifiez/ajustez les versions dans `fabric-mod/gradle.properties` sur
  https://fabricmc.net/develop (Minecraft, Yarn, Fabric Loader, Fabric API)
  et sur https://modrinth.com/mod/gravitychanger/versions (GravityChanger).
- Utilisez Ctrl+Espace / Alt+Entree dans IntelliJ pour retrouver le bon nom
  de methode si un appel est souligne en rouge (c'est normal lors du
  developpement de mods Fabric, les APIs changent souvent de version en
  version).

### Personnaliser

- Intervalle par defaut : constante `intervalTicks` dans `GravityMinigameMod.java`.
- Cibler un groupe de joueurs plutot que tous : remplacez `@a` par un
  selecteur (equipe, tag...) dans `changeGravity(...)`.
