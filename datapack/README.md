# Gravity Minigame - datapack pour GravityChanger

Ce datapack ajoute un changement de gravite automatique, periodique, par-dessus
le mod Fabric GravityChanger (https://github.com/Gaider10/GravityChanger).
Il n'y a pas besoin de recompiler le mod ni de toucher a son code source :
le datapack pilote simplement la commande `/gravity randomise` deja fournie
par le mod, a intervalle regulier.

## Pre-requis

- Un serveur (ou monde solo) Fabric avec GravityChanger + Fabric API + Cloth Config installes.
- pack_format dans `pack.mcmeta` adapte a votre version de Minecraft si besoin
  (48 correspond a peu pres a 1.21.x ; changez-le si vous jouez sur une autre version,
  Minecraft vous avertira au chargement si ca ne correspond pas).

## Installation

1. Copiez le dossier `gravity_minigame` dans `<votre_monde>/datapacks/`.
2. Dans le jeu ou la console : `/reload`.
3. Vous devriez voir un message confirmant que le datapack est charge.

## Utilisation

Regler l'intervalle (par defaut 60 secondes) :

```
/function gravity_minigame:set_interval_seconds {seconds:30}
```

ou en minutes :

```
/function gravity_minigame:set_interval_minutes {minutes:2}
```

Lancer la partie :

```
/function gravity_minigame:start
```

A partir de la, la gravite de tous les joueurs change aleatoirement toutes les
X secondes/minutes, avec un titre a l'ecran, un son, et un compte a rebours
dans la barre d'action.

Arreter la partie :

```
/function gravity_minigame:stop
```

## Personnaliser

- Pour cibler seulement certains joueurs (par ex. une equipe), remplacez `@a`
  par un selecteur plus precis dans `change_gravity.mcfunction`,
  `start.mcfunction` et `tick.mcfunction`.
- Pour changer la gravite de tout le monde vers UNE MEME direction aleatoire
  (au lieu d'une direction differente par joueur), remplacez dans
  `change_gravity.mcfunction` :

  ```
  gravity randomise @a
  ```

  par un choix aleatoire fait une seule fois puis applique a tous, par exemple :

  ```
  execute store result score #gm_dir gm_timer run random value 0..5
  execute if score #gm_dir gm_timer matches 0 run gravity set down @a
  execute if score #gm_dir gm_timer matches 1 run gravity set up @a
  execute if score #gm_dir gm_timer matches 2 run gravity set north @a
  execute if score #gm_dir gm_timer matches 3 run gravity set south @a
  execute if score #gm_dir gm_timer matches 4 run gravity set east @a
  execute if score #gm_dir gm_timer matches 5 run gravity set west @a
  ```

## Comment ca marche

- `init.mcfunction` est appele automatiquement au chargement du monde/datapack
  (via le tag `#minecraft:load`) et cree le score `gm_interval` (intervalle en
  secondes) s'il n'existe pas deja.
- `start.mcfunction` initialise le compte a rebours et lance la boucle.
- `tick.mcfunction` se reprogramme lui-meme toutes les 20 ticks (1 seconde)
  avec `schedule function ... 20t replace` tant que la partie est active ;
  quand le compte a rebours atteint 0 il appelle `change_gravity.mcfunction`
  puis relance le minuteur.
- `change_gravity.mcfunction` appelle simplement la commande `/gravity randomise`
  fournie par le mod, plus un titre/son pour prevenir les joueurs.
- `stop.mcfunction` coupe la boucle (le prochain `tick` s'arrete de lui-meme).
