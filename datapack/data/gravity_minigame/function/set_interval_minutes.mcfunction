$scoreboard objectives add gm_timer dummy
$scoreboard players set #gm_temp gm_timer $(minutes)
scoreboard players set #gm_sixty gm_timer 60
scoreboard players operation #gm_temp gm_timer *= #gm_sixty gm_timer
scoreboard players operation #gm_interval gm_timer = #gm_temp gm_timer
$tellraw @a [{"text":"[GravityGame] ","color":"gold","bold":true},{"text":"intervalle regle sur $(minutes) minute(s).","color":"gray"}]
