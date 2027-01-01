[中文](#zh) ・ [English](#en)

<a id="zh"></a>
# Textures Patcher

针对 Minecraft 1.7.10 / GTNH 2.9.0 的**纯客户端材质渲染修正**模组。<br>
用于修复高版本中实现了不同面使用不同材质，而当前环境无法替换特定面的问题。<br>
还用于修复高版本不采用自动上色模式的物品材质纹理导入，如 Forestry 的电路板、电子管与蜂蜜滴。<br>
本模组**不提供材质**。本模组通过从材质包中调取材质用于修复。材质包中找不到对应材质的情况下将不进行任何操作。<br>

---

### 当前实现的补丁：

| 模组 | 方块 / 物品&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp; | 材质名称 | 具体替换面 | 开关 |
| --- | --- | --- | --- | --- |
| 原版 | 唱片机 | jukebox_bottom.png | 底面 | enableTexturesPatcherBlocks |
| 原版 | 蝙蝠刷怪蛋<br>烈焰人刷怪蛋<br>洞穴蜘蛛刷怪蛋<br>鸡刷怪蛋<br>牛刷怪蛋<br>苦力怕刷怪蛋<br>末影人刷怪蛋<br>恶魂刷怪蛋<br>马刷怪蛋<br>岩浆怪刷怪蛋<br>哞菇刷怪蛋<br>豹猫刷怪蛋<br>猪刷怪蛋<br>羊刷怪蛋<br>蠹虫刷怪蛋<br>骷髅刷怪蛋<br>史莱姆刷怪蛋<br>蜘蛛刷怪蛋<br>鱿鱼刷怪蛋<br>村民刷怪蛋<br>女巫刷怪蛋<br>狼刷怪蛋<br>僵尸猪人刷怪蛋<br>僵尸刷怪蛋 | bat_spawn_egg.png<br>blaze_spawn_egg.png<br>cave_spider_spawn_egg.png<br>chicken_spawn_egg.png<br>cow_spawn_egg.png<br>creeper_spawn_egg.png<br>enderman_spawn_egg.png<br>ghast_spawn_egg.png<br>horse_spawn_egg.png<br>magma_cube_spawn_egg.png<br>mooshroom_spawn_egg.png<br>ocelot_spawn_egg.png<br>pig_spawn_egg.png<br>sheep_spawn_egg.png<br>silverfish_spawn_egg.png<br>skeleton_spawn_egg.png<br>slime_spawn_egg.png<br>spider_spawn_egg.png<br>squid_spawn_egg.png<br>villager_spawn_egg.png<br>witch_spawn_egg.png<br>wolf_spawn_egg.png<br>zombified_piglin_spawn_egg.png<br>zombie_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Et Futurum Requiem | 末影螨刷怪蛋<br>狐狸刷怪蛋<br>尸壳刷怪蛋<br>兔子刷怪蛋<br>潜影贝刷怪蛋 | endermite_spawn_egg.png<br>fox_spawn_egg.png<br>husk_spawn_egg.png<br>rabbit_spawn_egg.png<br>shulker_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| NEI | 铁傀儡刷怪蛋<br>雪傀儡刷怪蛋 | iron_golem_spawn_egg.png<br>snow_golem_spawn_egg.png | / |enableSeparateSpawnEggTextures |
| Witchery | 村民刷怪蛋<br>恶魔刷怪蛋<br>行路花刷怪蛋<br>角魔狩猎者刷怪蛋<br>树人刷怪蛋<br>猫头鹰刷怪蛋<br>蟾蜍刷怪蛋<br>芭芭雅嘎刷怪蛋<br>聚会女巫刷怪蛋<br>梦魇刷怪蛋<br>幽魂刷怪蛋<br>整蛊幽灵刷怪蛋<br>报死女妖刷怪蛋<br>精神体刷怪蛋<br>死神刷怪蛋<br>狩巫人刷怪蛋<br>痛苦之王刷怪蛋<br>烈焰小鬼刷怪蛋<br>矿德拉草刷怪蛋<br>妖精刷怪蛋<br>莫哥刷怪蛋<br>瓜哥刷怪蛋<br>半羊人之影刷怪蛋<br>迷失之魂刷怪蛋<br>狼人刷怪蛋<br>地狱犬刷怪蛋<br>守卫刷怪蛋<br>吸血鬼刷怪蛋<br>莉莉丝刷怪蛋<br>飞翼猴子刷怪蛋<br>镜像体刷怪蛋 | witchery_villager_spawn_egg.png<br>witchery_demon_spawn_egg.png<br>witchery_treefyd_spawn_egg.png<br>witchery_horned_huntsman_spawn_egg.png<br>witchery_ent_spawn_egg.png<br>witchery_owl_spawn_egg.png<br>witchery_toad_spawn_egg.png<br>witchery_baba_yaga_spawn_egg.png<br>witchery_coven_witch_spawn_egg.png<br>witchery_nightmare_spawn_egg.png<br>witchery_spectre_spawn_egg.png<br>witchery_potergeist_spawn_egg.png<br>witchery_banshee_spawn_egg.png<br>witchery_spirit_spawn_egg.png<br>witchery_death_spawn_egg.png<br>witchery_witch_hunter_spawn_egg.png<br>witchery_lord_of_torment_spawn_egg.png<br>witchery_flame_imp_spawn_egg.png<br>witchery_minedrake_spawn_egg.png<br>witchery_hobgoblin_spawn_egg.png<br>witchery_mog_spawn_egg.png<br>witchery_gulp_spawn_egg.png<br>witchery_shade_of_leonard_spawn_egg.png<br>witchery_lost_soul_spawn_egg.png<br>witchery_werewolf_spawn_egg.png<br>witchery_hellhound_spawn_egg.png<br>witchery_guard_spawn_egg.png<br>witchery_vampire_spawn_egg.png<br>witchery_lilith_spawn_egg.png<br>witchery_winged_monkey_spawn_egg.png<br>witchery_reflection_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Hardcore Ender Expansion　| 末影人刷怪蛋<br>愤怒的末影人刷怪蛋<br>小末影人刷怪蛋<br>末影守卫刷怪蛋<br>吸血蝙蝠刷怪蛋<br>腐化蝙蝠刷怪蛋<br>火傀儡刷怪蛋<br>灼热之眼刷怪蛋<br>末影之眼刷怪蛋<br>烈焰魔刷怪蛋<br>末影魔刷怪蛋<br>麻痹的末影人刷怪蛋<br>虱刷怪蛋<br>幽魂矿工刷怪蛋<br>故土末影人刷怪蛋<br>末影法师刷怪蛋 | hee_enderman_spawn_egg.png<br>hee_angry_enderman_spawn_egg.png<br>hee_baby_enderman_spawn_egg.png<br>hee_ender_guardian_spawn_egg.png<br>hee_vampire_bat_spawn_egg.png<br>hee_infested_bat_spawn_egg.png<br>hee_fire_golem_spawn_egg.png<br>hee_scorching_lens_spawn_egg.png<br>hee_ender_eye_spawn_egg.png<br>hee_fire_fiend_spawn_egg.png<br>hee_ender_demon_spawn_egg.png<br>hee_paralyzed_enderman_spawn_egg.png<br>hee_louse_spawn_egg.png<br>hee_haunted_miner_spawn_egg.png<br>hee_homeland_enderman_spawn_egg.png<br>hee_endermage_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Village Names | 守卫者刷怪蛋<br>远古守卫者刷怪蛋 | village_names_guardian_spawn_egg.png<br>village_names_elder_guardian_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Biomes O' Plenty | 丛林蜘蛛刷怪蛋<br>品红鸡刷怪蛋<br>泥史莱姆刷怪蛋<br>魅影刷怪蛋<br>胡蜂刷怪蛋<br>鸟刷怪蛋<br>妖精刷怪蛋 | bop_jungle_spider_spawn_egg.png<br>bop_rosester_spawn_egg.png<br>bop_glob_spawn_egg.png<br>bop_phantom_spawn_egg.png<br>bop_wasp_spawn_egg.png<br>bop_bird_spawn_egg.png<br>bop_pixie_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Ender Zoo | 迷你末影人刷怪蛋<br>震荡苦力怕刷怪蛋<br>堕落骑士刷怪蛋<br>堕落战马刷怪蛋<br>凋零女巫刷怪蛋<br>凋零猫刷怪蛋<br>冰原狼刷怪蛋<br>史莱姆骑士刷怪蛋 | ender_zoo_enderminy_spawn_egg.png<br>ender_zoo_concussion_creeper_spawn_egg.png<br>ender_zoo_fallen_knight_spawn_egg.png<br>ender_zoo_fallen_steed_spawn_egg.png<br>ender_zoo_wither_witch_spawn_egg.png<br>ender_zoo_wither_cat_spawn_egg.png<br>ender_zoo_dire_wolf_spawn_egg.png<br>ender_zoo_khndrel_keght_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Galacticraft | 进化蜘蛛刷怪蛋<br>进化僵尸刷怪蛋<br>进化苦力怕刷怪蛋<br>进化骷髅刷怪蛋<br>进化骷髅之王刷怪蛋<br>外形村民刷怪蛋<br>菌泥虫刷怪蛋<br>黏滑怪刷怪蛋<br>进化苦力怕之王刷怪蛋<br>进化烈焰人之王刷怪蛋<br>进化恶魂之王刷怪蛋<br>进化水晶之王刷怪蛋<br>进化史莱姆之王刷怪蛋<br>进化狼之王刷怪蛋<br>进化火焰苦力怕刷怪蛋<br>进化火焰骷髅刷怪蛋<br>进化火焰蜘蛛刷怪蛋<br>进化末影人刷怪蛋<br>自然之手刷怪蛋<br>进化寒冰烈焰人刷怪蛋<br>飞鱼座爬行蛇刷怪蛋<br>进化烈焰人刷怪蛋 | gc_evolved_spider_spawn_egg.png<br>gc_evolved_zombie_spawn_egg.png<br>gc_evolved_creeper_spawn_egg.png<br>gc_evolved_skeleton_spawn_egg.png<br>gc_evolved_skeleton_boss_spawn_egg.png<br>gc_allien_villager_spawn_egg.png<br>gc_sludgeling_spawn_egg.png<br>gc_slimeling_spawn_egg.png<br>gc_evolved_creeper_boss_spawn_egg.png<br>gc_evolved_blaze_boss_spawn_egg.png<br>gc_evolved_ghast_boss_spawn_egg.png<br>gc_evolved_crystal_boss_spawn_egg.png<br>gc_evolved_slime_boss_spawn_egg.png<br>gc_evolved_wolf_boss_spawn_egg.png<br>gc_evolved_fire_creeper_spawn_egg.png<br>gc_evolved_fire_skeleton_spawn_egg.png<br>gc_evolved_fire_spider_spawn_egg.png<br>gc_evolved_enderman_spawn_egg.png<br>gc_nature_tentacle_spawn_egg.png<br>gc_evolved_cold_blaze_spawn_egg.png<br>gc_crawler_spawn_egg.png<br>gc_evolved_blaze_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Amun-Ra | 帕克顿刷怪蛋<br>软体动物村民刷怪蛋<br>机器人村民刷怪蛋<br>哨兵刷怪蛋<br>钳子虫刷怪蛋<br>亡灵法老刷怪蛋 | amunra_porcodon_spawn_egg.png<br>amunra_gastropod_villager_spawn_egg.png<br>amunra_robot_villager_spawn_egg.png<br>amunra_sentry_spawn_egg.png<br>amunra_pincer_bug_spawn_egg.png<br>amunra_undead_pharaoh_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Electro-Magic Tools | 雪人守卫刷怪蛋 | electro_magic_tools_guardian_snowman_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Natura | 小恶魔刷怪蛋<br>灼疤蜘蛛刷怪蛋<br>硝基苦力怕刷怪蛋<br>幼年灼疤蜘蛛刷怪蛋 | natura_imp_spawn_egg.png<br>natura_heatscar_spider_spawn_egg.png<br>natura_nitro_creeper_spawn_egg.png<br>natura_baby_heatscar_spider_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Thaumcraft | 红眼僵尸刷怪蛋<br>红眼僵尸巨人刷怪蛋<br>精灵刷怪蛋<br>九狱焱蝠刷怪蛋<br>岩精强盗刷怪蛋<br>心魔蜘蛛刷怪蛋<br>邪术守卫刷怪蛋<br>邪术领主（邪术典狱官）刷怪蛋<br>血腥骑士刷怪蛋<br>血腥教徒刷怪蛋<br>血腥主教刷怪蛋<br>血腥传送门刷怪蛋<br>邪术构装体刷怪蛋<br>邪术爪牙刷怪蛋<br>行尸走肉刷怪蛋<br>神秘史莱姆刷怪蛋<br>腐化魔蛛刷怪蛋<br>腐化触手怪刷怪蛋<br>腐化触手刷怪蛋<br>腐化孢子刷怪蛋<br>腐化孢子巢穴刷怪蛋<br>腐化孢子群刷怪蛋<br>腐化鸡刷怪蛋<br>腐化牛刷怪蛋<br>腐化苦力怕刷怪蛋<br>腐化猪刷怪蛋<br>腐化羊刷怪蛋<br>腐化村民刷怪蛋<br>巨型腐化触手刷怪蛋 | tc_angry_zombie_spawn_egg.png<br>tc_furious_zombie_spawn_egg.png<br>tc_wisp_spawn_egg.png<br>tc_firebat_spawn_egg.png<br>tc_pech_forager_spawn_egg.png<br>tc_mind_spider_spawn_egg.png<br>tc_eldritch_guardian_spawn_egg.png<br>tc_champion_eldritch_guardian_spawn_egg.png<br>tc_crimson_knight_spawn_egg.png<br>tc_crimson_cleric_spawn_egg.png<br>tc_praetor_spawn_egg.png<br>tc_crimson_portal_spawn_egg.png<br>tc_eldritch_construct_spawn_egg.png<br>tc_eldritch_crab_spawn_egg.png<br>tc_shambling_husk_spawn_egg.png<br>tc_thaumic_slime_spawn_egg.png<br>tc_tainted_crawler_spawn_egg.png<br>tc_taintacle_spawn_egg.png<br>tc_taint_tendril_spawn_egg.png<br>tc_taint_spore_spawn_egg.png<br>tc_taint_spore_swarmer_spawn_egg.png<br>tc_taint_swarm_spawn_egg.png<br>tc_tainted_chicken_spawn_egg.png<br>tc_tainted_cow_spawn_egg.png<br>tc_tainted_creeper_spawn_egg.png<br>tc_tainted_pig_spawn_egg.png<br>tc_tainted_sheep_spawn_egg.png<br>tc_tainted_villager_spawn_egg.png<br>tc_giant_taintacle_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Thaumic Horizons | 七彩羊刷怪蛋<br>自动脱毛羊刷怪蛋<br>守卫者美洲豹刷怪蛋<br>守墓人刷怪蛋<br>神秘之子刷怪蛋<br>巧克力奶牛刷怪蛋<br>学者鸡刷怪蛋<br>黄金鸡刷怪蛋<br>冶金猪刷怪蛋<br>腐化吞噬之猪刷怪蛋<br>末影骥刷怪蛋<br>海之狼刷怪蛋<br>地狱猎犬刷怪蛋<br>月之狼刷怪蛋<br>僵尸马刷怪蛋<br>骷髅马刷怪蛋<br>梦魇马刷怪蛋<br>肉质史莱姆刷怪蛋<br>水银史莱姆刷怪蛋<br>伏特史莱姆刷怪蛋<br>梅德史莱姆刷怪蛋<br>蛛羊刷怪蛋<br>迷失灵魂刷怪蛋 | thaumic_horizons_chromatic_sheep_spawn_egg.png<br>thaumic_horizons_self_shearing_sheep_spawn_egg.png<br>thaumic_horizons_guardian_panther_spawn_egg.png<br>thaumic_horizons_gravekeeper_spawn_egg.png<br>thaumic_horizons_familliar_spawn_egg.png<br>thaumic_horizons_chocolate_cow_spawn_egg.png<br>thaumic_horizons_scholars_chicken_spawn_egg.png<br>thaumic_horizons_golden_chicken_spawn_egg.png<br>thaumic_horizons_ore_boar_spawn_egg.png<br>thaumic_horizons_taintfeeder_spawn_egg.png<br>thaumic_horizons_endersteed_spawn_egg.png<br>thaumic_horizons_seawolf_spawn_egg.png<br>thaumic_horizons_nether_hound_spawn_egg.png<br>thaumic_horizons_lunar_wolf_spawn_egg.png<br>thaumic_horizons_zombie_horse_spawn_egg.png<br>thaumic_horizons_skeletal_horse_spawn_egg.png<br>thaumic_horizons_nightmare_spawn_egg.png<br>thaumic_horizons_meat_slime_spawn_egg.png<br>thaumic_horizons_mercurial_slime_spawn_egg.png<br>thaumic_horizons_volt_slime_spawn_egg.png<br>thaumic_horizons_medslime_spawn_egg.png<br>thaumic_horizons_sheeder_spawn_egg.png<br>thaumic_horizons_lost_soul_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Twilight Forest | 野猪刷怪蛋<br>大角山羊刷怪蛋<br>野鹿刷怪蛋<br>红帽地精刷怪蛋<br>集群蜘蛛刷怪蛋<br>娜迦刷怪蛋<br>骷髅德鲁伊刷怪蛋<br>愤怒的狼刷怪蛋<br>幽灵刷怪蛋<br>树篱蜘蛛刷怪蛋<br>九头蛇刷怪蛋<br>巫妖刷怪蛋<br>企鹅刷怪蛋<br>小鸟刷怪蛋<br>松鼠刷怪蛋<br>森林兔刷怪蛋<br>乌鸦刷怪蛋<br>地精刷怪蛋<br>成群的蚊子刷怪蛋<br>死亡之书刷怪蛋<br>牛头人刷怪蛋<br>米诺陶刷怪蛋<br>喷火甲虫刷怪蛋<br>黏液甲虫刷怪蛋<br>枯萎甲虫刷怪蛋<br>迷宫史莱姆刷怪蛋<br>红帽工兵刷怪蛋<br>迷雾狼刷怪蛋<br>国王蜘蛛刷怪蛋<br>萤火虫刷怪蛋<br>迷你幽灵刷怪蛋<br>高塔幽灵刷怪蛋<br>高塔铁傀儡刷怪蛋<br>高塔蠹虫刷怪蛋<br>寄生虫刷怪蛋<br>暮色恶魂刷怪蛋<br>链球地精刷怪蛋<br>地精骑士（下身）刷怪蛋<br>寄居蟹刷怪蛋<br>幻影骑士刷怪蛋<br>雪人刷怪蛋<br>雪人首领刷怪蛋<br>寒冬狼刷怪蛋<br>冰雪守护者刷怪蛋<br>冰精灵刷怪蛋<br>破碎的冰精灵刷怪蛋<br>冰雪女王刷怪蛋<br>洞穴巨魔刷怪蛋<br>巨人矿工刷怪蛋<br>装甲巨人刷怪蛋<br>冰晶体刷怪蛋<br>先驱立方体刷怪蛋<br>追随者刷怪蛋<br>悬浮立方体刷怪蛋 | tf_wild_boar_spawn_egg.png<br>tf_bighorn_sheep_spawn_egg.png<br>tf_wild_dear_spawn_egg.png<br>tf_redcap_spawn_egg.png<br>tf_swarm_spider_spawn_egg.png<br>tf_naga_spawn_egg.png<br>tf_skeleton_druid_spawn_egg.png<br>tf_hostile_wolf_spawn_egg.png<br>tf_twilight_wraith_spawn_egg.png<br>tf_hedge_spider_spawn_egg.png<br>tf_hydra_spawn_egg.png<br>tf_twilight_lich_spawn_egg.png<br>tf_penguin_spawn_egg.png<br>tf_tiny_bird_spawn_egg.png<br>tf_forest_squirrel_spawn_egg.png<br>tf_forest_bunny_spawn_egg.png<br>tf_forest_raven_spawn_egg.png<br>tf_kobold_spawn_egg.png<br>tf_mosquito_swarm_spawn_egg.png<br>tf_death_tome_spawn_egg.png<br>tf_minotaur_spawn_egg.png<br>tf_minoshroom_spawn_egg.png<br>tf_fire_beetle_spawn_egg.png<br>tf_slime_beetle_spawn_egg.png<br>tf_pinch_beetle_spawn_egg.png<br>tf_maze_slime_spawn_egg.png<br>tf_redcap_sapper_spawn_egg.png<br>tf_mist_wolf_spawn_egg.png<br>tf_king_spider_spawn_egg.png<br>tf_firefly_spawn_egg.png<br>tf_carminite_ghastling_spawn_egg.png<br>tf_carminite_ghastguard_spawn_egg.png<br>tf_carminite_golem_spawn_egg.png<br>tf_towerwood_borer_spawn_egg.png<br>tf_carminite_broodling_spawn_egg.png<br>tf_ur_ghast_spawn_egg.png<br>tf_block_and_chain_goblin_spawn_egg.png<br>tf_lower_goblin_knight_spawn_egg.png<br>tf_helmet_crab_spawn_egg.png<br>tf_knight_phantom_spawn_egg.png<br>tf_yeti_spawn_egg.png<br>tf_alpha_yeti_spawn_egg.png<br>tf_winter_wolf_spawn_egg.png<br>tf_snow_guardian_spawn_gg.png<br>tf_stable_ice_core_spawn_egg.png<br>tf_unstable_ice_core_spawn_egg.png<br>tf_snow_queen_spawn_egg.png<br>tf_cave_troll_spawn_egg.png<br>tf_giant_miner_spawn_egg.png<br>tf_armored_gaint_spawn_egg.png<br>tf_ice_crystal_spawn_egg.png<br>tf_harbinger_cube_spawn_egg.png<br>tf_adherent_spawn_egg.png<br>tf_roving_cube_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| GT++ | 贫铀合金结构刷怪蛋<br>被感染的狂热者刷怪蛋 | gtpp_staballoy_construct_spawn_egg.png<br>gtpp_infected_zealot_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| 原版 | 水下速掘附魔书<br>水下呼吸附魔书<br>爆炸保护附魔书<br>火焰保护附魔书<br>弹射物保护附魔书<br>摔落保护附魔书<br>荆棘附魔书<br>保护附魔书<br><br>火矢附魔书<br>无限附魔书<br>冲击附魔书<br>力量附魔书<br><br>击退附魔书<br>抢夺附魔书<br>锋利附魔书<br>亡灵杀手附魔书<br>节肢杀手附魔书<br>火焰附加附魔书<br><br>海之眷顾附魔书<br>铒钓附魔书<br><br>精准采集附魔书<br>时运附魔书<br>效率附魔书<br><br>耐久附魔书<br> | book_enchanted_aqua_affinity.png<br>book_enchanted_respiration.png<br>book_enchanted_blast_protection.png<br>book_enchanted_fire_protection.png<br>book_enchanted_projectile_protection.png<br>book_enchanted_feather_falling.png<br>book_enchanted_thorns.png<br>book_enchanted_protection.png<br><br>book_enchanted_flame.png<br>book_enchanted_infinity.png<br>book_enchanted_punch.png<br>book_enchanted_power.png<br><br>book_enchanted_knockback.png<br>book_enchanted_looting.png<br>book_enchanted_sharpness.png<br>book_enchanted_smite.png<br>book_enchanted_bane_of_arthropods.png<br>book_enchanted_fire_aspect.png<br><br>book_enchanted_luck_of_the_sea.png<br>book_enchanted_lure.png<br><br>book_enchanted_silk_touch.png<br>book_enchanted_fortune.png<br>book_enchanted_efficiency.png<br><br>book_enchanted_unbreaking.png | / | enableSeparateEnchantedBookTextures
| Et Futurum Requiem | 冰霜行者附魔书<br>经验修补附魔书<br>迅捷潜行附魔书 | book_enchanted_frost_walker.png<br>book_enchanted_mending.png<br>book_enchanted_swift_sneak.png | / | enableSeparateEnchantedBookTextures |
| AE2 | 谐振仓 | BlockVibrationChamberTop.png <br>运行时：BlockVibrationChamberTopOn.png<br>BlockVibrationChamberBackOn.png | 顶面<br> 背面 | enableTexturesPatcherBlocks |
| Forestry | 小型电子板<br>中型电子板<br>大型电子板<br>先进电子板 | circuitBoard_basic.png<br>circuitBoard_enhanced.png<br>circuitBoard_refined.png<br>circuitBoard_intricate.png | / | enableSeparateForestryCircuitBoardTextures |
| Forestry | 铜电子管<br>锡电子管<br>青铜电子管<br>铁电子管<br>金电子管<br>钻石电子管<br>黑曜石电子管<br>烈焰电子管<br>橡胶电子管<br>绿宝石电子管<br>磷灰石电子管<br>青金石电子管<br>末影电子管<br>铀电子管 | electronTube_copper.png<br>electronTube_tin.png<br>electronTube_bronze.png<br>electronTube_iron.png<br>electronTube_gold.png<br>electronTube_diamond.png<br>electronTube_obsidian.png<br>electronTube_blaze.png<br>electronTube_rubber.png<br>electronTube_emerald.png<br>electronTube_apatite.png<br>electronTube_lapis.png<br>electronTube_ender.png<br>electronTube_uranium.png | / | enableSeparateForestryElectronTubeTextures |
| Forestry | 蜂蜜滴 | honeyDrop.png | / | enableSeparateForestryHoneyDropTextures |
| Botany | 铜-粘土恒温管<br>铜-圆石恒温管<br>铜-沙子恒温管<br>铜-陶瓦恒温管<br>铜-沙石恒温管<br>铜-石头恒温管<br>青铜-粘土恒温管<br>青铜-圆石恒温管<br>青铜-沙子恒温管<br>青铜-陶瓦恒温管<br>青铜-沙石恒温管<br>青铜-石头恒温管<br>锡-粘土恒温管<br>锡-圆石恒温管<br>锡-沙子恒温管<br>锡-陶瓦恒温管<br>锡-沙石恒温管<br>锡-石头恒温管<br>铁-粘土恒温管<br>铁-圆石恒温管<br>铁-沙子恒温管<br>铁-陶瓦恒温管<br>铁-沙石恒温管<br>铁-石头恒温管 | electronTube_copper_clay.png<br>electronTube_copper_cobblestone.png<br>electronTube_copper_sand.png<br>electronTube_copper_terracotta.png<br>electronTube_copper_sandstone.png<br>electronTube_copper_stone.png<br>electronTube_bronze_clay.png<br>electronTube_bronze_cobblestone.png<br>electronTube_bronze_sand.png<br>electronTube_bronze_terracotta.png<br>electronTube_bronze_sandstone.png<br>electronTube_bronze_stone.png<br>electronTube_tin_clay.png<br>electronTube_tin_cobblestone.png<br>electronTube_tin_sand.png<br>electronTube_tin_terracotta.png<br>electronTube_tin_sandstone.png<br>electronTube_tin_stone.png<br>electronTube_iron_clay.png<br>electronTube_iron_cobblestone.png<br>electronTube_iron_sand.png<br>electronTube_iron_terracotta.png<br>electronTube_iron_sandstone.png<br>electronTube_iron_stone.png | / | enableSeparateBotanyElectronTubeTextures |
| GregTech | 铜锭<br>铜粒 | copper_ingot.png<br>copper_nugget.png | / | enableSeparateGTCopperItemTextures |
| Galacticraft | 燃煤发电机 | coalGenerator_inactive.png<br>运行时：<br>coalGenerator_active.png | 正面 | enableTexturesPatcherBlocks |
| Galacticraft | 压缩机 | compressor_inactive.png<br>运行时：<br>compressor_active.png | 正面 | enableTexturesPatcherBlocks |
| Galacticraft | 电动压缩机 | electric_compressor_inactive.png<br>运行时：<br>electric_compressor_active.png | 正面 | enableTexturesPatcherBlocks |
| Galacticraft | 氧气侦测仪 | detector_side_inactive.png<br>detector_top_inactive.png<br>运行时：<br>detector_side_active.png<br>detector_top_active.png | 侧面<br>顶面 | enableTexturesPatcherBlocks |
| Galacticraft | 氧气收集器 | machine_collector_fan_inactive.png<br>运行时：<br>machine_collector_fan_active.png | 使用 machine_collector_fan 的面 | enableTexturesPatcherBlocks |
| Galacticraft | 氧气释放机 | machine_distributor_fan_inactive.png<br>运行时：<br>machine_distributor_fan_active.png | 使用 machine_distributor_fan 的面 | enableTexturesPatcherBlocks |
| Galacticraft | 燃料装载机 | machine_fuelloader_0.png ~ machine_fuelloader_9.png<br>（根据燃料留存占机器容量的比例显示） | 正面 | enableTexturesPatcherBlocks |
| Galacticraft | 氧气供给机 | machine_sealer_inactive.png<br>运行时：<br>machine_sealer_active.png | 使用 machine_sealer 的面 | enableTexturesPatcherBlocks |
| Galacticraft | NASA 工程台 | workbench_nasa_bottom.png | 底面 | enableTexturesPatcherBlocks |

### 其他实现的特殊补丁

| 模组 | 方块 / 物品 / GUI | 效果 | 材质名称 | 开关 |
| --- | --- | --- | --- | --- |
| Galacticraft | 奶酪块 | 把奶酪块的物品栏中的材质独立为贴图而非方块 | cheese_block.png | enableSpecialBlockInventoryTextures |
| JABBA | 更好的桶 | 把原先用于上下面的材质改为始终用于正面的对面，并调整其他面使用侧面的材质（当正面在非上下面时，侧面材质会旋转90度） | / | enablePatchJabbaBarrelTextures |
| GregTech | 无限喷漆罐 选择颜色界面 | 将原先调用minecraft的黑色/棕色/蓝色/白色的图标修改为独立的图标 | black_dye.png<br>brown_dye.png<br>blue_dye.png<br>white_dye.png | enableGUIAdjustmentTextures:{GT_infinity_spary_can} |


---

开启方式：
1. 在材质包的该方块其他已有面/已有物品材质的位置添加材质，名称需要与表中的名称相对应。
2. 在材质包的`pack.mcmeta`文件中添加字段，参考下面的写法。
>``` json
>{
>  "pack": {
>    "pack_format": 1,
>    "description": "Enable Textures Patcher"
>  },
>  "textures_patcher": {
>    "enableTexturesPatcherBlocks": true,
>    "enableSeparateForestryCircuitBoardTextures": true,
>    "enableSeparateForestryElectronTubeTextures": true,
>    "enableSeparateForestryHoneyDropTextures": true,
>    "enableSeparateBotanyElectronTubeTextures": true,
>    "enableSeparateSpawnEggTextures": true,
>    "enableSeparateEnchantedBookTextures":true,
>    "enableSeparateGTCopperItemTextures": true,
>
>    "enableSpecialBlockInventoryTextures": true,
>    "enablePatchJabbaBarrelTextures": true,
>
>    "enableGUIAdjustmentTextures":{
>       "GT_infinity_spary_can": true
>    }
>  }
>}
>```

只有在上述两条都满足的情况下才进行材质修改，任一不满足则**完全不介入**渲染。<br>
每个开关互相独立，可以只写其中一个；同一个开关下有多个材质时也逐个判定，缺哪个就只跳过那一个。<br>

---

### Galacticraft 的机器材质修改规则：

- `_active` 缺图时回退到 `_inactive`，两张都没有则该机器的贴图完全不修改。
- 氧气侦测仪的侧面与顶面各自独立判定，缺哪一组就那一组保持原图。
- 燃料装载机按油箱占比分 10 档（0 空 ~ 9 满），缺哪一档就那一档保持原图。
- 物品栏中显示的方块始终使用`_inactive`的贴图。缺失则显示原图的贴图。（燃料装载机使用`_0`的贴图）。

### 刷怪蛋的材质修改规则：

- 所有刷怪蛋材质均放在 `assets/minecraft/textures/items/`，不放在模组路径下。
- 需要注意：GTNH环境下，末影人刷怪蛋被HardcoreEndExpansion覆写，只有`enderman_spawn_egg.png`游戏内的末影人刷怪蛋将保持原版样式不变化。

### 附魔书的材质修改规则：

- 所有附魔书材质均放在 `assets/minecraft/textures/items/`，不放在模组路径下。

### GT铜材料的材质修改规则：
- 注意：GT的铜锭与铜粒的贴图位于`assets/minecraft/textures/items/`而不是GT的文件夹下。

**最近不考虑修改其他GT的材料材质。因为GT那边已经在做材料材质的相关修改了。**

### GT无限喷漆罐GUI修改规则：
- 所有颜色Icon材质均放在 `assets/minecraft/textures/items/`。

---

### License

[CC BY-NC-SA 4.0](https://creativecommons.org/licenses/by-nc-sa/4.0/)

<br>
<br>
<br>

<a id="en"></a>

# Textures Patcher

A **client-side texture rendering fix** mod for Minecraft 1.7.10 / GTNH 2.9.0.<br>
It fixes blocks that use a different texture per face in newer versions but whose specific faces cannot be replaced in this environment.<br>
It also fixes item texture imports for items that do not use the automatic colorization mode in newer versions, such as Forestry circuit boards, electron tubes and honey drops.<br>
This mod **ships no textures**. It pulls textures from your resource pack to apply the fix. If the corresponding texture is not found in the resource pack, nothing is changed at all.<br>

---

### Currently implemented patches:

| Mod | Block/Item&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp; | Texture name | Face replaced | Toggle |
| --- | --- | --- | --- | --- |
| Vanilla | Jukebox | jukebox_bottom.png | Bottom | enableTexturesPatcherBlocks |
| Vanilla | Bat Spawn Egg<br>Blaze Spawn Egg<br>Cave Spider Spawn Egg<br>Chicken Spawn Egg<br>Cow Spawn Egg<br>Creeper Spawn Egg<br>Enderman Spawn Egg<br>Ghast Spawn Egg<br>Horse Spawn Egg<br>Magma Cube Spawn Egg<br>Mooshroom Spawn Egg<br>Ocelot Spawn Egg<br>Pig Spawn Egg<br>Sheep Spawn Egg<br>Silverfish Spawn Egg<br>Skeleton Spawn Egg<br>Slime Spawn Egg<br>Spider Spawn Egg<br>Squid Spawn Egg<br>Villager Spawn Egg<br>Witch Spawn Egg<br>Wolf Spawn Egg<br>Zombified Piglin Spawn Egg<br>Zombie Spawn Egg | bat_spawn_egg.png<br>blaze_spawn_egg.png<br>cave_spider_spawn_egg.png<br>chicken_spawn_egg.png<br>cow_spawn_egg.png<br>creeper_spawn_egg.png<br>enderman_spawn_egg.png<br>ghast_spawn_egg.png<br>horse_spawn_egg.png<br>magma_cube_spawn_egg.png<br>mooshroom_spawn_egg.png<br>ocelot_spawn_egg.png<br>pig_spawn_egg.png<br>sheep_spawn_egg.png<br>silverfish_spawn_egg.png<br>skeleton_spawn_egg.png<br>slime_spawn_egg.png<br>spider_spawn_egg.png<br>squid_spawn_egg.png<br>villager_spawn_egg.png<br>witch_spawn_egg.png<br>wolf_spawn_egg.png<br>zombified_piglin_spawn_egg.png<br>zombie_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Et Futurum Requiem | Endermite Spawn Egg<br>Fox Spawn Egg<br>Husk Spawn Egg<br>Rabbit Spawn Egg<br>Shulker Spawn Egg | endermite_spawn_egg.png<br>fox_spawn_egg.png<br>husk_spawn_egg.png<br>rabbit_spawn_egg.png<br>shulker_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| NEI | Iron Golem Spawn Egg<br>Snow Golem Spawn Egg | iron_golem_spawn_egg.png<br>snow_golem_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Witchery | Villager Spawn Egg<br>Demon Spawn Egg<br>Treefyd Spawn Egg<br>Horned Huntsman Spawn Egg<br>Ent Spawn Egg<br>Owl Spawn Egg<br>Toad Spawn Egg<br>Baba Yaga Spawn Egg<br>Coven Witch Spawn Egg<br>Nightmare Spawn Egg<br>Spectre Spawn Egg<br>Poltergeist Spawn Egg<br>Banshee Spawn Egg<br>Spirit Spawn Egg<br>Death Spawn Egg<br>Witch Hunter Spawn Egg<br>Lord Of Torment Spawn Egg<br>Flame Imp Spawn Egg<br>Minedrake Spawn Egg<br>Hobgoblin Spawn Egg<br>Mog Spawn Egg<br>Gulp Spawn Egg<br>Shade Of Leonard Spawn Egg<br>Lost Soul Spawn Egg<br>Werewolf Spawn Egg<br>Hellhound Spawn Egg<br>Guard Spawn Egg<br>Vampire Spawn Egg<br>Lilith Spawn Egg<br>Winged Monkey Spawn Egg<br>Reflection Spawn Egg | witchery_villager_spawn_egg.png<br>witchery_demon_spawn_egg.png<br>witchery_treefyd_spawn_egg.png<br>witchery_horned_huntsman_spawn_egg.png<br>witchery_ent_spawn_egg.png<br>witchery_owl_spawn_egg.png<br>witchery_toad_spawn_egg.png<br>witchery_baba_yaga_spawn_egg.png<br>witchery_coven_witch_spawn_egg.png<br>witchery_nightmare_spawn_egg.png<br>witchery_spectre_spawn_egg.png<br>witchery_potergeist_spawn_egg.png<br>witchery_banshee_spawn_egg.png<br>witchery_spirit_spawn_egg.png<br>witchery_death_spawn_egg.png<br>witchery_witch_hunter_spawn_egg.png<br>witchery_lord_of_torment_spawn_egg.png<br>witchery_flame_imp_spawn_egg.png<br>witchery_minedrake_spawn_egg.png<br>witchery_hobgoblin_spawn_egg.png<br>witchery_mog_spawn_egg.png<br>witchery_gulp_spawn_egg.png<br>witchery_shade_of_leonard_spawn_egg.png<br>witchery_lost_soul_spawn_egg.png<br>witchery_werewolf_spawn_egg.png<br>witchery_hellhound_spawn_egg.png<br>witchery_guard_spawn_egg.png<br>witchery_vampire_spawn_egg.png<br>witchery_lilith_spawn_egg.png<br>witchery_winged_monkey_spawn_egg.png<br>witchery_reflection_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Hardcore Ender Expansion | Enderman Spawn Egg<br>Angry Enderman Spawn Egg<br>Baby Enderman Spawn Egg<br>Ender Guardian Spawn Egg<br>Vampire Bat Spawn Egg<br>Infested Bat Spawn Egg<br>Fire Golem Spawn Egg<br>Scorching Lens Spawn Egg<br>Ender Eye Spawn Egg<br>Fire Fiend Spawn Egg<br>Ender Demon Spawn Egg<br>Paralyzed Enderman Spawn Egg<br>Louse Spawn Egg<br>Haunted Miner Spawn Egg<br>Homeland Enderman Spawn Egg<br>Endermage Spawn Egg | hee_enderman_spawn_egg.png<br>hee_angry_enderman_spawn_egg.png<br>hee_baby_enderman_spawn_egg.png<br>hee_ender_guardian_spawn_egg.png<br>hee_vampire_bat_spawn_egg.png<br>hee_infested_bat_spawn_egg.png<br>hee_fire_golem_spawn_egg.png<br>hee_scorching_lens_spawn_egg.png<br>hee_ender_eye_spawn_egg.png<br>hee_fire_fiend_spawn_egg.png<br>hee_ender_demon_spawn_egg.png<br>hee_paralyzed_enderman_spawn_egg.png<br>hee_louse_spawn_egg.png<br>hee_haunted_miner_spawn_egg.png<br>hee_homeland_enderman_spawn_egg.png<br>hee_endermage_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Village Names | Guardian Spawn Egg<br>Elder Guardian Spawn Egg | village_names_guardian_spawn_egg.png<br>village_names_elder_guardian_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Biomes O' Plenty | Jungle Spider Spawn Egg<br>Rosester Spawn Egg<br>Glob Spawn Egg<br>Phantom Spawn Egg<br>Wasp Spawn Egg<br>Bird Spawn Egg<br>Pixie Spawn Egg | bop_jungle_spider_spawn_egg.png<br>bop_rosester_spawn_egg.png<br>bop_glob_spawn_egg.png<br>bop_phantom_spawn_egg.png<br>bop_wasp_spawn_egg.png<br>bop_bird_spawn_egg.png<br>bop_pixie_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Ender Zoo | Enderminy Spawn Egg<br>Concussion Creeper Spawn Egg<br>Fallen Knight Spawn Egg<br>Fallen Steed Spawn Egg<br>Wither Witch Spawn Egg<br>Wither Cat Spawn Egg<br>Dire Wolf Spawn Egg<br>Khndrel Keght Spawn Egg | ender_zoo_enderminy_spawn_egg.png<br>ender_zoo_concussion_creeper_spawn_egg.png<br>ender_zoo_fallen_knight_spawn_egg.png<br>ender_zoo_fallen_steed_spawn_egg.png<br>ender_zoo_wither_witch_spawn_egg.png<br>ender_zoo_wither_cat_spawn_egg.png<br>ender_zoo_dire_wolf_spawn_egg.png<br>ender_zoo_khndrel_keght_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Galacticraft | Evolved Spider Spawn Egg<br>Evolved Zombie Spawn Egg<br>Evolved Creeper Spawn Egg<br>Evolved Skeleton Spawn Egg<br>Evolved Skeleton Boss Spawn Egg<br>Alien Villager Spawn Egg<br>Sludgeling Spawn Egg<br>Slimeling Spawn Egg<br>Evolved Creeper Boss Spawn Egg<br>Evolved Blaze Boss Spawn Egg<br>Evolved Ghast Boss Spawn Egg<br>Evolved Crystal Boss Spawn Egg<br>Evolved Slime Boss Spawn Egg<br>Evolved Wolf Boss Spawn Egg<br>Evolved Fire Creeper Spawn Egg<br>Evolved Fire Skeleton Spawn Egg<br>Evolved Fire Spider Spawn Egg<br>Evolved Enderman Spawn Egg<br>Nature Tentacle Spawn Egg<br>Evolved Cold Blaze Spawn Egg<br>Crawler Spawn Egg<br>Evolved Blaze Spawn Egg | gc_evolved_spider_spawn_egg.png<br>gc_evolved_zombie_spawn_egg.png<br>gc_evolved_creeper_spawn_egg.png<br>gc_evolved_skeleton_spawn_egg.png<br>gc_evolved_skeleton_boss_spawn_egg.png<br>gc_allien_villager_spawn_egg.png<br>gc_sludgeling_spawn_egg.png<br>gc_slimeling_spawn_egg.png<br>gc_evolved_creeper_boss_spawn_egg.png<br>gc_evolved_blaze_boss_spawn_egg.png<br>gc_evolved_ghast_boss_spawn_egg.png<br>gc_evolved_crystal_boss_spawn_egg.png<br>gc_evolved_slime_boss_spawn_egg.png<br>gc_evolved_wolf_boss_spawn_egg.png<br>gc_evolved_fire_creeper_spawn_egg.png<br>gc_evolved_fire_skeleton_spawn_egg.png<br>gc_evolved_fire_spider_spawn_egg.png<br>gc_evolved_enderman_spawn_egg.png<br>gc_nature_tentacle_spawn_egg.png<br>gc_evolved_cold_blaze_spawn_egg.png<br>gc_crawler_spawn_egg.png<br>gc_evolved_blaze_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Amun-Ra | Porcodon Spawn Egg<br>Gastropod Villager Spawn Egg<br>Robot Villager Spawn Egg<br>Sentry Spawn Egg<br>Pincer Bug Spawn Egg<br>Undead Pharaoh Spawn Egg | amunra_porcodon_spawn_egg.png<br>amunra_gastropod_villager_spawn_egg.png<br>amunra_robot_villager_spawn_egg.png<br>amunra_sentry_spawn_egg.png<br>amunra_pincer_bug_spawn_egg.png<br>amunra_undead_pharaoh_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Electro-Magic Tools | Guardian Snowman Spawn Egg | electro_magic_tools_guardian_snowman_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Natura | Imp Spawn Egg<br>Heatscar Spider Spawn Egg<br>Nitro Creeper Spawn Egg<br>Baby Heatscar Spider Spawn Egg | natura_imp_spawn_egg.png<br>natura_heatscar_spider_spawn_egg.png<br>natura_nitro_creeper_spawn_egg.png<br>natura_baby_heatscar_spider_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Thaumcraft | Angry Zombie Spawn Egg<br>Furious Zombie Spawn Egg<br>Wisp Spawn Egg<br>Firebat Spawn Egg<br>Pech Forager Spawn Egg<br>Mind Spider Spawn Egg<br>Eldritch Guardian Spawn Egg<br>Champion Eldritch Guardian Spawn Egg<br>Crimson Knight Spawn Egg<br>Crimson Cleric Spawn Egg<br>Praetor Spawn Egg<br>Crimson Portal Spawn Egg<br>Eldritch Construct Spawn Egg<br>Eldritch Crab Spawn Egg<br>Shambling Husk Spawn Egg<br>Thaumic Slime Spawn Egg<br>Tainted Crawler Spawn Egg<br>Taintacle Spawn Egg<br>Taint Tendril Spawn Egg<br>Taint Spore Spawn Egg<br>Taint Spore Swarmer Spawn Egg<br>Taint Swarm Spawn Egg<br>Tainted Chicken Spawn Egg<br>Tainted Cow Spawn Egg<br>Tainted Creeper Spawn Egg<br>Tainted Pig Spawn Egg<br>Tainted Sheep Spawn Egg<br>Tainted Villager Spawn Egg<br>Giant Taintacle Spawn Egg | tc_angry_zombie_spawn_egg.png<br>tc_furious_zombie_spawn_egg.png<br>tc_wisp_spawn_egg.png<br>tc_firebat_spawn_egg.png<br>tc_pech_forager_spawn_egg.png<br>tc_mind_spider_spawn_egg.png<br>tc_eldritch_guardian_spawn_egg.png<br>tc_champion_eldritch_guardian_spawn_egg.png<br>tc_crimson_knight_spawn_egg.png<br>tc_crimson_cleric_spawn_egg.png<br>tc_praetor_spawn_egg.png<br>tc_crimson_portal_spawn_egg.png<br>tc_eldritch_construct_spawn_egg.png<br>tc_eldritch_crab_spawn_egg.png<br>tc_shambling_husk_spawn_egg.png<br>tc_thaumic_slime_spawn_egg.png<br>tc_tainted_crawler_spawn_egg.png<br>tc_taintacle_spawn_egg.png<br>tc_taint_tendril_spawn_egg.png<br>tc_taint_spore_spawn_egg.png<br>tc_taint_spore_swarmer_spawn_egg.png<br>tc_taint_swarm_spawn_egg.png<br>tc_tainted_chicken_spawn_egg.png<br>tc_tainted_cow_spawn_egg.png<br>tc_tainted_creeper_spawn_egg.png<br>tc_tainted_pig_spawn_egg.png<br>tc_tainted_sheep_spawn_egg.png<br>tc_tainted_villager_spawn_egg.png<br>tc_giant_taintacle_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Thaumic Horizons | Chromatic Sheep Spawn Egg<br>Self-shearing Sheep Spawn Egg<br>Guardian Panther Spawn Egg<br>Gravekeeper Spawn Egg<br>Familliar Spawn Egg<br>Chocolate Cow Spawn Egg<br>Scholar's Chicken Spawn Egg<br>Golden Chicken Spawn Egg<br>Ore Boar Spawn Egg<br>Taintfeeder Spawn Egg<br>Endersteed Spawn Egg<br>Seawolf Spawn Egg<br>Nether Hound Spawn Egg<br>Lunar Wolf Spawn Egg<br>Zombie Horse Spawn Egg<br>Skeletal Horse Spawn Egg<br>Nightmare Spawn Egg<br>Meat Slime Spawn Egg<br>Mercurial Slime Spawn Egg<br>Volt Slime Spawn Egg<br>Medslime Spawn Egg<br>Sheeder Spawn Egg<br>Lost Soul Spawn Egg | thaumic_horizons_chromatic_sheep_spawn_egg.png<br>thaumic_horizons_self_shearing_sheep_spawn_egg.png<br>thaumic_horizons_guardian_panther_spawn_egg.png<br>thaumic_horizons_gravekeeper_spawn_egg.png<br>thaumic_horizons_familliar_spawn_egg.png<br>thaumic_horizons_chocolate_cow_spawn_egg.png<br>thaumic_horizons_scholars_chicken_spawn_egg.png<br>thaumic_horizons_golden_chicken_spawn_egg.png<br>thaumic_horizons_ore_boar_spawn_egg.png<br>thaumic_horizons_taintfeeder_spawn_egg.png<br>thaumic_horizons_endersteed_spawn_egg.png<br>thaumic_horizons_seawolf_spawn_egg.png<br>thaumic_horizons_nether_hound_spawn_egg.png<br>thaumic_horizons_lunar_wolf_spawn_egg.png<br>thaumic_horizons_zombie_horse_spawn_egg.png<br>thaumic_horizons_skeletal_horse_spawn_egg.png<br>thaumic_horizons_nightmare_spawn_egg.png<br>thaumic_horizons_meat_slime_spawn_egg.png<br>thaumic_horizons_mercurial_slime_spawn_egg.png<br>thaumic_horizons_volt_slime_spawn_egg.png<br>thaumic_horizons_medslime_spawn_egg.png<br>thaumic_horizons_sheeder_spawn_egg.png<br>thaumic_horizons_lost_soul_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Twilight Forest | Wild Boar Spawn Egg<br>Bighorn Sheep Spawn Egg<br>Wild Dear Spawn Egg<br>Redcap Spawn Egg<br>Swarm Spider Spawn Egg<br>Naga Spawn Egg<br>Skeleton Druid Spawn Egg<br>Hostile Wolf Spawn Egg<br>Twilight Wraith Spawn Egg<br>Hedge Spider Spawn Egg<br>Hydra Spawn Egg<br>Twilight Lich Spawn Egg<br>Penguin Spawn Egg<br>Tiny Bird Spawn Egg<br>Forest Squirrel Spawn Egg<br>Forest Bunny Spawn Egg<br>Forest Raven Spawn Egg<br>Kobold Spawn Egg<br>Mosquito Swarm Spawn Egg<br>Death Tome Spawn Egg<br>Minotaur Spawn Egg<br>Minoshroom Spawn Egg<br>Fire Beetle Spawn Egg<br>Slime Beetle Spawn Egg<br>Pinch Beetle Spawn Egg<br>Maze Slime Spawn Egg<br>Redcap Sapper Spawn Egg<br>Mist Wolf Spawn Egg<br>King Spider Spawn Egg<br>Firefly Spawn Egg<br>Carminite Ghastling Spawn Egg<br>Carminite Ghastguard Spawn Egg<br>Carminite Golem Spawn Egg<br>Towerwood Borer Spawn Egg<br>Carminite Broodling Spawn Egg<br>Ur-ghast Spawn Egg<br>Block And Chain Goblin Spawn Egg<br>Lower Goblin Knight Spawn Egg<br>Helmet Crab Spawn Egg<br>Knight Phantom Spawn Egg<br>Yeti Spawn Egg<br>Alpha Yeti Spawn Egg<br>Winter Wolf Spawn Egg<br>Snow Guardian Spawn Egg<br>Stable Ice Core Spawn Egg<br>Unstable Ice Core Spawn Egg<br>Snow Queen Spawn Egg<br>Cave Troll Spawn Egg<br>Giant Miner Spawn Egg<br>Armored Giant Spawn Egg<br>Ice Crystal Spawn Egg<br>Harbinger Cube Spawn Egg<br>Adherent Spawn Egg<br>Roving Cube Spawn Egg | tf_wild_boar_spawn_egg.png<br>tf_bighorn_sheep_spawn_egg.png<br>tf_wild_dear_spawn_egg.png<br>tf_redcap_spawn_egg.png<br>tf_swarm_spider_spawn_egg.png<br>tf_naga_spawn_egg.png<br>tf_skeleton_druid_spawn_egg.png<br>tf_hostile_wolf_spawn_egg.png<br>tf_twilight_wraith_spawn_egg.png<br>tf_hedge_spider_spawn_egg.png<br>tf_hydra_spawn_egg.png<br>tf_twilight_lich_spawn_egg.png<br>tf_penguin_spawn_egg.png<br>tf_tiny_bird_spawn_egg.png<br>tf_forest_squirrel_spawn_egg.png<br>tf_forest_bunny_spawn_egg.png<br>tf_forest_raven_spawn_egg.png<br>tf_kobold_spawn_egg.png<br>tf_mosquito_swarm_spawn_egg.png<br>tf_death_tome_spawn_egg.png<br>tf_minotaur_spawn_egg.png<br>tf_minoshroom_spawn_egg.png<br>tf_fire_beetle_spawn_egg.png<br>tf_slime_beetle_spawn_egg.png<br>tf_pinch_beetle_spawn_egg.png<br>tf_maze_slime_spawn_egg.png<br>tf_redcap_sapper_spawn_egg.png<br>tf_mist_wolf_spawn_egg.png<br>tf_king_spider_spawn_egg.png<br>tf_firefly_spawn_egg.png<br>tf_carminite_ghastling_spawn_egg.png<br>tf_carminite_ghastguard_spawn_egg.png<br>tf_carminite_golem_spawn_egg.png<br>tf_towerwood_borer_spawn_egg.png<br>tf_carminite_broodling_spawn_egg.png<br>tf_ur_ghast_spawn_egg.png<br>tf_block_and_chain_goblin_spawn_egg.png<br>tf_lower_goblin_knight_spawn_egg.png<br>tf_helmet_crab_spawn_egg.png<br>tf_knight_phantom_spawn_egg.png<br>tf_yeti_spawn_egg.png<br>tf_alpha_yeti_spawn_egg.png<br>tf_winter_wolf_spawn_egg.png<br>tf_snow_guardian_spawn_gg.png<br>tf_stable_ice_core_spawn_egg.png<br>tf_unstable_ice_core_spawn_egg.png<br>tf_snow_queen_spawn_egg.png<br>tf_cave_troll_spawn_egg.png<br>tf_giant_miner_spawn_egg.png<br>tf_armored_gaint_spawn_egg.png<br>tf_ice_crystal_spawn_egg.png<br>tf_harbinger_cube_spawn_egg.png<br>tf_adherent_spawn_egg.png<br>tf_roving_cube_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| GT++ | Staballoy Construct Spawn Egg<br>Infected Zealot Spawn Egg | gtpp_staballoy_construct_spawn_egg.png<br>gtpp_infected_zealot_spawn_egg.png | / | enableSeparateSpawnEggTextures |
| Vanilla | Enchanted Book: Aqua Affinity<br>Enchanted Book: Respiration<br>Enchanted Book: Blast Protection<br>Enchanted Book: Fire Protection<br>Enchanted Book: Projectile Protection<br>Enchanted Book: Feather Falling<br>Enchanted Book: Thorns<br>Enchanted Book: Protection<br><br>Enchanetd Book: Flame<br>Enchanted Book: Infinity<br>Enchanted Book: Punch<br>Enchanted Book: Power<br><br>Enchanted Book: Knockback<br>Enchanted Book: Looting<br>Enchanted Book: Sharpness<br>Enchanted Book: Smite<br>Enchanted Book: Bane of Arthropods<br>Enchanted Book: Fire Aspect<br><br>Enchanted Book: Luck of the Sea<br>Enchanted Book: Lure<br><br>Enchanted Book: Silk Touch<br>Enchanted Book: Fortune<br>Enchanted Book: Efficiency<br><br>Enchanted Book: Unbreaking<br> | book_enchanted_aqua_affinity.png<br>book_enchanted_respiration.png<br>book_enchanted_blast_protection.png<br>book_enchanted_fire_protection.png<br>book_enchanted_projectile_protection.png<br>book_enchanted_feather_falling.png<br>book_enchanted_thorns.png<br>book_enchanted_protection.png<br><br>book_enchanted_flame.png<br>book_enchanted_infinity.png<br>book_enchanted_punch.png<br>book_enchanted_power.png<br><br>book_enchanted_knockback.png<br>book_enchanted_looting.png<br>book_enchanted_sharpness.png<br>book_enchanted_smite.png<br>book_enchanted_bane_of_arthropods.png<br>book_enchanted_fire_aspect.png<br><br>book_enchanted_luck_of_the_sea.png<br>book_enchanted_lure.png<br><br>book_enchanted_silk_touch.png<br>book_enchanted_fortune.png<br>book_enchanted_efficiency.png<br><br>book_enchanted_unbreaking.png | / | enableSeparateEnchantedBookTextures
| Et Futurum Requiem | Enchanted Book: Frost Walker<br>Enchanted Book: Mending<br>Enchanted Book: Swift Sneak | book_enchanted_frost_walker.png<br>book_enchanted_mending.png<br>book_enchanted_swift_sneak.png | / | enableSeparateEnchantedBookTextures |
| AE2 | Vibration Chamber | BlockVibrationChamberTop.png <br>While running: BlockVibrationChamberTopOn.png<br>BlockVibrationChamberBackOn.png | Top<br>Back | enableTexturesPatcherBlocks |
| Forestry | Basic Circuit Board<br>Enhanced Circuit Board<br>Refined Circuit Board<br>Intricate Circuit Board | circuitBoard_basic.png<br>circuitBoard_enhanced.png<br>circuitBoard_refined.png<br>circuitBoard_intricate.png | / | enableSeparateForestryCircuitBoardTextures |
| Forestry | Copper Electron Tube<br>Tin Electron Tube<br>Bronze Electron Tube<br>Iron Electron Tube<br>Golden Electron Tube<br>Diamantine Electron Tube<br>Obsidian Electron Tube<br>Blazing Electron Tube<br>Rubberised Electron Tube<br>Emerald Electron Tube<br>Apatine Electron Tube<br>Lapis Electron Tube<br>Ender Electron Tube<br>Uranium238 Electron Tube | electronTube_copper.png<br>electronTube_tin.png<br>electronTube_bronze.png<br>electronTube_iron.png<br>electronTube_gold.png<br>electronTube_diamond.png<br>electronTube_obsidian.png<br>electronTube_blaze.png<br>electronTube_rubber.png<br>electronTube_emerald.png<br>electronTube_apatite.png<br>electronTube_lapis.png<br>electronTube_ender.png<br>electronTube_uranium.png | / | enableSeparateForestryElectronTubeTextures |
| Forestry | Honey Drop | honeyDrop.png | / | enableSeparateForestryHoneyDropTextures |
| Botany | Copper Clay Insulated Electron Tube<br>Copper Cobblestone Insulated Electron Tube<br>Copper Sand Insulated Electron Tube<br>Copper Hardened Clay Insulated Electron Tube<br>Copper Sandstone Insulated Electron Tube<br>Copper Stone Insulated Electron Tube<br>Bronze Clay Insulated Electron Tube<br>Bronze Cobblestone Insulated Electron Tube<br>Bronze Sand Insulated Electron Tube<br>Bronze Hardened Clay Insulated Electron Tube<br>Bronze Sandstone Insulated Electron Tube<br>Bronze Stone Insulated Electron Tube<br>Tin Clay Insulated Electron Tube<br>Tin Cobblestone Insulated Electron Tube<br>Tin Sand Insulated Electron Tube<br>Tin Hardened Clay Insulated Electron Tube<br>Tin Sandstone Insulated Electron Tube<br>Tin Stone Insulated Electron Tube<br>Iron Clay Insulated Electron Tube<br>Iron Cobblestone Insulated Electron Tube<br>Iron Sand Insulated Electron Tube<br>Iron Hardened Clay Insulated Electron Tube<br>Iron Sandstone Insulated Electron Tube<br>Iron Stone Insulated Electron Tube | electronTube_copper_clay.png<br>electronTube_copper_cobblestone.png<br>electronTube_copper_sand.png<br>electronTube_copper_terracotta.png<br>electronTube_copper_sandstone.png<br>electronTube_copper_stone.png<br>electronTube_bronze_clay.png<br>electronTube_bronze_cobblestone.png<br>electronTube_bronze_sand.png<br>electronTube_bronze_terracotta.png<br>electronTube_bronze_sandstone.png<br>electronTube_bronze_stone.png<br>electronTube_tin_clay.png<br>electronTube_tin_cobblestone.png<br>electronTube_tin_sand.png<br>electronTube_tin_terracotta.png<br>electronTube_tin_sandstone.png<br>electronTube_tin_stone.png<br>electronTube_iron_clay.png<br>electronTube_iron_cobblestone.png<br>electronTube_iron_sand.png<br>electronTube_iron_terracotta.png<br>electronTube_iron_sandstone.png<br>electronTube_iron_stone.png | / | enableSeparateBotanyElectronTubeTextures |
| GregTech | Copper Ingot<br>Copper Nugget | copper_ingot.png<br>copper_nugget.png | / | enableSeparateGTCopperItemTextures |
| Galacticraft | Coal Generator | coalGenerator_inactive.png<br>While running:<br>coalGenerator_active.png | Front | enableTexturesPatcherBlocks |
| Galacticraft | Compressor | compressor_inactive.png<br>While running:<br>compressor_active.png | Front | enableTexturesPatcherBlocks |
| Galacticraft | Electric Compressor | electric_compressor_inactive.png<br>While running:<br>electric_compressor_active.png | Front | enableTexturesPatcherBlocks |
| Galacticraft | Oxygen Detector | detector_side_inactive.png<br>detector_top_inactive.png<br>While running:<br>detector_side_active.png<br>detector_top_active.png | Side<br>Top | enableTexturesPatcherBlocks |
| Galacticraft | Oxygen Collector | machine_collector_fan_inactive.png<br>While running:<br>machine_collector_fan_active.png | Faces using machine_collector_fan | enableTexturesPatcherBlocks |
| Galacticraft | Oxygen Distributor | machine_distributor_fan_inactive.png<br>While running:<br>machine_distributor_fan_active.png | Faces using machine_distributor_fan | enableTexturesPatcherBlocks |
| Galacticraft | Fuel Loader | machine_fuelloader_0.png ~ machine_fuelloader_9.png<br>(shown according to the stored fuel ratio of the machine's capacity) | Front | enableTexturesPatcherBlocks |
| Galacticraft | Oxygen Sealer | machine_sealer_inactive.png<br>While running:<br>machine_sealer_active.png | Faces using machine_sealer | enableTexturesPatcherBlocks |
| Galacticraft | NASA Workbench | workbench_nasa_bottom.png | Bottom | enableTexturesPatcherBlocks |

### Other special implemented patches

| Mod | Block/Item | Effect&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp; | Texture name | Toggle |
| --- | --- | --- | --- | --- |
| Galacticraft | Block of Cheese | Make Block of Cheese texture in Inventory to a separate texture instead of block style | cheese_block.png | enableSpecialBlockInventoryTextures |
| JABBA | Better Barrel | Change the textures originally used for the top and bottom sides to always be used for the opposite side of the front, and adjust the other sides to use the side textures (when the front side is not on the top and bottom sides, the side textures will rotate 90 degrees) | / | enablePatchJabbaBarrelTextures |
| GregTech | Infinity Spary Can Color Choosing GUI | Change the black/brown/blue/white icons that originally called Minecraft to independent icons | black_dye.png<br>brown_dye.png<br>blue_dye.png<br>white_dye.png | enableGUIAdjustmentTextures:{GT_infinity_spary_can} |


---

How to enable:
1. Add the texture in your resource pack at the location of another existing face / existing item texture of that block / item. The name must match the table above.
2. Add the fields below to the pack's `pack.mcmeta`, following this example.
>``` json
>{
>  "pack": {
>    "pack_format": 1,
>    "description": "Enable Textures Patcher"
>  },
>  "textures_patcher": {
>    "enableTexturesPatcherBlocks": true,
>    "enableSeparateForestryCircuitBoardTextures": true,
>    "enableSeparateForestryElectronTubeTextures": true,
>    "enableSeparateForestryHoneyDropTextures": true,
>    "enableSeparateBotanyElectronTubeTextures": true,
>    "enableSeparateSpawnEggTextures": true,
>    "enableSeparateEnchantedBookTextures":true,
>    "enableSeparateGTCopperItemTextures": true,
>
>    "enableSpecialBlockInventoryTextures": true,
>    "enablePatchJabbaBarrelTextures": true,
>
>    "enableGUIAdjustmentTextures":{
>       "GT_infinity_spary_can": true
>    }
>  }
>}
>```

Textures are only modified when **both** conditions are met. If either one is missing, the mod **does not touch** the rendering at all.<br>
Each toggle is independent, so you may include only one of them. When a single toggle covers multiple textures, each one is checked individually — only the missing one is skipped.<br>

---

### Galacticraft machine texture rules:

- If `_active` is missing, it falls back to `_inactive`. If both are missing, that machine's textures are left completely untouched.
- The Oxygen Detector's side and top faces are resolved independently; whichever group is missing keeps its original texture.
- The Fuel Loader is split into 10 levels by tank fill ratio (0 = empty … 9 = full); a missing level keeps the original texture for that level. The block is redrawn immediately when the level changes, without waiting for a chunk rebuild.
- Blocks shown in the inventory always use the `_inactive` texture, or the original texture when that is missing. (The Fuel Loader uses `_0`.)

### Spawn egg texture rules:

- All the spawn egg textures go to `assets/minecraft/textures/items/`, never into a mod path.
- Note: in GTNH the enderman spawn egg is overridden by Hardcore Ender Expansion, so when only `enderman_spawn_egg.png` is provided, the in-game enderman spawn egg keeps its vanilla appearance and stays unchanged.

### Enchanted book texture rules：

- All the enchanted book textures go to `assets/minecraft/textures/items/`, never into a mod path.

### GT copper material items texture rules：
- Notice: GT copper ingot and copper nugget textures go to `assets/minecraft/textures/items/`, not into GT's path.

**NOT GONNA CHANGE OTHER MATERIAL TEXTURES CURRENTLY FOR GT ALREADY MAKING CHANGES IN PROGRESS.**

### GT Infinity Spary Can GUI rules：
- All the color icon textures go to `assets/minecraft/textures/items/`.

---

### License

[CC BY-NC-SA 4.0](https://creativecommons.org/licenses/by-nc-sa/4.0/)
