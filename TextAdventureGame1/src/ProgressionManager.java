import java.util.*;
import java.util.stream.Collectors;

public class ProgressionManager {

    public static void activateAdminMode() {
        GameStatus.playerGold = 9999;
        GameStatus.playerPotions = 9999;
        GameStatus.playerScrolls = 9999;
        GameStatus.playerHerbs = 9999;
        GameStatus.playerMegaPotions = 9999;
        GameStatus.isSageModeActive = true;

        int sageLevel = 50;
        int baseHp = 75;

        for (Creature creature : GameStatus.playerTeam) {
            creature.level = sageLevel;
            creature.maxHp = baseHp + (sageLevel - 1) * 10;
            creature.hp = creature.maxHp;
            creature.xp = 0;
            creature.xpToNextLevel = 50 + (sageLevel - 1) * 10;
        }

        System.out.println("You have entered Mystic Sage mode!");
    }

    public static void skipKhaibalang() {
        if (!GameStatus.isSageModeActive) {
            System.out.println("You must be in Mystic Sage Mode to use this command.");
            return;
        }

        System.out.println("\n--- KHAIBALANG BATTLE SKIP ACTIVATED (MYSTIC SAGE MODE) ---");
        System.out.println("Skipping Khaibalang Battle...");

        handleKhaibalangDefeated();
    }

    public static void skipFinalAlbularyo() {
        if (!GameStatus.isSageModeActive) {
            System.out.println("You must be in Mystic Sage Mode to use this command.");
            return;
        }

        if (GameStatus.thirdAlbularyoDefeated) {
            System.out.println("The final Albularyo has already been defeated.");
            return;
        }

        System.out.println("\n--- FINAL ALBULARYO SKIP ACTIVATED (MYSTIC SAGE MODE) ---");
        System.out.println("Skipping Final Albularyo Battle...");

        GameStatus.antingAntingCount = 3;
        System.out.println("You acquired the 3rd Anting-Anting!");

        MonologueManager.printFinalAlbularyoMonologue();

        BattleCore.handleFinalBossBattle();

        System.out.println("-----------------------------------------------------");
    }

    public static void skipTown1() {
        if (!GameStatus.isSageModeActive) {
            System.out.println("You must be in Mystic Sage Mode to use this command.");
            return;
        }

        if (GameStatus.firstAlbularyoDefeated && GameStatus.enteredTown2Monologue) {
            System.out.println("Town 1 is already skipped and Town 2 entered.");
            return;
        }

        System.out.println("\n--- TOWN 1 SKIP ACTIVATED (MYSTIC SAGE MODE) ---");
        System.out.println("Skipping First Albularyo Battle...");

        GameStatus.antingAntingCount = 1;
        GameStatus.firstAlbularyoDefeated = true;
        GameStatus.currentQuestIndex = 5;
        GameStatus.playerGold += 500;

        if (GameStatus.playerActiveCreature.level < GameStatus.TOWN_2_LEVEL_GATE) {
            GameStatus.playerActiveCreature.level = GameStatus.TOWN_2_LEVEL_GATE;
            GameStatus.playerActiveCreature.maxHp = 75 + (GameStatus.TOWN_2_LEVEL_GATE - 1) * 10;
            GameStatus.playerActiveCreature.hp = GameStatus.playerActiveCreature.maxHp;
        }

        GameStatus.playerLocation = "town_2_entrance";
        GameStatus.enteredTown2Monologue = false;

        System.out.println("The First Albularyo is defeated! You acquired the 1st Anting-Anting!");
        System.out.println("You are instantly transported to the Town 2 Entrance.");
        System.out.println("-----------------------------------------------------");
    }

    public static void skipTown2() {
        if (!GameStatus.isSageModeActive) {
            System.out.println("You must be in Mystic Sage Mode to use this command.");
            return;
        }

        if (!GameStatus.firstAlbularyoDefeated) {
            System.out.println("You cannot skip Town 2 without first defeating the First Albularyo. Use 'skip town 1' first.");
            return;
        }

        if (GameStatus.secondAlbularyoDefeated && GameStatus.enteredTown3Monologue) {
            System.out.println("Town 2 is already skipped and you have entered Town 3.");
            return;
        }

        System.out.println("\n--- TOWN 2 SKIP ACTIVATED (MYSTIC SAGE MODE) ---");
        System.out.println("Skipping Second Albularyo Battle...");

        GameStatus.antingAntingCount = 2;
        GameStatus.secondAlbularyoDefeated = true;
        GameStatus.playerGold += 1000;

        if (GameStatus.playerActiveCreature.level < GameStatus.TOWN_3_MIN_LEVEL) {
            GameStatus.playerActiveCreature.level = GameStatus.TOWN_3_MIN_LEVEL;
            GameStatus.playerActiveCreature.maxHp = 75 + (GameStatus.TOWN_3_MIN_LEVEL - 1) * 10;
            GameStatus.playerActiveCreature.hp = GameStatus.playerActiveCreature.maxHp;
        }

        GameStatus.playerLocation = "road_to_manolo_fortich";
        GameStatus.enteredTown3Monologue = false;

        System.out.println("The Second Albularyo is defeated! You acquired the 2nd Anting-Anting!");
        System.out.println("You are instantly transported to the road to Manolo Fortich.");
        System.out.println("-----------------------------------------------------");
    }


