import java.util.*;
import java.util.stream.Collectors;

public class GameFlowManager {

    public static void enterName() {
        // --- 1. ENTER NAME ---
        System.out.println("What is your name, adventurer?");
        do {
            System.out.print("> ");
            // FIX: Directly use scanner.nextLine() to preserve capitalization.
            GameStatus.playerName = TextAdventureGame.scanner.nextLine().trim();

            if (GameStatus.playerName.isEmpty()) {
                System.out.println("Please enter a valid name to continue.");
            }
        } while (GameStatus.playerName.isEmpty());
        // FIX: The welcome message uses the correctly capitalized name.
        System.out.println("Welcome, " + GameStatus.playerName + "!\n");

        // --- 2. ENTER GENDER (UPDATED) ---
        System.out.println("Are you Male or Female?");
        while (true) {
            System.out.print("> ");
            String genderChoice = TextAdventureGame.waitForInput().trim().toLowerCase();
            if (genderChoice.equals("male") || genderChoice.equals("m")) {
                GameStatus.playerGender = "Male";
                break;
            } else if (genderChoice.equals("female") || genderChoice.equals("f")) {
                GameStatus.playerGender = "Female";
                break;
            } else {
                System.out.println("Invalid choice. Please type 'Male' or 'Female'.");
            }
        }

        // --- 3. ENTER AGE (UPDATED VALIDATION) ---
        System.out.println("\nWhat is your age?");
        while (true) {
            System.out.print("> ");
            try {
                String ageInput = TextAdventureGame.waitForInput().trim();
                GameStatus.playerAge = Integer.parseInt(ageInput);

                // NEW: CHECK FOR MINIMUM AGE OF 18
                if (GameStatus.playerAge >= 18) {
                    break;
                } else {
                    System.out.println("As a college student, your age must be 18 or older. Please enter a valid age.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a numerical age.");
            }
        }
        // FINAL FIX: Corrected format and ensures capitalized name is used.
        System.out.println("Starting the adventure, " + GameStatus.playerName + " " + GameStatus.playerGender + " of " + GameStatus.playerAge + "...\n");
    }

    public static void startNewGame() {
        // Reset global item counts at the start of a new game
        GameStatus.playerPotions = 3;
        GameStatus.playerScrolls = 5;
        GameStatus.playerHerbs = 5;
        GameStatus.playerMegaPotions = 0;
        GameStatus.playerGold = 300;
        GameStatus.playerTeam.clear();

        System.out.println("Choose your starter Creature:");
        System.out.println("1. Kapre");
        System.out.println("2. Tikbalang");
        System.out.println("3. Duwende");

        while (true) {
            System.out.print("> ");
            String choice = TextAdventureGame.waitForInput().trim().toLowerCase();
            switch (choice) {
                case "1":
                case "kapre":
                    chooseCreature("kapre");
                    return;
                case "2":
                case "tikbalang":
                    chooseCreature("tikbalang");
                    return;
                case "3":
                case "duwende":
                    chooseCreature("duwende");
                    return;
                default:
                    System.out.println("Invalid choice. Please choose again.");
                    break;
            }
        }
    }

    public static void chooseCreature(String choice) {
        Creature starter = new Creature(GameData.allCreatures.get(choice));
        GameStatus.playerTeam.add(starter);
        GameStatus.playerActiveCreature = starter;
        GameStatus.playerLocation = "home";
        System.out.println("You chose " + GameStatus.playerActiveCreature.name + "!");
        explore();
    }

    public static void explore() {
        GameStatus.gamePhase = "explore";
        while(GameStatus.isPlaying){

            if (GameStatus.playerLocation.equals("town_2_entrance") && !GameStatus.enteredTown2Monologue && GameStatus.firstAlbularyoDefeated) {
                if (MonologueManager.printTown2Monologue()) {
                    GameStatus.enteredTown2Monologue = true;
                    GameStatus.playerLocation = "town_2_center";
                } else {
                    System.out.println("You hesitate, staying at the entrance for now.");
                }
                continue;
            }

            if (GameStatus.playerLocation.equals("road_to_manolo_fortich") && !GameStatus.enteredTown3Monologue && GameStatus.secondAlbularyoDefeated) {
                MonologueManager.printTown3Monologue();
                GameStatus.enteredTown3Monologue = true;
                GameStatus.playerLocation = "manolo_fortich_entrance";
                continue;
            }

            // --- TOWN INDICATOR LOGIC ---
            System.out.println("\n--- " + GameStatus.playerName + "'s Adventure ---");

            String currentTown = getCurrentTown();
            System.out.println("---- " + currentTown + " -----");
            // -------------------------------------

            System.out.println("It is currently " + GameStatus.timeOfDay + ".");
            System.out.println(GameData.allLocations.get(GameStatus.playerLocation).description);

            if (GameStatus.playerLocation.equals("the_first_albularyo") && !GameStatus.firstAlbularyoDefeated) {
                handleAlbularyoLocation(1);
                if (!GameStatus.isPlaying) return;
            } else if (GameStatus.playerLocation.equals("albularyo_2") && !GameStatus.secondAlbularyoDefeated) {
                handleAlbularyoLocation(2);
                if (!GameStatus.isPlaying) return;
            } else if (GameStatus.playerLocation.equals("albularyo_3") && !GameStatus.thirdAlbularyoDefeated){
                handleAlbularyoLocation(3);
                if (!GameStatus.isPlaying) return;
            }


            if (GameStatus.currentQuestIndex > 0 && GameStatus.currentQuestIndex < 5) {
                ProgressionManager.displayCurrentQuestStatus();
            }

            if (GameData.allLocations.get(GameStatus.playerLocation).event != null) {
                handleLocationEvent(GameData.allLocations.get(GameStatus.playerLocation).event);
                if (!GameStatus.isPlaying) return;
            }

            System.out.println("What will you do? (north/south/east/west, 'status', 'bag', 'release' or 'quit')");
            System.out.print("> ");
            String action = TextAdventureGame.waitForInput().trim().toLowerCase();

            if (action.equals("peksonmaster153")) {
                ProgressionManager.activateAdminMode();
                continue;
            }
            if (action.equals("skip town 1") && GameStatus.isSageModeActive) {
                ProgressionManager.skipTown1();
                continue;
            }
            if (action.equals("skip town 2") && GameStatus.isSageModeActive) {
                ProgressionManager.skipTown2();
                continue;
            }
            if (action.equals("skip albularyo 3") && GameStatus.isSageModeActive) {
                ProgressionManager.skipFinalAlbularyo();
                continue;
            }
            if (action.equals("skip khaibalang") && GameStatus.isSageModeActive) {
                ProgressionManager.skipKhaibalang();
                continue;
            }
            if (GameData.allLocations.get(GameStatus.playerLocation).exits.containsKey(action)) {
                travel(action);
            } else if (action.equals("status")) {
                showStatus();
            } else if (action.equals("bag")) {
                InventoryManager.showBagExplore();
            } else if (action.equals("release")) {
                InventoryManager.releaseCreature(true);
            } else if (action.equals("quit")) {
                System.out.println("See you next time!");
                GameStatus.isPlaying = false;
            } else {
                System.out.println("Invalid command. Please try again.");
            }
        }
    }

    private static void handleAlbularyoLocation(int albularyoNumber) {
        if (albularyoNumber == 1) {
            if (!GameStatus.firstAlbularyoDefeated) {
                System.out.println(GameStatus.playerName + ":"); // CORRECT: Player indicator added here
                System.out.println("The first Albularyo stands before you. \"You have come for the Anting-Anting... Very well, prove your strength!\"");
                BattleCore.startAlbularyoBattle(1);
            } else {
                System.out.println("yes you have defetead me and won but you won survive the next town and you'll never find your grandpa");
                GameData.allLocations.get("the_first_albularyo").exits.put("east", "town_2_entrance");
            }
        } else if (albularyoNumber == 2) {
            if (!GameStatus.secondAlbularyoDefeated) {
                System.out.println(GameStatus.playerName + ":"); // CORRECT: Player indicator added here
                System.out.println("The second Albularyo sneers. \"Another weakling seeking power. I'll make sure you join your creatures in the darkness!\"");
                BattleCore.startAlbularyoBattle(2);
            } else {
                System.out.println("The second Albularyo's domain is quiet. You have already claimed the Anting-Anting here.");
            }
        } else if (albularyoNumber == 3) {
            if (!GameStatus.thirdAlbularyoDefeated) {
                System.out.println(GameStatus.playerName + ":"); // CORRECT: Player indicator added here
                System.out.println("The final Albularyo rises before you. \"So, you have collected a few Anting-Antings. But your journey ends here!\"");
                BattleCore.startAlbularyoBattle(3);
            } else {
                System.out.println("You have already defeated the final Albularyo.");
            }
        }
    }

    public static void showStatus() {
        System.out.println("\n--- " + GameStatus.playerName + "'s CREATURE STATUS ---");
        System.out.println("Gender: " + GameStatus.playerGender + " | Age: " + GameStatus.playerAge);
        System.out.println("CREATURES: " + GameStatus.playerTeam.size() + "/" + GameStatus.MAX_TEAM_SIZE);
        System.out.println("Anting-Anting: " + GameStatus.antingAntingCount + "/3");
        System.out.println("Gold: " + GameStatus.playerGold);
        System.out.println("Inventory: Lunas (" + GameStatus.playerPotions + ") | Mega Lunas (" + GameStatus.playerMegaPotions + ") | Scrolls (" + GameStatus.playerScrolls + ") | Herbs (" + GameStatus.playerHerbs + ")");


        for (int i = 0; i < GameStatus.playerTeam.size(); i++) {
            Creature creature = GameStatus.playerTeam.get(i);
            System.out.printf("%d. Name: %s (Lvl. %d, Type: %s)\n", (i + 1), creature.name, creature.level, creature.type);
            System.out.printf("   HP: %.0f/%.0f | XP: %d/%d\n", creature.hp, creature.maxHp, creature.xp, creature.xpToNextLevel);
            System.out.println("--------------------");
        }

        System.out.println("\nEnter the creature's name (or number) for full details, or 'back' to return to exploration.");
        System.out.print("> ");
        String choice = TextAdventureGame.waitForInput().trim().toLowerCase();

        if (choice.equals("back")) {
            return;
        }

        Creature selectedCreature = null;
        try {
            int index = Integer.parseInt(choice) - 1;
            if (index >= 0 && index < GameStatus.playerTeam.size()) {
                selectedCreature = GameStatus.playerTeam.get(index);
            }
        } catch (NumberFormatException e) {
            for (Creature creature : GameStatus.playerTeam) {
                if (creature.name.toLowerCase().equals(choice)) {
                    selectedCreature = creature;
                    break;
                }
            }
        }

        if (selectedCreature != null) {
            showCreatureDetails(selectedCreature);
        } else {
            System.out.println("Invalid creature selection. Returning to the main status menu.");
            showStatus();
        }
    }

    public static void showCreatureDetails(Creature creature) {
        System.out.println("\n*** " + creature.name.toUpperCase() + " - FULL STATUS ***");
        System.out.println("Level: " + creature.level + " | Type: " + creature.type);
        System.out.printf("HP: %.0f/%.0f | XP: %d/%d\n", creature.hp, creature.maxHp, creature.xp, creature.xpToNextLevel);
        System.out.println("Attack: " + creature.attack + " | Defense: " + creature.defense);
        System.out.printf("Speed: %d (Base: %d) | Accuracy: %.0f%%\n", creature.getCurrentSpd(), creature.baseSpd, creature.getCurrentAccuracy() * 100);
        System.out.println("------------------------------------------");
        System.out.println("Lore: " + creature.age + " old, lives in " + creature.habitat + ". Personality: " + creature.personality);
        String activeDebuffs = (creature.speedReductionPercentage > 0) ? String.format("Speed -%.0f%%", creature.speedReductionPercentage * 100) : "None";
        if (creature.accuracyReductionPercentage > 0) activeDebuffs += (activeDebuffs.equals("None") ? "" : ", ") + String.format("Accuracy -%.0f%%", creature.accuracyReductionPercentage * 100);
        if (creature.defenseReductionPercentage > 0) activeDebuffs += (activeDebuffs.equals("None") ? "" : ", ") + String.format("Defense -%.0f%%", creature.defenseReductionPercentage * 100);
        if (activeDebuffs.isEmpty() || activeDebuffs.startsWith(",")) activeDebuffs = "None";
        System.out.println("Active Debuffs: " + activeDebuffs);

        System.out.println("\nMOVES (Potential and Learned):");
        for (int i = 0; i < creature.moves.size(); i++) {
            Move move = creature.moves.get(i);
            int requiredLevel = creature.skillsByLevel.getOrDefault(move.name, Integer.MAX_VALUE);
            String readyStatus = (creature.level >= requiredLevel) ? " (READY)" : "";
            System.out.printf("%d. %s (Lvl. %d Req) [PP: %d/%d]%s\n", (i + 1), move.name, requiredLevel, move.pp, move.maxPp, readyStatus);
        }

        System.out.println("\nEnter the move's number for description, or 'back' to creature status.");
        System.out.print("> ");
        String moveChoice = TextAdventureGame.waitForInput().trim().toLowerCase();

        if (moveChoice.equals("back")) {
            showStatus();
            return;
        }

        try {
            int moveIndex = Integer.parseInt(moveChoice) - 1;
            if (moveIndex >= 0 && moveIndex < creature.moves.size()) {
                Move selectedMove = creature.moves.get(moveIndex);
                showMoveDescription(selectedMove);
                showCreatureDetails(creature);
            } else {
                System.out.println("Invalid move number.");
                showCreatureDetails(creature);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
            showCreatureDetails(creature);
        }
    }

    public static void showMoveDescription(Move move) {
        System.out.println("\n--- MOVE DETAILS: " + move.name.toUpperCase() + " ---");
        System.out.println("Type: " + move.type + " | Damage: " + move.damage + " | Hit Chance: " + move.hitChance + "%");
        System.out.println("Effect: " + move.effect);
        System.out.print("Description: ");
        if (move.flavorText != null) {
            System.out.println(move.flavorText);
        } else if (move.damage > 0) {
            System.out.println("A direct attack dealing " + move.damage + " base damage.");
        } else {
            System.out.println("A special non-damaging move with the effect: " + move.effect + ".");
        }
        System.out.println("------------------------------------------");
        System.out.println("Press Enter to continue...");
        TextAdventureGame.waitForInput();
    }

    public static void handleLocationEvent(String event) {
        // Renamed/Refactored from original to ensure correct reference to GameStatus and InventoryManager
        if (event.equals("heal")) {
            System.out.println(GameStatus.playerName + ":"); // CORRECT: Player indicator added here
            System.out.println("--- Healing Location ---");
            if (GameStatus.playerLocation.equals("danielle_house")) {
                System.out.println("Your best friend Danielle welcomes you! She heals your creatures.");
            } else if (GameStatus.playerLocation.equals("pekson_shop")) {
                System.out.println("Pekson offers to heal your creatures for a small fee of 20 Gold.");
                System.out.println("Would you like to heal your creatures? (y/n)");
                System.out.print("> ");
                String choice = TextAdventureGame.waitForInput().toLowerCase();
                if (choice.equals("y") || choice.equals("yes")) {
                    if (GameStatus.playerGold >= 20) {
                        GameStatus.playerGold -= 20;
                        System.out.println("Pekson heals your creatures. They feel refreshed!");
                        InventoryManager.healAllCreatures();
                        return;
                    } else {
                        System.out.println("You don't have enough gold! Pekson sighs, 'Come back when you have enough.'");
                    }
                    return;
                } else {
                    System.out.println("You decline Pekson's offer.");
                    return;
                }
            } else if (GameStatus.playerLocation.equals("maurin_house")) {
                System.out.println("Maurin welcomes you in! He happily heals your creatures and sends you off with a smile.");
                InventoryManager.healAllCreatures();
                return;
            } else {
                System.out.println("Your creatures are being healed...");
                InventoryManager.healAllCreatures();
            }

        } else if (event.equals("shop_1_event") || event.equals("shop_2_event") || event.equals("shop_3_event")) {
            System.out.println(GameStatus.playerName + ":"); // CORRECT: Player indicator added here
            InventoryManager.handleShopEvent(GameStatus.playerLocation);
        } else if (event.equals("grandpa_friend")) {
            System.out.println(GameStatus.playerName + ":"); // CORRECT: Player indicator added here
            if (GameStatus.playerActiveCreature.level < 20) {
                System.out.println("The old man looks at your creature. \"I see your is still to weak.\"");
            } else {
                System.out.println("The old man smiles. \"I see youve grown strong i think you are ready to face the new albularyo who has taken your grandpas place.\"");
            }
        } else if (event.equals("magic_well_event")) {
            System.out.println(GameStatus.playerName + ":"); // CORRECT: Player indicator added here
            handleMagicWellEvent();
        }
    }

    public static void handleMagicWellEvent() {
        System.out.println("The Magic Well shimmers before you. Tossing a gold coin might grant you a random item.");
        System.out.println("Would you like to toss 1 Gold into the well? (y/n)");
        System.out.print("> ");

        String choice = TextAdventureGame.waitForInput().toLowerCase();
        if (choice.equals("y") || choice.equals("yes")) {
            if (GameStatus.playerGold >= 1) {
                GameStatus.playerGold--;
                System.out.println("You toss 1 Gold into the well...");

                String[] items = {"scroll", "herbal", "lunas", "mega_lunas"};
                String rewardedItem = items[TextAdventureGame.random.nextInt(items.length)];

                if (rewardedItem.equals("scroll")) {
                    GameStatus.playerScrolls++;
                    System.out.println("A Scroll floats up from the well! You gained 1 Scroll.");
                } else if (rewardedItem.equals("herbal")) {
                    GameStatus.playerHerbs++;
                    System.out.println("A bundle of Herbs floats up! You gained 1 Herbal.");
                } else if (rewardedItem.equals("lunas")) {
                    GameStatus.playerPotions++;
                    System.out.println("A bottle of Lunas floats up! You gained 1 Lunas.");
                } else if (rewardedItem.equals("mega_lunas")) {
                    GameStatus.playerMegaPotions++;
                    System.out.println("A shimmering Mega Lunas floats up! You gained 1 Mega Lunas!");
                }
            } else {
                System.out.println("You don't have enough gold to toss into the well.");
            }
        } else {
            System.out.println("You back away from the well.");
        }
    }

    public static void travel(String direction) {
        Map<String, String> exits = GameData.allLocations.get(GameStatus.playerLocation).exits;
        String nextLocation = exits.get(direction);

        // Location sets from GameStatus
        Set<String> town1Locations = GameStatus.TOWN_1_LOCATIONS;
        Set<String> town2Locations = GameStatus.TOWN_2_LOCATIONS;
        // Set<String> town3Locations = GameStatus.TOWN_3_LOCATIONS; // Not needed directly

        // Town 1 Barrier after entering Town 2
        if (GameStatus.enteredTown2Monologue && town1Locations.contains(nextLocation)) {
            System.out.println("A powerful, invisible barrier prevents you from returning to the previous town. You must continue your journey forward!");
            return;
        }

        // Town 2 Barrier after entering Town 3
        if (GameStatus.enteredTown3Monologue && town2Locations.contains(nextLocation)) {
            System.out.println("A powerful, invisible barrier prevents you from returning to the previous town. You must continue your journey forward!");
            return;
        }

        // Albularyo 1 Check (Level 15 Gate)
        if (nextLocation != null && nextLocation.equals("the_first_albularyo") && GameStatus.playerActiveCreature.level < GameStatus.ALBULARYO_1_LEVEL_GATE && !GameStatus.firstAlbularyoDefeated) {
            System.out.println("You are not strong enough to challenge the Albularyo yet. Come back when your creature is at least level " + GameStatus.ALBULARYO_1_LEVEL_GATE + ".");
            return;
        }

        // Town 2 Entrance Check (Level 20 Gate)
        if (nextLocation != null && nextLocation.equals("town_2_entrance") && !GameStatus.firstAlbularyoDefeated) {
            System.out.println("The Albularyo is blocking your way. You must defeat him first to pass.");
            return;
        }
        if (nextLocation != null && nextLocation.equals("town_2_entrance") && !GameStatus.enteredTown2Monologue) {
            if (GameStatus.playerActiveCreature.level < GameStatus.TOWN_2_LEVEL_GATE && GameStatus.currentQuestIndex < 5) {
                System.out.println("A mystical barrier blocks your way. You hear a faint whisper: 'Prove your growth. Only a creature of Level " + GameStatus.TOWN_2_LEVEL_GATE + " or higher may pass.'");
                ProgressionManager.handleQuestBlock();
                return;
            }
        }

        // Town 3 Entrance Check (Monologue)
        if (nextLocation != null && nextLocation.equals("road_to_manolo_fortich") && !GameStatus.enteredTown3Monologue && GameStatus.secondAlbularyoDefeated) {
            GameStatus.playerLocation = "road_to_manolo_fortich";
            return;
        }

        if (exits.containsKey(direction)) {
            GameStatus.playerLocation = exits.get(direction);
            System.out.println("You travel " + direction + ".");

            // Custom entry message for Maurin's House
            if (GameStatus.playerLocation.equals("maurin_house")) {
                System.out.println("\nYou have Entered at Maurin's House, your classmate from OOP1!");
            }

        } else {
            System.out.println("You can't go that way.");
            return;
        }

        if (TextAdventureGame.random.nextDouble() < 0.5) {
            GameStatus.timeOfDay = "night";
        } else {
            GameStatus.timeOfDay = "day";
        }

        boolean inTown1 = town1Locations.contains(GameStatus.playerLocation);
        boolean inTown2 = town2Locations.contains(GameStatus.playerLocation);
        boolean inTown3 = !inTown1 && !inTown2; // If not in town 1 or 2, assume town 3 (for simplified game logic)

        Set<String> huntingGrounds = Set.of("lawa", "latian", "dark_forest_2", "paiyak_cave", "mangima_fen", "dahilayan_forest", "kitanglad_mountain_range");
        boolean isHuntingGround = huntingGrounds.contains(GameStatus.playerLocation);

        // Encounter Check
        double chance = 0.0;
        if (inTown1) chance = GameStatus.ENCOUNTER_CHANCE_TOWN1;
        if (inTown2) chance = isHuntingGround ? GameStatus.ENCOUNTER_CHANCE_HUNTING_GROUND : GameStatus.ENCOUNTER_CHANCE_TOWN2;
        if (inTown3) chance = isHuntingGround ? GameStatus.ENCOUNTER_CHANCE_HUNTING_GROUND : GameStatus.ENCOUNTER_CHANCE_TOWN3;

        if (GameData.locationEncounters.containsKey(GameStatus.playerLocation) && TextAdventureGame.random.nextDouble() < chance) {
            System.out.println("A wild creature appeared!");
            BattleCore.startEncounter(inTown2 || inTown3);
        }
    }

    // HELPER METHOD FOR TOWN INDICATOR
    private static String getCurrentTown() {
        if (GameStatus.TOWN_1_LOCATIONS.contains(GameStatus.playerLocation)) {
            return "TOWN 1";
        }
        if (GameStatus.TOWN_2_LOCATIONS.contains(GameStatus.playerLocation)) {
            return "TOWN 2";
        }
        if (GameStatus.TOWN_3_LOCATIONS.contains(GameStatus.playerLocation)) {
            return "TOWN 3";
        }
        return "UNKNOWN LOCATION";
    }
}