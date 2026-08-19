# Cree l'objectif de score utilise pour le minijeu
scoreboard objectives add gm_timer dummy

# Valeur par defaut de l'intervalle (en secondes) si elle n'existe pas deja
execute unless score #gm_interval gm_timer matches ..2147483647 run scoreboard players set #gm_interval gm_timer 60

# Le jeu est arrete par defaut au chargement du monde
scoreboard players set #gm_running gm_timer 0

tellraw @a [{"text":"[GravityGame] ","color":"gold","bold":true},{"text":"datapack charge. Utilisez ","color":"gray"},{"text":"/function gravity_minigame:start","color":"yellow"},{"text":" pour lancer la partie.","color":"gray"}]