    public static void handleKhaibalangDefeated() {
        System.out.println("\nYOU HAVE DEFEATED KHAIBALANG!");
        System.out.println("Please press Enter to continue...");
        TextAdventureGame.waitForInput();

        MonologueManager.printPostKhaibalangMonologue();

        // This is the prompt the game was skipping
        System.out.println("\nWill you go with Sir Khai back to the city? (yes/no)");

        // **FIX: Capture the input here and proceed based on the choice.**
        String choice = TextAdventureGame.waitForInput().toLowerCase();

        if (choice.equals("yes")) {
            System.out.println("\n--- A NEW JOURNEY BEGINS ---");
            System.out.println("You and Sir Khai leave the forest together, heading back toward the city. A new journey begins — one of redemption, learning, and second chances.");
            System.out.println("Your Grandpa waves proudly from the village gates.");
            System.out.println("\nTHE END. Thanks for playing!");
            GameStatus.isPlaying = false;
        } else {
            System.out.println("\n--- THE ADVENTURE CONTINUES ---");
            System.out.println("You and your Grandpa return to the first town, walking side by side under the twilight sky. There are still mysteries to uncover... and your journey is far from over.");

            GameStatus.playerLocation = "home";
            GameStatus.enteredTown2Monologue = false;
            GameStatus.enteredTown3Monologue = false;

            // The healing is still necessary to prevent immediate death in the next fight
            InventoryManager.healAllCreatures();

            // When flow returns to GameFlowManager.explore(), it handles the location description and event.
            // We just need to exit this function, and BattleCore.runBattle() will handle the return.
            // No explicit call to explore() is needed here, as the outer loop handles it.
        }
    }


    public static void gainXP(Creature creature, int xpGained, boolean isQuestReward) {
        creature.xp += xpGained;

        if (isQuestReward) {
            System.out.println(creature.name + " received " + xpGained + " bonus XP from the Quest reward!");
        } else {
            System.out.println(creature.name + " gained " + xpGained + " XP!");
        }

        while (creature.xp >= creature.xpToNextLevel) {
            creature.xp -= creature.xpToNextLevel;
            creature.level++;
            creature.maxHp += 15;
            creature.hp = creature.maxHp;
            creature.xpToNextLevel += 10;
            System.out.println("Congratulations! " + creature.name + " leveled up to Level " + creature.level + "!");

            if (creature.level >= GameStatus.TOWN_2_LEVEL_GATE && GameStatus.currentQuestIndex < 5) {
                System.out.println("\n*** LEVEL THRESHOLD REACHED ***");
                System.out.println("One of your creatures is now Level " + GameStatus.TOWN_2_LEVEL_GATE + "! The path to the Next Town is open!");
                GameStatus.currentQuestIndex = 5;
            }
        }
    }

    public static void handleQuestBlock() {
        if (GameStatus.playerActiveCreature.level >= GameStatus.TOWN_2_LEVEL_GATE) {
            return;
        }

        if (GameStatus.currentQuestIndex == 0) {
            GameStatus.currentQuestIndex = 1;
            System.out.println("\n--- NEW QUEST INITIATED ---");
            System.out.println("The spirit of your grandfather appears: 'To grow stronger quickly, defeat these creatures in sequence.'");
            System.out.println("Starting Quest 1: Defeat 4 Aswangs.");
        }

        displayCurrentQuestStatus();
    }

    public static void displayCurrentQuestStatus() {
        System.out.println("\n--- CURRENT QUEST STATUS ---");
        switch (GameStatus.currentQuestIndex) {
            case 1:
                System.out.printf("Quest 1: Defeat 4 Aswangs. Progress: %d/4\n", GameStatus.aswangDefeatedCount);
                System.out.println("Location Hint: Dark Woods");
                break;
            case 2:
                System.out.printf("Quest 2: Defeat 3 Duwende. Progress: %d/3\n", GameStatus.duwendeDefeatedCount);
                System.out.println("Location Hint: Grassy Field, Woods, Fairy Land");
                break;
            case 3:
                System.out.printf("Quest 3: Defeat 2 Tikbalang. Progress: %d/2\n", GameStatus.tikbalangDefeatedCount);
                System.out.println("Location Hint: Grassy Field, Dark Woods, Woods");
                break;
            case 4:
                System.out.printf("Quest 4: Defeat 1 Kapre. Progress: %d/1\n", GameStatus.kapreDefeatedCount);
                System.out.println("Location Hint: Dark Woods, Woods");
                break;
            case 5:
                System.out.println("All side quests complete! You are ready to face the next town.");
                break;
            default:
                System.out.println("No active quests.");
                break;
        }
        System.out.println("----------------------------");
    }

