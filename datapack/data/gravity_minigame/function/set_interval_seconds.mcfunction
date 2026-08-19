$scoreboard objectives add gm_timer dummy
$scoreboard players set #gm_interval gm_timer $(seconds)
$tellraw @a [{"text":"[GravityGame] ","color":"gold","bold":true},{"text":"intervalle regle sur $(seconds) secondes.","color":"gray"}]
