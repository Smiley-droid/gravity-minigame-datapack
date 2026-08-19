# Demarre (ou redemarre) le minijeu de gravite
scoreboard objectives add gm_timer dummy
execute unless score #gm_interval gm_timer matches ..2147483647 run scoreboard players set #gm_interval gm_timer 60

scoreboard players set #gm_running gm_timer 1
scoreboard players operation #gm_timer gm_timer = #gm_interval gm_timer

tellraw @a [{"text":"[GravityGame] ","color":"gold","bold":true},{"text":"la partie commence, attention a la gravite !","color":"aqua"}]

schedule function gravity_minigame:tick 20t replace
