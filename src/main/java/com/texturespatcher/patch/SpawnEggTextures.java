package com.texturespatcher.patch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.EntityList;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.util.ResourceLocation;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class SpawnEggTextures {

    public static final String ICON_SUFFIX = "_spawn_egg";

    private static final String SNOW_GUARDIAN_BASE = "tf_snow_guardian";
    private static final String SNOW_GUARDIAN_STEM = "tf_snow_guardian_spawn_gg";

    private static final Logger LOG = LogManager.getLogger("TexturesPatcher");

    // entity class simple name -> texture base name (used by eggs registered in EntityList)
    private static final Map<String, String> ENTITY_NAMES = new HashMap<String, String>();

    // spawn egg item class name -> damage value -> texture base name
    private static final Map<String, String[]> ITEM_EGGS = new HashMap<String, String[]>();

    // normalized Twilight Forest entity name -> texture base name
    private static final Map<String, String> TF_NAMES = new HashMap<String, String>();

    private static final Map<String, IIcon> NAME_ICONS = new HashMap<String, IIcon>();

    private static final Map<Integer, IIcon> ICONS = new HashMap<Integer, IIcon>();

    private static final Map<Integer, IIcon> TF_ICONS = new HashMap<Integer, IIcon>();

    private static final Map<Class<?>, IIcon> CLASS_ICONS = new HashMap<Class<?>, IIcon>();

    private static final Set<Integer> MISSES = new HashSet<Integer>();

    private static final Set<Integer> TF_MISSES = new HashSet<Integer>();

    private static Class<?> tfCreaturesClass;

    private static Map<?, ?> tfEggMap;

    private static boolean ready;

    static {
        // vanilla
        ENTITY_NAMES.put("EntityBat", "bat");
        ENTITY_NAMES.put("EntityBlaze", "blaze");
        ENTITY_NAMES.put("EntityCaveSpider", "cave_spider");
        ENTITY_NAMES.put("EntityChicken", "chicken");
        ENTITY_NAMES.put("EntityCow", "cow");
        ENTITY_NAMES.put("EntityCreeper", "creeper");
        ENTITY_NAMES.put("EntityEnderman", "enderman");
        ENTITY_NAMES.put("EntityGhast", "ghast");
        ENTITY_NAMES.put("EntityHorse", "horse");
        ENTITY_NAMES.put("EntityMagmaCube", "magma_cube");
        ENTITY_NAMES.put("EntityMooshroom", "mooshroom");
        ENTITY_NAMES.put("EntityOcelot", "ocelot");
        ENTITY_NAMES.put("EntityPig", "pig");
        ENTITY_NAMES.put("EntitySheep", "sheep");
        ENTITY_NAMES.put("EntitySilverfish", "silverfish");
        ENTITY_NAMES.put("EntitySkeleton", "skeleton");
        ENTITY_NAMES.put("EntitySlime", "slime");
        ENTITY_NAMES.put("EntitySpider", "spider");
        ENTITY_NAMES.put("EntitySquid", "squid");
        ENTITY_NAMES.put("EntityVillager", "villager");
        ENTITY_NAMES.put("EntityWitch", "witch");
        ENTITY_NAMES.put("EntityWolf", "wolf");
        ENTITY_NAMES.put("EntityPigZombie", "zombified_piglin");
        ENTITY_NAMES.put("EntityZombie", "zombie");

        // Et Futurum
        ENTITY_NAMES.put("EntityHusk", "husk");
        ENTITY_NAMES.put("EntityEndermite", "endermite");
        ENTITY_NAMES.put("EntityFox", "fox");
        ENTITY_NAMES.put("EntityShulker", "shulker");
        ENTITY_NAMES.put("EntityRabbit", "rabbit");
        ENTITY_NAMES.put("EntityZombieVillager", "zombie_villager");
        ENTITY_NAMES.put("EntityStray", "stray");
        ENTITY_NAMES.put("EntityIronGolem", "iron_golem");
        ENTITY_NAMES.put("EntitySnowman", "snow_golem");
        ENTITY_NAMES.put("EntityNewSnowGolem", "snow_golem");

        // legacy entries
        ENTITY_NAMES.put("EntityMobEnderman", "hee_enderman");
        ENTITY_NAMES.put("EntityVillagerWere", "witchery_villager");

        // Biomes O' Plenty
        ENTITY_NAMES.put("EntityJungleSpider", "bop_jungle_spider");
        ENTITY_NAMES.put("EntityRosester", "bop_rosester");
        ENTITY_NAMES.put("EntityGlob", "bop_glob");
        ENTITY_NAMES.put("EntityPhantom", "bop_phantom");
        ENTITY_NAMES.put("EntityWasp", "bop_wasp");
        ENTITY_NAMES.put("EntityBird", "bop_bird");
        ENTITY_NAMES.put("EntityPixie", "bop_pixie");

        // Witchery
        ENTITY_NAMES.put("EntityDemon", "witchery_demon");
        ENTITY_NAMES.put("EntityTreefyd", "witchery_treefyd");
        ENTITY_NAMES.put("EntityHornedHuntsman", "witchery_horned_huntsman");
        ENTITY_NAMES.put("EntityEnt", "witchery_ent");
        ENTITY_NAMES.put("EntityOwl", "witchery_owl");
        ENTITY_NAMES.put("EntityToad", "witchery_toad");
        ENTITY_NAMES.put("EntityBabaYaga", "witchery_baba_yaga");
        ENTITY_NAMES.put("EntityCovenWitch", "witchery_coven_witch");
        ENTITY_NAMES.put("EntityNightmare", "witchery_nightmare");
        ENTITY_NAMES.put("EntitySpectre", "witchery_spectre");
        ENTITY_NAMES.put("EntityPoltergeist", "witchery_potergeist");
        ENTITY_NAMES.put("EntityBanshee", "witchery_banshee");
        ENTITY_NAMES.put("EntitySpirit", "witchery_spirit");
        ENTITY_NAMES.put("EntityDeath", "witchery_death");
        ENTITY_NAMES.put("EntityWitchHunter", "witchery_witch_hunter");
        ENTITY_NAMES.put("EntityLordOfTorment", "witchery_lord_of_torment");
        ENTITY_NAMES.put("EntityImp", "witchery_flame_imp");
        ENTITY_NAMES.put("EntityMandrake", "witchery_minedrake");
        ENTITY_NAMES.put("EntityGoblin", "witchery_hobgoblin");
        ENTITY_NAMES.put("EntityGoblinMog", "witchery_mog");
        ENTITY_NAMES.put("EntityGoblinGulg", "witchery_gulp");
        ENTITY_NAMES.put("EntityLeonard", "witchery_shade_of_leonard");
        ENTITY_NAMES.put("EntityLostSoul", "witchery_lost_soul");
        ENTITY_NAMES.put("EntityWolfman", "witchery_werewolf");
        ENTITY_NAMES.put("EntityHellhound", "witchery_hellhound");
        ENTITY_NAMES.put("EntityVillageGuard", "witchery_guard");
        ENTITY_NAMES.put("EntityVampire", "witchery_vampire");
        ENTITY_NAMES.put("EntityLilith", "witchery_lilith");
        ENTITY_NAMES.put("EntityWingedMonkey", "witchery_winged_monkey");
        ENTITY_NAMES.put("EntityReflection", "witchery_reflection");

        // Ender Zoo (vanilla style egg set; its own egg item is listed in ITEM_EGGS)
        ENTITY_NAMES.put("EntityEnderminy", "ender_zoo_enderminy");
        ENTITY_NAMES.put("EntityConcussionCreeper", "ender_zoo_concussion_creeper");
        ENTITY_NAMES.put("EntityFallenKnight", "ender_zoo_fallen_knight");
        ENTITY_NAMES.put("EntityFallenMount", "ender_zoo_fallen_steed");
        ENTITY_NAMES.put("EntityWitherWitch", "ender_zoo_wither_witch");
        ENTITY_NAMES.put("EntityWitherCat", "ender_zoo_wither_cat");
        ENTITY_NAMES.put("EntityDireWolf", "ender_zoo_dire_wolf");
        ENTITY_NAMES.put("EntityDireSlime", "ender_zoo_khndrel_keght");

        // Galacticraft
        ENTITY_NAMES.put("EntityEvolvedSpider", "gc_evolved_spider");
        ENTITY_NAMES.put("EntityEvolvedZombie", "gc_evolved_zombie");
        ENTITY_NAMES.put("EntityEvolvedCreeper", "gc_evolved_creeper");
        ENTITY_NAMES.put("EntityEvolvedSkeleton", "gc_evolved_skeleton");
        ENTITY_NAMES.put("EntitySkeletonBoss", "gc_evolved_skeleton_boss");
        ENTITY_NAMES.put("EntityAlienVillager", "gc_allien_villager");
        ENTITY_NAMES.put("EntitySludgeling", "gc_sludgeling");
        ENTITY_NAMES.put("EntitySlimeling", "gc_slimeling");
        ENTITY_NAMES.put("EntityCreeperBoss", "gc_evolved_creeper_boss");

        // Galaxy Space
        ENTITY_NAMES.put("EntityEvolvedBlaze", "gc_evolved_blaze");
        ENTITY_NAMES.put("EntityBlazeBoss", "gc_evolved_blaze_boss");
        ENTITY_NAMES.put("EntityGhastBoss", "gc_evolved_ghast_boss");
        ENTITY_NAMES.put("EntityCrystalBoss", "gc_evolved_crystal_boss");
        ENTITY_NAMES.put("EntitySlimeBoss", "gc_evolved_slime_boss");
        ENTITY_NAMES.put("EntityWolfBoss", "gc_evolved_wolf_boss");
        ENTITY_NAMES.put("EntityEvolvedFireCreeper", "gc_evolved_fire_creeper");
        ENTITY_NAMES.put("EntityEvolvedFireSkeleton", "gc_evolved_fire_skeleton");
        ENTITY_NAMES.put("EntityEvolvedFireSpider", "gc_evolved_fire_spider");
        ENTITY_NAMES.put("EntityEvolvedEnderman", "gc_evolved_enderman");
        ENTITY_NAMES.put("EntityTentacles", "gc_nature_tentacle");
        ENTITY_NAMES.put("EntityEvolvedColdBlaze", "gc_evolved_cold_blaze");
        ENTITY_NAMES.put("EntityCrawler", "gc_crawler");

        // Amun-Ra
        ENTITY_NAMES.put("EntityPorcodon", "amunra_porcodon");
        ENTITY_NAMES.put("EntityARVillager", "amunra_gastropod_villager");
        ENTITY_NAMES.put("EntityRobotVillager", "amunra_robot_villager");
        ENTITY_NAMES.put("EntitySentry", "amunra_sentry");
        ENTITY_NAMES.put("EntityAlienBug", "amunra_pincer_bug");
        ENTITY_NAMES.put("EntityMummyBoss", "amunra_undead_pharaoh");

        // Electro-Magic Tools
        ENTITY_NAMES.put("EntityArcher", "electro_magic_tools_guardian_snowman");

        // Hardcore Ender Expansion custom egg item (extends ItemMonsterPlacer)
        ITEM_EGGS.put("chylex.hee.item.ItemSpawnEggs", new String[] {
            "hee_angry_enderman",
            "hee_baby_enderman",
            "hee_ender_guardian",
            "hee_vampire_bat",
            "hee_infested_bat",
            "hee_fire_golem",
            "hee_scorching_lens",
            "hee_ender_eye",
            "hee_fire_fiend",
            "hee_ender_demon",
            "hee_paralyzed_enderman",
            "hee_louse",
            "hee_haunted_miner",
            "hee_homeland_enderman",
            "hee_endermage" });

        // Ender Zoo custom spawn egg item
        ITEM_EGGS.put("crazypants.enderzoo.item.ItemSpawnEgg", new String[] {
            "ender_zoo_enderminy",
            "ender_zoo_concussion_creeper",
            "ender_zoo_fallen_knight",
            "ender_zoo_fallen_steed",
            "ender_zoo_wither_witch",
            "ender_zoo_wither_cat",
            "ender_zoo_dire_wolf",
            "ender_zoo_khndrel_keght" });

        // Natura
        ITEM_EGGS.put("mods.natura.items.SpawnEgg", new String[] {
            "natura_imp",
            "natura_heatscar_spider",
            "natura_nitro_creeper",
            "natura_baby_heatscar_spider" });

        // Thaumcraft
        ITEM_EGGS.put("thaumcraft.common.entities.ItemSpawnerEgg", new String[] {
            "tc_angry_zombie",
            "tc_furious_zombie",
            "tc_wisp",
            "tc_firebat",
            "tc_pech_forager",
            "tc_mind_spider",
            "tc_eldritch_guardian",
            "tc_champion_eldritch_guardian",
            "tc_crimson_knight",
            "tc_crimson_cleric",
            "tc_praetor",
            "tc_crimson_portal",
            "tc_eldritch_construct",
            "tc_eldritch_crab",
            "tc_shambling_husk",
            "tc_thaumic_slime",
            "tc_tainted_crawler",
            "tc_taintacle",
            "tc_taint_tendril",
            "tc_taint_spore",
            "tc_taint_spore_swarmer",
            "tc_taint_swarm",
            "tc_tainted_chicken",
            "tc_tainted_cow",
            "tc_tainted_creeper",
            "tc_tainted_pig",
            "tc_tainted_sheep",
            "tc_tainted_villager",
            "tc_giant_taintacle" });

        // Thaumic Horizons
        ITEM_EGGS.put("com.kentington.thaumichorizons.common.entities.ItemSpawnerEgg", new String[] {
            "thaumic_horizons_chromatic_sheep",
            "thaumic_horizons_self_shearing_sheep",
            "thaumic_horizons_guardian_panther",
            "thaumic_horizons_gravekeeper",
            "thaumic_horizons_familliar",
            "thaumic_horizons_chocolate_cow",
            "thaumic_horizons_scholars_chicken",
            "thaumic_horizons_golden_chicken",
            "thaumic_horizons_ore_boar",
            "thaumic_horizons_taintfeeder",
            "thaumic_horizons_endersteed",
            "thaumic_horizons_seawolf",
            "thaumic_horizons_nether_hound",
            "thaumic_horizons_lunar_wolf",
            "thaumic_horizons_zombie_horse",
            "thaumic_horizons_skeletal_horse",
            "thaumic_horizons_nightmare",
            "thaumic_horizons_meat_slime",
            "thaumic_horizons_mercurial_slime",
            "thaumic_horizons_volt_slime",
            "thaumic_horizons_medslime",
            "thaumic_horizons_sheeder",
            "thaumic_horizons_lost_soul" });

        // GregTech++
        ITEM_EGGS.put("gtPlusPlus.core.item.general.spawn.ItemCustomSpawnEgg", new String[] {
            "gtpp_staballoy_construct",
            "gtpp_infected_zealot" });

        tf("Wild Boar", "tf_wild_boar");
        tf("Bighorn Sheep", "tf_bighorn_sheep");
        tf("Wild Deer", "tf_wild_dear");
        tf("Redcap", "tf_redcap");
        tf("Swarm Spider", "tf_swarm_spider");
        tf("Naga", "tf_naga");
        tf("Skeleton Druid", "tf_skeleton_druid");
        tf("Hostile Wolf", "tf_hostile_wolf");
        tf("Twilight Wraith", "tf_twilight_wraith");
        tf("Hedge Spider", "tf_hedge_spider");
        tf("Hydra", "tf_hydra");
        tf("Twilight Lich", "tf_twilight_lich");
        tf("Glacier Penguin", "tf_penguin");
        tf("Tiny Bird", "tf_tiny_bird");
        tf("Forest Squirrel", "tf_forest_squirrel");
        tf("Forest Bunny", "tf_forest_bunny");
        tf("Forest Raven", "tf_forest_raven");
        tf("Twilight Kobold", "tf_kobold");
        tf("Mosquito Swarm", "tf_mosquito_swarm");
        tf("Death Tome", "tf_death_tome");
        tf("Minotaur", "tf_minotaur");
        tf("Minoshroom", "tf_minoshroom");
        tf("Fire Beetle", "tf_fire_beetle");
        tf("Slime Beetle", "tf_slime_beetle");
        tf("Pinch Beetle", "tf_pinch_beetle");
        tf("Maze Slime", "tf_maze_slime");
        tf("Redcap Sapper", "tf_redcap_sapper");
        tf("Mist Wolf", "tf_mist_wolf");
        tf("King Spider", "tf_king_spider");
        tf("Firefly", "tf_firefly");
        tf("Mini Ghast", "tf_carminite_ghastling");
        tf("Tower Ghast", "tf_carminite_ghastguard");
        tf("Tower Golem", "tf_carminite_golem");
        tf("Tower Termite", "tf_towerwood_borer");
        tf("Redscale Broodling", "tf_carminite_broodling");
        tf("Tower Boss", "tf_ur_ghast");
        tf("Block&Chain Goblin", "tf_block_and_chain_goblin");
        tf("Lower Goblin Knight", "tf_lower_goblin_knight");
        tf("Helmet Crab", "tf_helmet_crab");
        tf("Knight Phantom", "tf_knight_phantom");
        tf("Yeti", "tf_yeti");
        tf("Yeti Boss", "tf_alpha_yeti");
        tf("WinterWolf", "tf_winter_wolf");
        tf("SnowGuardian", SNOW_GUARDIAN_BASE);
        tf("Stable Ice Core", "tf_stable_ice_core");
        tf("Unstable Ice Core", "tf_unstable_ice_core");
        tf("Snow Queen", "tf_snow_queen");
        tf("Troll", "tf_cave_troll");
        tf("Giant Miner", "tf_giant_miner");
        tf("Armored Giant", "tf_armored_gaint");
        tf("Ice Crystal", "tf_ice_crystal");
        tf("Harbinger Cube", "tf_harbinger_cube");
        tf("Adherent", "tf_adherent");
        tf("RovingCube", "tf_roving_cube");
    }

    private SpawnEggTextures() {}

    private static void tf(String entityName, String textureBase) {
        TF_NAMES.put(normalize(entityName), textureBase);
    }

    private static String normalize(String name) {
        if (name == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(name.length());
        for (int i = 0; i < name.length(); i++) {
            char c = Character.toLowerCase(name.charAt(i));
            if ((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')) {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private static String stemOf(String base) {
        if (SNOW_GUARDIAN_BASE.equals(base)) {
            return SNOW_GUARDIAN_STEM;
        }
        return base + ICON_SUFFIX;
    }

    public static void onRegisterIcons(IIconRegister register) {
        ready = false;
        ICONS.clear();
        MISSES.clear();
        TF_ICONS.clear();
        TF_MISSES.clear();
        NAME_ICONS.clear();
        CLASS_ICONS.clear();
        if (register == null) {
            return;
        }
        boolean shouldPatch;
        try {
            shouldPatch = PatchConditions.shouldPatchSpawnEggs();
        } catch (Throwable t) {
            LOG.warn("ResourcePack status error, not gonna fix spawn eggs!", t);
            return;
        }
        if (!shouldPatch) {
            return;
        }
        try {
            preload(register);
        } catch (Throwable t) {
            LOG.warn("Spawn egg icon registration failed", t);
        }
        ready = true;
        report();
    }

    public static IIcon icon(int damage) {
        if (!ready) {
            return null;
        }
        Integer key = Integer.valueOf(damage);
        IIcon cached = ICONS.get(key);
        if (cached != null) {
            return cached;
        }
        if (MISSES.contains(key)) {
            return null;
        }
        IIcon resolved = null;
        try {
            resolved = resolveGeneric(damage);
        } catch (Throwable t) {
            LOG.warn("Spawn egg icon lookup failed for damage {}", key, t);
        }
        if (resolved == null) {
            MISSES.add(key);
            return null;
        }
        ICONS.put(key, resolved);
        return resolved;
    }

    // item-aware lookup covering the vanilla egg item, mod eggs using EntityList and custom egg items
    public static IIcon iconForItem(Object itemObject, int damage) {
        if (!ready || !(itemObject instanceof Item)) {
            return null;
        }
        Item item = (Item) itemObject;
        String className = item.getClass().getName();
        String[] table = ITEM_EGGS.get(className);
        if (table != null) {
            if (damage < 0 || damage >= table.length) {
                return null;
            }
            return NAME_ICONS.get(table[damage]);
        }
        if ("twilightforest.item.ItemTFSpawnEgg".equals(className)) {
            return tfIcon(damage);
        }
        if (item instanceof ItemMonsterPlacer) {
            return icon(damage);
        }
        return null;
    }

    public static IIcon iconForStack(Object itemObject, ItemStack stack) {
        if (stack == null) {
            return null;
        }
        return iconForItem(itemObject, stack.getItemDamage());
    }

    public static boolean isPatched(Object itemObject, ItemStack stack) {
        return iconForStack(itemObject, stack) != null;
    }

    public static boolean isActive() {
        return ready && !NAME_ICONS.isEmpty();
    }

    private static void preload(IIconRegister register) {
        LinkedHashSet<String> bases = new LinkedHashSet<String>();
        bases.addAll(ENTITY_NAMES.values());
        bases.addAll(TF_NAMES.values());
        for (String[] table : ITEM_EGGS.values()) {
            for (String base : table) {
                bases.add(base);
            }
        }
        for (String base : bases) {
            registerName(base, register);
        }
        for (Object value : EntityList.IDtoClassMapping.values()) {
            if (!(value instanceof Class)) {
                continue;
            }
            Class<?> clazz = (Class<?>) value;
            if (CLASS_ICONS.containsKey(clazz)) {
                continue;
            }
            CLASS_ICONS.put(clazz, iconForClass(clazz));
        }
    }

    private static IIcon registerName(String base, IIconRegister register) {
        IIcon known = NAME_ICONS.get(base);
        if (known != null) {
            return known;
        }
        String stem = stemOf(base);
        if (!hasTexture(stem)) {
            return null;
        }
        try {
            IIcon icon = register.registerIcon(stem);
            if (icon != null) {
                NAME_ICONS.put(base, icon);
                return icon;
            }
        } catch (RuntimeException ignored) {}
        return null;
    }

    private static IIcon iconForClass(Class<?> clazz) {
        String name = ENTITY_NAMES.get(clazz.getSimpleName());
        return name == null ? null : NAME_ICONS.get(name);
    }

    private static IIcon resolveGeneric(int damage) {
        Object info = EntityList.entityEggs.get(Integer.valueOf(damage));
        if (!(info instanceof EntityList.EntityEggInfo)) {
            return null;
        }
        Object value = EntityList.IDtoClassMapping.get(Integer.valueOf(((EntityList.EntityEggInfo) info).spawnedID));
        if (!(value instanceof Class)) {
            return null;
        }
        Class<?> clazz = (Class<?>) value;
        IIcon icon = iconForClass(clazz);
        if (icon != null) {
            CLASS_ICONS.put(clazz, icon);
        }
        return icon;
    }

    private static IIcon tfIcon(int damage) {
        Integer key = Integer.valueOf(damage);
        IIcon cached = TF_ICONS.get(key);
        if (cached != null) {
            return cached;
        }
        if (TF_MISSES.contains(key)) {
            return null;
        }
        IIcon icon = null;
        try {
            if (tfEggMap == null) {
                tfCreaturesClass = Class.forName("twilightforest.entity.TFCreatures");
                tfEggMap = (Map<?, ?>) tfCreaturesClass.getField("entityEggs").get(null);
            }
            Object info = tfEggMap.get(key);
            if (info != null) {
                int spawnedID = info.getClass().getField("spawnedID").getInt(info);
                String name = (String) tfCreaturesClass.getMethod("getStringFromID", int.class)
                    .invoke(null, Integer.valueOf(spawnedID));
                String base = TF_NAMES.get(normalize(name));
                if (base != null) {
                    icon = NAME_ICONS.get(base);
                }
            }
        } catch (Throwable t) {
            icon = null;
        }
        if (icon == null) {
            TF_MISSES.add(key);
            return null;
        }
        TF_ICONS.put(key, icon);
        return icon;
    }

    private static void report() {
        int patched = 0;
        for (Object key : EntityList.entityEggs.keySet()) {
            if (!(key instanceof Integer)) {
                continue;
            }
            Object info = EntityList.entityEggs.get(key);
            if (!(info instanceof EntityList.EntityEggInfo)) {
                continue;
            }
            Object value = EntityList.IDtoClassMapping
                .get(Integer.valueOf(((EntityList.EntityEggInfo) info).spawnedID));
            if (!(value instanceof Class)) {
                continue;
            }
            if (iconForClass((Class<?>) value) != null) {
                patched++;
            }
        }
        int customPatched = 0;
        for (String[] table : ITEM_EGGS.values()) {
            for (String base : table) {
                if (NAME_ICONS.containsKey(base)) {
                    customPatched++;
                }
            }
        }
        for (String base : TF_NAMES.values()) {
            if (NAME_ICONS.containsKey(base)) {
                customPatched++;
            }
        }
        if (patched == 0 && customPatched == 0) {
            LOG.warn("enableSeparateSpawnEggTextures is claimed, but no spawn egg textures found");
        } else {
            LOG.info("Spawn egg texture fix turned on: {} entity list eggs, {} mod egg icons", patched, customPatched);
        }
        List<String> missing = new ArrayList<String>();
        for (String base : new LinkedHashSet<String>(ENTITY_NAMES.values())) {
            if (!NAME_ICONS.containsKey(base)) {
                missing.add(base);
            }
        }
        for (String[] table : ITEM_EGGS.values()) {
            for (String base : table) {
                if (!NAME_ICONS.containsKey(base) && !missing.contains(base)) {
                    missing.add(base);
                }
            }
        }
        for (String base : TF_NAMES.values()) {
            if (!NAME_ICONS.containsKey(base) && !missing.contains(base)) {
                missing.add(base);
            }
        }
        if (!missing.isEmpty()) {
            LOG.info("Spawn egg textures missing ({}): {}", missing.size(), missing);
        }
    }

    private static boolean hasTexture(String stem) {
        try {
            return PatchConditions.isTextureAvailable(
                new ResourceLocation("minecraft", "textures/items/" + stem + ".png"));
        } catch (RuntimeException e) {
            return false;
        }
    }
}
