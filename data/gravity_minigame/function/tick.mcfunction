# S'arrete tout seul si la partie n'est plus active (evite de reprogrammer indefiniment)
execute unless score #gm_running gm_timer matches 1 run return 0

scoreboard players remove #gm_timer gm_timer 1

# Affiche le compte a rebours dans la barre d'action de chaque joueur
execute if score #gm_timer gm_timer matches 1.. run title @a actionbar {"score":{"name":"#gm_timer","objective":"gm_timer"},"color":"yellow"}

# Quand le compte a rebours arrive a 0, on change la gravite et on relance le minuteur
execute if score #gm_timer gm_timer matches ..0 run function gravity_minigame:change_gravity
execute if score #gm_timer gm_timer matches ..0 run scoreboard players operation #gm_timer gm_timer = #gm_interval gm_timer

schedule function gravity_minigame:tick 20t replace