    public static void checkQuestProgress(String creatureName) {
        if (GameStatus.currentQuestIndex == 0 || GameStatus.currentQuestIndex == 5) return;

        boolean questAdvanced = false;

        if (GameStatus.currentQuestIndex == 1 && creatureName.equals("Aswang")) {
            GameStatus.aswangDefeatedCount++;
            System.out.printf("Quest Progress: Defeated %d/4 Aswangs.\n", GameStatus.aswangDefeatedCount);
            if (GameStatus.aswangDefeatedCount >= 4) {
                completeQuest(1, 400);
                questAdvanced = true;
            }
        } else if (GameStatus.currentQuestIndex == 2 && creatureName.equals("Duwende")) {
            GameStatus.duwendeDefeatedCount++;
            System.out.printf("Quest Progress: Defeated %d/3 Duwende.\n", GameStatus.duwendeDefeatedCount);
            if (GameStatus.duwendeDefeatedCount >= 3) {
                completeQuest(2, 300);
                questAdvanced = true;
            }
        } else if (GameStatus.currentQuestIndex == 3 && creatureName.equals("Tikbalang")) {
            GameStatus.tikbalangDefeatedCount++;
            System.out.printf("Quest Progress: Defeated %d/2 Tikbalang.\n", GameStatus.tikbalangDefeatedCount);
            if (GameStatus.tikbalangDefeatedCount >= 2) {
                completeQuest(3, 200);
                questAdvanced = true;
            }
        } else if (GameStatus.currentQuestIndex == 4 && creatureName.equals("Kapre")) {
            GameStatus.kapreDefeatedCount++;
            System.out.printf("Quest Progress: Defeated %d/1 Kapre.\n", GameStatus.kapreDefeatedCount);
            if (GameStatus.kapreDefeatedCount >= 1) {
                completeQuest(4, 600);
                questAdvanced = true;
            }
        }

        if (!questAdvanced && GameStatus.currentQuestIndex > 0 && GameStatus.currentQuestIndex < 5 && !creatureName.equals(getRequiredCreatureName(GameStatus.currentQuestIndex))) {
            System.out.printf("Note: Your current goal is to defeat a %s (Quest %d).\n", getRequiredCreatureName(GameStatus.currentQuestIndex), GameStatus.currentQuestIndex);
        }
    }

    private static String getRequiredCreatureName(int index) {
        switch (index) {
            case 1: return "Aswang";
            case 2: return "Duwende";
            case 3: return "Tikbalang";
            case 4: return "Kapre";
            default: return "Unknown";
        }
    }

    public static void completeQuest(int questNumber, int xpReward) {
        System.out.printf("\n*** QUEST %d COMPLETE! ***\n", questNumber);
        System.out.printf("You earned a total of %d bonus XP, divided among all active creatures!\n", xpReward);

        List<Creature> activeCreatures = GameStatus.playerTeam.stream().filter(c -> c.hp > 0).collect(Collectors.toList());
        int activeCreatureCount = activeCreatures.size();

        if (activeCreatureCount == 0) {
            System.out.println("No active creatures to receive the bonus XP!");
            GameStatus.currentQuestIndex++;
            return;
        }

        int xpPerCreature = xpReward / activeCreatureCount;

        for (Creature creature : activeCreatures) {
            gainXP(creature, xpPerCreature, true);
        }

        GameStatus.currentQuestIndex++;
        if (GameStatus.currentQuestIndex <= 4) {
            System.out.printf("\nStarting Quest %d: Defeat %d %s(s).\n", GameStatus.currentQuestIndex, (GameStatus.currentQuestIndex == 4 ? 1 : (GameStatus.currentQuestIndex == 3 ? 2 : (GameStatus.currentQuestIndex == 2 ? 3 : 4))), getRequiredCreatureName(GameStatus.currentQuestIndex));
        } else {
            System.out.println("\n!!! QUEST CHAIN COMPLETE !!!");
            System.out.println("You have completed all preliminary quests and are now Level " + GameStatus.TOWN_2_LEVEL_GATE + " or stronger. The barrier is gone!");
            GameStatus.currentQuestIndex = 5;
        }
    }
}