import java.util.*;

// Container for all static, read-only game data (Moves, Creatures, Locations, Types)
public class GameData {
    public static final Map<String, Move> allMoves = new HashMap<>();
    public static final Map<String, Creature> allCreatures = new HashMap<>();
    public static final Map<String, Location> allLocations = new HashMap<>();
    public static final Map<String, Map<String, Double>> typeEffectiveness = new HashMap<>();
    public static final Map<String, String[]> locationEncounters = new HashMap<>();

    public static void initializeData() {
        // --- MOVES ---
        // --- TOWN 1 MOVES ---
        allMoves.put("tail_whip", new Move("Tail Whip", 20, "water", 100, 15, "lower_accuracy_10", null));
        allMoves.put("moon's_gaze", new Move("Moon's Gaze", 0, "lunar", 70, 10, "lower_accuracy_10", "The creature attempts to confuse its foe."));
        allMoves.put("eclipse_devour", new Move("Eclipse Devour", 60, "lunar", 50, 15, "damage", null));
        allMoves.put("water_fangs", new Move("Water Fangs", 40, "water", 80, 20, "damage", null));
        allMoves.put("lunar_fury", new Move("Lunar Fury", 0, "lunar", 100, 0, "passive", "Deals extra damage at night."));

        allMoves.put("invisibility", new Move("Invisibility", 0, "spirit", 100, 8, "evasion", "The creature vanishes, avoiding the next attack."));
        allMoves.put("heal", new Move("Heal", 0, "spirit", 80, 5, "heal_percentage", "The creature has healed for a small amount of HP!"));
        allMoves.put("venomous_touch", new Move("Venomous Touch", 10, "poison", 70, 5, "damage", null));
        allMoves.put("illusion", new Move("Illusion", 0, "spirit", 100, 15, "lower_accuracy_10", "A distracting illusion reduces the enemy's accuracy."));
        allMoves.put("evil_mode", new Move("Evil Mode", 0, "spirit", 100, 15, "special_effect", "The creature enters a strange, evil mode."));
        allMoves.put("cursed_strike", new Move("Cursed Strike", 0, "poison", 100, 0, "damage", null));

        allMoves.put("shapeshift", new Move("Shapeshift", 0, "dark", 100, 10, "boost_speed_5", "The creature changes form and gains a speed boost (5% in-battle)."));
        allMoves.put("flesh_rend", new Move("Flesh Rend", 25, "dark", 50, 6, "damage", null));
        allMoves.put("soul_devourer", new Move("Soul Devourer", 80, "dark", 60, 15, "damage", null));
        allMoves.put("night_stalker", new Move("Night Stalker", 0, "dark", 100, 0, "passive", "Gains Speed and Attack at night."));

        allMoves.put("forest_mirage", new Move("Forest Mirage", 0, "spirit", 100, 5, "lower_accuracy_5_percent", "A confusing mirage lowers the enemy's accuracy (5%)."));
        allMoves.put("heavy_hooves", new Move("Heavy Hooves", 40, "normal", 70, 6, "damage", null));
        allMoves.put("trickster's_whistle", new Move("Trickster's Whistle", 0, "normal", 100, 7, "lower_defense_5_percent", "A sharp whistle lowers the enemy's defense (5%)."));
        allMoves.put("eclipse_rampage", new Move("Eclipse Rampage", 75, "normal", 80, 15, "damage", null));

        allMoves.put("smoke_veil", new Move("Smoke Veil", 0, "forest", 100, 4, "lower_accuracy_10", "A thick veil of smoke lowers the enemy's accuracy (10%)."));
        allMoves.put("tree_slam", new Move("Tree Slam", 60, "forest", 70, 6, "damage", null));
        allMoves.put("root_grasp", new Move("Root Grasp", 30, "forest", 80, 7, "damage", null));
        allMoves.put("forest_wrath", new Move("Forest Wrath", 80, "forest", 70, 15, "damage", null));


        // --- TOWN 2 MOVES ---
        allMoves.put("whirling_gust", new Move("Whirling Gust", 60, "wind", 90, 10, "lower_accuracy_20_percent", "A gust reduces the enemy's accuracy by 20% (20% chance to land)."));
        allMoves.put("tempest_wing", new Move("Tempest Wing", 80, "wind", 85, 8, "boost_speed_15_percent_2_turns", "The creature gains a 15% speed boost."));
        allMoves.put("wind_barrier", new Move("Wind Barrier", 0, "wind", 100, 9, "def_buff_40_2_turns", "A shield reduces damage taken by 40%."));
        allMoves.put("hurricane_fury", new Move("Hurricane Fury", 3 * 75, "wind", 80, 5, "stun_10_per_hit_3_hits", null));

        allMoves.put("baga_ng_kulam", new Move("Baga ng Kulam", 55, "curse", 95, 10, "burn_25_2_turns", null));
        allMoves.put("bulong_ng_dilim", new Move("Bulong ng Dilim", 0, "curse", 100, 6, "lower_atk_def_20_percent_3_turns", "A curse reduces the enemy's Attack and Defense by 20%."));
        allMoves.put("usok_ng_alitaptap", new Move("Usok ng Alitaptap", 0, "curse", 100, 15, "def_buff_30_evasion_20_2_turns", "Creates a cloud, granting evasion and damage reduction."));
        allMoves.put("ritwal_ng_paghihiganti", new Move("Ritwal ng Paghihiganti", 3 * 75, "curse", 85, 5, "burn_silence_20_2_turns", null));

        allMoves.put("aqua_whip", new Move("Aqua Whip", 55, "water", 100, 10, "damage", null));
        allMoves.put("charm_song", new Move("Charm Song", 35, "spirit", 75, 5, "charm_35_1_turn", null));
        allMoves.put("healing_tide", new Move("Healing Tide", 0, "water", 100, 6, "heal_45_remove_1_debuff", "The creature has healed and a debuff was removed! (Heal: 45 HP)"));
        allMoves.put("tsunami_cry", new Move("Tsunami Cry", 95, "water", 80, 8, "knock_down_25_1_turn", null));

        allMoves.put("winged_separation", new Move("Winged Separation", 0, "dark", 100, 10, "evasion_30_60_3_turns", "Splits the body, gaining high evasion."));
        allMoves.put("heartpierce_screech", new Move("Heartpierce Screech", 100, "dark", 70, 5, "fear_1_5_seconds", null));
        allMoves.put("blood_drain", new Move("Blood Drain", 80, "dark", 85, 5, "lifesteal_50_double_if_low", null));
        allMoves.put("crimson_eclipse", new Move("Crimson Eclipse", 250, "dark", 60, 9, "transform_ultimate", null));


        // --- TOWN 3 MOVES ---
        allMoves.put("gravebind_roots", new Move("Gravebind Roots", 0, "control", 80, 5, "reduce_speed_50_percent_2_turns", "The creature's movement is restricted! Speed fell sharply (50% reduction)."));
        allMoves.put("cave_in_fury", new Move("Cave-In Fury", 50, "earth", 70, 9, "stagger_defense", null));
        allMoves.put("whispers_of_the_dead", new Move("Whispers of the Dead", 0, "psychic", 60, 10, "confusion_40_2_turns", null));
        allMoves.put("sacred_pact", new Move("Sacred Pact", 0, "buff", 100, 5, "heal_25_def_up_25_3_turns", "A sacred light heals for 25 HP and buffs Defense."));

        allMoves.put("whisper_drift", new Move("Whisper Drift", 0, "illusion", 80, 5, "accuracy_down_25_percent_3_turns", "The creature is shrouded in illusion! Accuracy fell by 25%."));
        allMoves.put("mire_grasp", new Move("Mire Grasp", 25, "water", 90, 7, "speed_down_30_percent", null));
        allMoves.put("echo", new Move("Echo", 0, "sound", 90, 6, "damage_30_percent_hp_acc_down", "Releases a powerful echo wave, dealing flat damage and reducing accuracy."));
        allMoves.put("croak_mimic", new Move("Croak Mimic", 0, "disrupt", 100, 8, "random_move_or_act_last", "The creature performs a confusing croak, potentially stunning the enemy."));

        allMoves.put("resonant_burst", new Move("Resonant Burst", 35, "sound", 80, 7, "aoe_disorient", null));
        allMoves.put("echo_maze", new Move("Echo Maze", 0, "puzzle_illusion", 100, 4, "miss_chance_50", null));
        allMoves.put("crystal_shard_slam", new Move("Crystal Shard Slam", 20, "physical", 85, 6, "hits_2_times", null));
        allMoves.put("soundless_zone", new Move("Soundless Zone", 0, "buff_shield", 100, 5, "sound_immune_shield", null));

        allMoves.put("gale_dive", new Move("Gale Dive", 25, "wind_physical", 90, 8, "hits_2_3_times", null));
        allMoves.put("moonlit_scales", new Move("Moonlit Scales", 0, "buff", 100, 5, "evasion_up_30_3_turns", null));
        allMoves.put("storm_herald", new Move("Storm Herald", 50, "lightning", 80, 8, "paralyze_25", null));
        allMoves.put("spirit_glide", new Move("Spirit Glide", 0, "movement", 100, 20, "priority_move", null));

        // Khaibalang's custom moves with flavor text
        allMoves.put("say_stop", new Move("Say Stop!", 0, "interrupt", 100, 10, "interrupt_skill", "Khaibalang snaps, \"Say stop!\""));
        allMoves.put("quote_of_the_day", new Move("Quote of the Day", 15, "psychological", 100, 9, "stun", "Khaibalang chants,\n\n\"Pain is temporary, but regret lasts forever.\""));
        allMoves.put("eyes_here_people", new Move("Eyes Here, People!", 0, "focus", 100, 12, "focus_lock", "Khaibalang claps sharply: \"Eyes here,\npeople!\""));
        allMoves.put("jabi", new Move("JABI", 0, "buff", 100, 5, "self_heal_atk_buff", "Khaibalang pulls out a JABI meal, takes a\nbite, and powers up!\n\n\"My favorite... now I’m serious.\""));
        allMoves.put("you_did_not_pass", new Move("YOU DID NOT PASS!", 80, "judgment", 100, 7, "percent_hp_damage", "Khaibalang raises a burning report card.\n\n\"YOU. DID. NOT. PASS!\""));


        // --- CREATURES ---
        // --- TOWN 1 CREATURES ---
        allCreatures.put("kapre", new Creature("Kapre", "forest", 7,
                Arrays.asList(allMoves.get("smoke_veil"), allMoves.get("tree_slam"), allMoves.get("root_grasp"), allMoves.get("forest_wrath")),
                Map.of("Smoke Veil", 5, "Tree Slam", 1, "Root Grasp", 10, "Forest Wrath", 20), 80, "500 years old", "Forests, dark woods", "Gentle giant, social but easily provoked", 75 + (7 - 1) * 10, 50, 50, 3, 5, 5));
        allCreatures.put("tikbalang", new Creature("Tikbalang", "Mythical Beast", 7,
                Arrays.asList(allMoves.get("forest_mirage"), allMoves.get("heavy_hooves"), allMoves.get("trickster's_whistle"), allMoves.get("eclipse_rampage")),
                Map.of("Forest Mirage", 5, "Heavy Hooves", 1, "Trickster's Whistle", 10, "Eclipse Rampage", 20), 200, "436 years old", "Deep forests, mountain trails", "Trickster, aggressive if provoked", 75 + (7 - 1) * 10, 50, 50, 3, 5, 5));
        allCreatures.put("duwende", new Creature("Duwende", "Elemental / Spirit", 7,
                Arrays.asList(allMoves.get("invisibility"), allMoves.get("heal"), allMoves.get("venomous_touch"), allMoves.get("illusion"), allMoves.get("evil_mode"), allMoves.get("cursed_strike")),
                Map.of("Invisibility", 1, "Heal", 1, "Venomous Touch", 5, "Illusion", 15, "Evil Mode", 20, "Cursed Strike", 20), 400, "120 years old", "Underground, near homes", "Mischievous, protective", 75 + (7 - 1) * 10, 50, 50, 3, 5, 5));
        allCreatures.put("aswang", new Creature("Aswang", "Shapeshifter / Dark Spirit", 3,
                Arrays.asList(allMoves.get("shapeshift"), allMoves.get("flesh_rend"), allMoves.get("soul_devourer"), allMoves.get("night_stalker")),
                Map.of("Shapeshift", 1, "Flesh Rend", 1, "Soul Devourer", 20, "Night Stalker", 1), 250, "300+ years (appears mid-20s)", "Deep forests and remote villages", "Predatory, cunning", 75 + (3 - 1) * 10, 50, 50, 3, 5, 5));
        allCreatures.put("bakunawa", new Creature("Bakunawa", "Legendary Sea Serpent", 3,
                Arrays.asList(allMoves.get("tail_whip"), allMoves.get("moon's_gaze"), allMoves.get("eclipse_devour"), allMoves.get("water_fangs"), allMoves.get("lunar_fury")),
                Map.of("Tail Whip", 1, "Moon's Gaze", 20, "Eclipse Devour", 25, "Water Fangs", 1, "Lunar Fury", 1), 200, "2000 years old", "Deepest oceans", "Auspicious, sometimes seen as a destructive force", 75 + (3 - 1) * 10, 50, 50, 3, 5, 5));

        // --- TOWN 2 CREATURES ---
        int town2_base_lvl = 9;
        int town2_base_hp = 75 + (town2_base_lvl - 1) * 10;
        int town2_potions = 5;
        int town2_scrolls = 5;
        int town2_herbs = 5;

        allCreatures.put("amihan", new Creature("Amihan", "wind", town2_base_lvl,
                Arrays.asList(allMoves.get("whirling_gust"), allMoves.get("tempest_wing"), allMoves.get("wind_barrier"), allMoves.get("hurricane_fury")),
                Map.of("Whirling Gust", 1, "Tempest Wing", 1, "Wind Barrier", 10, "Hurricane Fury", 15), 95,
                "Ancient", "Skies, Mountain Peaks", "Proud, Swift", town2_base_hp + 400, 65, 45, town2_potions, town2_scrolls, town2_herbs));
        allCreatures.put("mangkukulam", new Creature("Mangkukulam", "curse", town2_base_lvl,
                Arrays.asList(allMoves.get("baga_ng_kulam"), allMoves.get("bulong_ng_dilim"), allMoves.get("usok_ng_alitaptap"), allMoves.get("ritwal_ng_paghihiganti")),
                Map.of("Baga ng Kulam", 1, "Bulong ng Dilim", 5, "Usok ng Alitaptap", 1, "Ritwal ng Paghihiganti", 15), 70,
                "Old", "Remote Villages, Dark Spots", "Vengeful, Calculating", town2_base_hp + 380, 75, 50, town2_potions, town2_scrolls, town2_herbs));
        allCreatures.put("sirena", new Creature("Sirena", "water", town2_base_lvl,
                Arrays.asList(allMoves.get("aqua_whip"), allMoves.get("charm_song"), allMoves.get("healing_tide"), allMoves.get("tsunami_cry")),
                Map.of("Aqua Whip", 1, "Charm Song", 1, "Healing Tide", 5, "Tsunami Cry", 10), 85,
                "Eternal Youth", "Ocean, Rivers", "Ethereal, Defensive", town2_base_hp + 250, 75, 90, town2_potions, town2_scrolls, town2_herbs));
        allCreatures.put("manananggal", new Creature("Manananggal", "dark", town2_base_lvl,
                Arrays.asList(allMoves.get("winged_separation"), allMoves.get("heartpierce_screech"), allMoves.get("blood_drain"), allMoves.get("crimson_eclipse")),
                Map.of("Winged Separation", 1, "Heartpierce Screech", 1, "Blood Drain", 10, "Crimson Eclipse", 15), 60,
                "Varies", "Night Skies, Jungles", "Bloodthirsty, Swift", town2_base_hp + 120, 90, 50, town2_potions, town2_scrolls, town2_herbs));

        // --- TOWN 3 CREATURES ---
        int town3_base_lvl = 15;
        int town3_base_hp = 75 + (town3_base_lvl - 1) * 10;
        int town3_potions = 8;
        int town3_scrolls = 8;
        int town3_herbs = 8;

        allCreatures.put("talabugtas_warden", new Creature("Talabugta's Warden", "earth", town3_base_lvl,
                Arrays.asList(allMoves.get("gravebind_roots"), allMoves.get("cave_in_fury"), allMoves.get("whispers_of_the_dead"), allMoves.get("sacred_pact")),
                Map.of("Gravebind Roots", 1, "Cave-In Fury", 1, "Whispers of the Dead", 15, "Sacred Pact", 10), 30,
                "Ancient", "Kitanglad Mountain, Paiyak Cave", "Guardian, defensive", town3_base_hp + 200, 60, 100, town3_potions, town3_scrolls, town3_herbs));
        allCreatures.put("kulaman_marsh_shade", new Creature("Kulaman Marsh Shade", "swamp", town3_base_lvl,
                Arrays.asList(allMoves.get("whisper_drift"), allMoves.get("mire_grasp"), allMoves.get("echo"), allMoves.get("croak_mimic")),
                Map.of("Whisper Drift", 1, "Mire Grasp", 5, "Echo", 10, "Croak Mimic", 15), 95,
                "Ageless", "Mangima Fen", "Lurer, prankster", town3_base_hp - 50, 70, 40, town3_potions, town3_scrolls, town3_herbs));
        allCreatures.put("palaopao_echoer", new Creature("Palaopao Echoer", "rock", town3_base_lvl,
                Arrays.asList(allMoves.get("resonant_burst"), allMoves.get("echo_maze"), allMoves.get("crystal_shard_slam"), allMoves.get("soundless_zone")),
                Map.of("Resonant Burst", 5, "Echo Maze", 1, "Crystal Shard Slam", 1, "Soundless Zone", 10), 60,
                "Ancient", "Paiyak Cave", "Guardian, territorial", town3_base_hp + 100, 65, 80, town3_potions, town3_scrolls, town3_herbs));
        allCreatures.put("higaonon_sky_serpent", new Creature("Higaonon Sky Serpent", "wind", town3_base_lvl,
                Arrays.asList(allMoves.get("gale_dive"), allMoves.get("moonlit_scales"), allMoves.get("storm_herald"), allMoves.get("spirit_glide")),
                Map.of("Gale Dive", 1, "Moonlit Scales", 5, "Storm Herald", 1, "Spirit Glide", 10), 110,
                "Ancient", "Kitanglad forest canopy", "Noble, omen of change", town3_base_hp, 85, 60, town3_potions, town3_scrolls, town3_herbs));

        // --- KHAIBALANG (BOSS) CREATURE ---
        Creature khaibalang = new Creature("Khaibalang", "Mythical Beast/Dark", 50,
                Arrays.asList(allMoves.get("say_stop"), allMoves.get("quote_of_the_day"), allMoves.get("eyes_here_people"), allMoves.get("jabi"), allMoves.get("you_did_not_pass")),
                Map.of("Say Stop!", 1, "Quote of the Day", 1, "Eyes Here, People!", 1, "JABI", 1, "YOU DID NOT PASS!", 1), 90, "Ancient", "Unknown", "Malevolent", 1500, 190, 220, 3, 99, 99);
        khaibalang.megaPotions = 2;
        allCreatures.put("khaibalang", khaibalang);


        // --- LOCATIONS ---
        allLocations.put("home", new Location("You are in your small, cozy home. It's a safe place to rest and prepare for your journey.\n",
                Map.of("north", "town_square"), "heal"));

        // Corrected description for Town Square
        allLocations.put("town_square", new Location("You stand in the town square. A large statue of a legendary mythical creature stands in the center. To the north is a dense forest, to the south is your home, to the east is a small shop, and to the west is a grassy field.",
                Map.of("north", "forest_path", "south", "home", "east", "shop", "west", "grassy_field"), null));

        allLocations.put("grassy_field", new Location("A wide-open grassy field. The sound of chirping insects fills the air. To the north is a lake, to the east is the forest path, to the south is a shop, and to the west is the town square.",
                Map.of("north", "lake", "east", "forest_path", "south", "shop", "west", "town_square"), null));
        allLocations.put("forest_path", new Location("The path is covered in moss, and the trees are thick, casting long shadows. There's a dark woods to the west, a thick woods to the north, and the town square is to the south.",
                Map.of("south", "town_square", "east", "grassy_field", "west", "dark_woods", "north", "woods"), null));
        allLocations.put("dark_woods", new Location("The trees here are twisted and gnarled, and the sunlight barely penetrates the canopy. An eerie silence hangs in the air.",
                Map.of("east", "forest_path"), null));
        allLocations.put("woods", new Location("You have entered a dense woods. The trees are tall and the air is fresh. To the south is the forest path, and a serene lake is to the east. A dark cave is to the west.",
                Map.of("south", "forest_path", "east", "lake", "west", "cave"), null));
        allLocations.put("lake", new Location("A peaceful lake reflects the sky above. The water is clear and the sound of birds is calming. To the west is the woods, to the south is a grassy field, and a magical path to the east leads to the Fairy Land.",
                Map.of("west", "woods", "south", "grassy_field", "east", "fairy_land"), null));
        allLocations.put("shop", new Location("You enter Jesse's shop, Jesse is offering you some wierd stuff, Look at the stuff im offering",
                Map.of("west", "town_square", "north", "grassy_field"), "shop_1_event"));
        allLocations.put("fairy_land", new Location("You have entered the mystical Fairy Land. Strange creatures flitter between glowing mushrooms. To the west is the Lake, and an ominous path to the south leads to the first Albularyo.",
                Map.of("west", "lake", "south", "the_first_albularyo"), null));
        allLocations.put("the_first_albularyo", new Location("You stand before the first Albularyo. He waits patiently, ready for battle. The path to the north leads back to the Fairy Land, and a path to the east leads to the Next Town.",
                Map.of("north", "fairy_land", "east", "town_2_entrance"), null));
        allLocations.put("cave", new Location("You have entered a dark cave. The air is damp and cold. You see an old man sitting by a fire. The path back to the woods is to the east.",
                Map.of("east", "woods"), "grandpa_friend"));

        // --- LOCATIONS (Town 2) ---
        allLocations.put("town_2_entrance", new Location("You stand at the entrance to Town 2. To the west is the path back to the First Albularyo. To the north is the center of town. To the east is the path to Lawa.",
                Map.of("west", "the_first_albularyo", "north", "town_2_center", "east", "lawa"), null));
        allLocations.put("town_2_center", new Location("The heart of Town 2. It's a bustling market surrounded by old stone buildings. The path to the south is the town entrance. To the north is a path to your friend's house, and to the east is a dark forest. A path to a mysterious well is to the west.",
                Map.of("south", "town_2_entrance", "north", "path_to_danielle", "east", "dark_forest_2", "west", "magic_well"), null));
        allLocations.put("path_to_danielle", new Location("You are on a small, quiet street leading north. You can see Danielle's house.",
                Map.of("south", "town_2_center", "north", "danielle_house"), null));
        allLocations.put("danielle_house", new Location("You are at the house of your best friend, Danielle. A sign reads: 'Come on in!'",
                Map.of("south", "path_to_danielle"), "heal"));
        allLocations.put("shop_2", new Location("Mary's Shop 2. She has new, powerful items for sale.",
                Map.of("west", "dark_forest_2"), "shop_2_event"));
        allLocations.put("dark_forest_2", new Location("A dense, dark forest. The air is heavy and the path is overgrown. You feel stronger creatures lurking here.",
                Map.of("west", "town_2_center", "east", "shop_2"), null));
        allLocations.put("magic_well", new Location("The Magic Well shimmers before you, nestled in a small grotto.",
                Map.of("east", "town_2_center"), "magic_well_event"));
        allLocations.put("lawa", new Location("A serene pond area just outside of town. To the west is the town entrance and to the south is a swampy area.",
                Map.of("west", "town_2_entrance", "south", "latian"), null));
        allLocations.put("latian", new Location("A damp, marshy area. The air smells of mud and sulfur. The path to the north leads to a pond, and a path to the south leads to a confrontation.",
                Map.of("north", "lawa", "south", "albularyo_2"), null));
        allLocations.put("albularyo_2", new Location("The domain of the Second Albularyo. He is waiting.",
                Map.of("north", "latian", "east", "road_to_manolo_fortich"), null));

        // --- LOCATIONS (Town 3) ---
        allLocations.put("road_to_manolo_fortich", new Location("The long, winding road to Manolo Fortich stretches ahead. You can see the town in the distance.",
                Map.of("west", "albularyo_2", "east", "manolo_fortich_entrance"), null));
        allLocations.put("manolo_fortich_entrance", new Location("You stand at the entrance to the town of Manolo Fortich. The air here feels heavy with a strange energy.",
                Map.of("west", "road_to_manolo_fortich", "north", "manolo_fortich_town"), null));
        allLocations.put("manolo_fortich_town", new Location("The town square of Manolo Fortich. It's a bustling hub with a few shops and paths leading out.",
                Map.of("south", "manolo_fortich_entrance", "north", "kitanglad_mountain_range", "east", "paiyak_cave", "west", "pekson_shop"), null));
        allLocations.put("pekson_shop", new Location("You enter Pekson's shop. A large, gruff-looking man greets you.",
                Map.of("east", "manolo_fortich_town"), "shop_3_event"));
        allLocations.put("kitanglad_mountain_range", new Location("You are in the Kitanglad Mountain Range. The air is thin and cold.",
                Map.of("south", "manolo_fortich_town", "west", "dahilayan_forest", "east", "maurin_house"), null)); // MODIFIED EXIT
        allLocations.put("dahilayan_forest", new Location("The Dahilayan Forest is dense and full of ancient trees.",
                Map.of("east", "kitanglad_mountain_range"), null));
        allLocations.put("maurin_house", new Location("A small, welcoming house nestled in the mountains. You see a familiar face.",
                Map.of("west", "kitanglad_mountain_range"), "heal")); // NEW LOCATION
        allLocations.put("paiyak_cave", new Location("You are at the mouth of Paiyak Cave. A dark, winding path leads into the mountain.",
                Map.of("west", "manolo_fortich_town", "south", "mangima_fen"), null));
        allLocations.put("mangima_fen", new Location("The Mangima Fen is a murky, swampy area. The path is difficult to navigate.",
                Map.of("north", "paiyak_cave", "east", "albularyo_3"), null));
        allLocations.put("albularyo_3", new Location("The final Albularyo awaits you here. Prepare for the ultimate battle.",
                Map.of("west", "mangima_fen"), null));

        // --- TYPE EFFECTIVENESS ---
        typeEffectiveness.put("water", createMap("dark", 1.0, "normal", 1.0, "forest", 2.0, "spirit", 1.0, "wind", 1.0, "curse", 1.0, "earth", 1.0, "swamp", 0.5, "rock", 1.0, "lightning", 1.0, "psychic", 1.0));
        typeEffectiveness.put("lunar", createMap("dark", 2.0, "normal", 1.0, "forest", 1.0, "spirit", 1.0, "wind", 1.0, "curse", 1.0, "earth", 1.0, "swamp", 1.0, "rock", 1.0, "lightning", 1.0, "psychic", 1.0));
        typeEffectiveness.put("spirit", createMap("dark", 0.5, "normal", 1.0, "forest", 1.0, "water", 1.0, "wind", 1.0, "curse", 1.0, "earth", 1.0, "swamp", 1.0, "rock", 1.0, "lightning", 1.0, "psychic", 1.0));
        typeEffectiveness.put("poison", createMap("dark", 1.0, "normal", 1.0, "forest", 2.0, "water", 1.0, "wind", 1.0, "curse", 1.0, "earth", 1.0, "swamp", 1.0, "rock", 1.0, "lightning", 1.0, "psychic", 1.0));
        typeEffectiveness.put("dark", createMap("spirit", 2.0, "normal", 1.0, "forest", 1.0, "water", 1.0, "wind", 1.0, "curse", 1.0, "earth", 1.0, "swamp", 1.0, "rock", 1.0, "lightning", 1.0, "psychic", 1.0));
        typeEffectiveness.put("normal", createMap("dark", 1.0, "spirit", 1.0, "forest", 1.0, "water", 1.0, "wind", 1.0, "curse", 1.0, "earth", 1.0, "swamp", 1.0, "rock", 1.0, "lightning", 1.0, "psychic", 1.0));
        typeEffectiveness.put("forest", createMap("water", 0.5, "dark", 1.0, "spirit", 1.0, "normal", 1.0, "wind", 1.0, "curse", 1.0, "earth", 1.0, "swamp", 1.0, "rock", 1.0, "lightning", 1.0, "psychic", 1.0));
        typeEffectiveness.put("wind", createMap("forest", 2.0, "water", 0.5, "dark", 1.0, "curse", 1.0, "earth", 0.5, "swamp", 1.0, "rock", 1.0, "lightning", 1.0, "psychic", 1.0));
        typeEffectiveness.put("curse", createMap("spirit", 2.0, "dark", 1.0, "water", 1.0, "wind", 1.0, "earth", 1.0, "swamp", 1.0, "rock", 1.0, "lightning", 1.0, "psychic", 1.0));
        typeEffectiveness.put("earth", createMap("wind", 2.0, "water", 1.0, "forest", 1.0, "swamp", 1.5, "rock", 0.5, "lightning", 0.5));
        typeEffectiveness.put("swamp", createMap("earth", 1.5, "water", 1.0, "wind", 0.5));
        typeEffectiveness.put("rock", createMap("wind", 1.5, "normal", 1.0, "earth", 0.5, "water", 0.5));
        typeEffectiveness.put("lightning", createMap("water", 2.0, "wind", 1.5, "earth", 0.5, "rock", 1.5));
        typeEffectiveness.put("psychic", createMap("dark", 0.5, "normal", 1.0, "spirit", 1.0));


        // --- LOCATION ENCOUNTERS ---
        // Town 1
        locationEncounters.put("lake", new String[]{"bakunawa"});
        locationEncounters.put("grassy_field", new String[]{"duwende", "tikbalang"});
        locationEncounters.put("dark_woods", new String[]{"kapre", "tikbalang", "aswang"});
        locationEncounters.put("woods", new String[]{"duwende", "tikbalang", "kapre"});
        locationEncounters.put("forest_path", new String[]{"duwende"});
        locationEncounters.put("fairy_land", new String[]{"duwende"});
        locationEncounters.put("cave", new String[]{"duwende", "aswang"});

        // Town 2
        locationEncounters.put("town_2_center", new String[]{"sirena", "amihan"});
        locationEncounters.put("path_to_danielle", new String[]{"sirena"});
        locationEncounters.put("lawa", new String[]{"sirena", "amihan"});
        locationEncounters.put("dark_forest_2", new String[]{"mangkukulam", "manananggal"});
        locationEncounters.put("latian", new String[]{"sirena", "mangkukulam", "amihan"});
        locationEncounters.put("magic_well", new String[]{"mangkukulam"});

        // Town 3 Encounters (Manolo Fortich)
        locationEncounters.put("manolo_fortich_town", new String[]{"talabugtas_warden", "palaopao_echoer"});
        locationEncounters.put("kitanglad_mountain_range", new String[]{"higaonon_sky_serpent", "talabugtas_warden"});
        locationEncounters.put("dahilayan_forest", new String[]{"talabugtas_warden", "higaonon_sky_serpent"});
        locationEncounters.put("paiyak_cave", new String[]{"palaopao_echoer", "kulaman_marsh_shade"});
        locationEncounters.put("mangima_fen", new String[]{"kulaman_marsh_shade", "palaopao_echoer"});
    }

    private static Map<String, Double> createMap(Object... keyValues) {
        Map<String, Double> map = new HashMap<>();
        for (int i = 0; i < keyValues.length; i += 2) {
            map.put((String) keyValues[i], (Double) keyValues[i + 1]);
        }
        return map;
    }
}