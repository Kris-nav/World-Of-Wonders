import java.util.*;
import java.util.stream.Collectors;

public class AttackHandler {

    // Returns TRUE if Khaibalang interrupted the attack, FALSE otherwise.
    public static boolean playerAttackChoice() {
        // NOTE: Stun check is moved to BattleCore.runBattle()

        System.out.println("--- CHOOSE A MOVE ---");
        for (int i = 0; i < GameStatus.playerActiveCreature.moves.size(); i++) {
            Move move = GameStatus.playerActiveCreature.moves.get(i);
            int requiredLevel = GameStatus.playerActiveCreature.skillsByLevel.getOrDefault(move.name, Integer.MAX_VALUE);
            if (GameStatus.playerActiveCreature.level >= requiredLevel) {
                System.out.println((i + 1) + ". " + move.name + " (" + move.pp + "/" + move.maxPp + " PP)");
            }
        }
        System.out.println("Back");

        String choice = TextAdventureGame.waitForInput().toLowerCase();
        if (choice.equals("back")) {
            return false;
        }

        try {
            int moveIndex = Integer.parseInt(choice) - 1;
            if (moveIndex >= 0 && moveIndex < GameStatus.playerActiveCreature.moves.size()) {
                Move chosenMove = GameStatus.playerActiveCreature.moves.get(moveIndex);
                int requiredLevel = GameStatus.playerActiveCreature.skillsByLevel.getOrDefault(chosenMove.name, Integer.MAX_VALUE);
                if (GameStatus.playerActiveCreature.level >= requiredLevel && chosenMove.pp > 0) {
                    return playerAttack(chosenMove); // Return the interrupt status from playerAttack
                } else {
                    System.out.println("Your creature is not a high enough level or out of PP to use that move!");
                    return false;
                }
            } else {
                System.out.println("Invalid move number.");
                return false;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
            return false;
        }
    }

    public static boolean isHit(Move move, Creature attacker, Creature defender) {
        if (defender.hasUsedInvisibility) {
            return false;
        }

        int spdDifference = attacker.getCurrentSpd() - defender.getCurrentSpd();
        double speedBonus = spdDifference * 0.1;

        double finalHitChance = move.hitChance / 100.0 + (speedBonus / 100.0);

        finalHitChance *= defender.getCurrentAccuracy();

        finalHitChance = Math.max(0.0, Math.min(1.0, finalHitChance));

        return TextAdventureGame.random.nextDouble() < finalHitChance;
    }

    // Returns TRUE if Khaibalang interrupted, FALSE otherwise.
    public static boolean playerAttack(Move move) {
        System.out.println("\n--- Player's Turn ---");

        GameStatus.rivalCreature.hasWindBarrierActive = false;

        // Khaibalang's interrupt skill check (RETURN TRUE IF INTERRUPTED)
        if (GameStatus.rivalCreature.name.equals("Khaibalang") && GameStatus.rivalCreature.moves.stream().anyMatch(m -> m.effect.equals("interrupt_skill")) && TextAdventureGame.random.nextDouble() < 0.3) {
            System.out.println(GameData.allMoves.get("say_stop").flavorText);
            System.out.println("The creature freezes, confused. Its move fails to land.");
            GameStatus.rivalCreature.speedReductionPercentage = Math.min(1.0, GameStatus.rivalCreature.speedReductionPercentage + 0.20);
            return true; // INTERRUPTED
        }

        move.pp--;

        // --- COMPLEX NON-DAMAGE/CUSTOM DAMAGE EFFECTS ---
        if (move.effect.equals("damage_30_percent_hp_acc_down")) {
            if (!isHit(move, GameStatus.playerActiveCreature, GameStatus.rivalCreature)) {
                System.out.printf("%s used **%s** but it missed!\n", GameStatus.playerActiveCreature.name, move.name); // MODIFIED PRINT
                return false;
            }
            double flatDamage = GameStatus.rivalCreature.maxHp * 0.30;
            GameStatus.rivalCreature.hp -= flatDamage;
            GameStatus.rivalCreature.accuracyReductionPercentage = Math.min(1.0, GameStatus.rivalCreature.accuracyReductionPercentage + 0.10);
            System.out.printf("%s used **%s**! It dealt a massive %.0f flat damage and lowered %s's accuracy!\n",
                    GameStatus.playerActiveCreature.name, move.name, flatDamage, GameStatus.rivalCreature.name);
            return false;
        }

        if (move.effect.equals("random_move_or_act_last")) {
            System.out.printf("%s used **%s**! The chaotic croak confuses %s!\n", GameStatus.playerActiveCreature.name, move.name, GameStatus.rivalCreature.name); // MODIFIED PRINT
            if (TextAdventureGame.random.nextDouble() < 0.5) {
                GameStatus.rivalCreature.isStunned = true;
                System.out.printf("%s is **Stunned** by the mimicry!\n", GameStatus.rivalCreature.name);
            } else {
                System.out.printf("%s will attack randomly next turn (Stun applied for simplicity).\n", GameStatus.rivalCreature.name);
                GameStatus.rivalCreature.isStunned = true;
            }
            return false;
        }


        // --- SIMPLE NON-DAMAGE EFFECTS (Stat/Healing/Utility) ---
        if (move.damage == 0 && move.effect.equals("heal_percentage")) {
            double healAmount = GameStatus.playerActiveCreature.maxHp * 0.05;
            GameStatus.playerActiveCreature.hp = Math.min(GameStatus.playerActiveCreature.maxHp, GameStatus.playerActiveCreature.hp + healAmount);
            System.out.printf("%s used **%s**! It healed for %.0f HP. (%s)\n", GameStatus.playerActiveCreature.name, move.name, healAmount, move.flavorText != null ? move.flavorText : "Effect: Healed."); // MODIFIED PRINT
            return false;
        }

        if (move.damage == 0 && move.effect.equals("heal_45_remove_1_debuff")) {
            double healAmount = 45;
            GameStatus.playerActiveCreature.hp = Math.min(GameStatus.playerActiveCreature.maxHp, GameStatus.playerActiveCreature.hp + healAmount);
            GameStatus.playerActiveCreature.accuracyReductionPercentage = Math.max(0.0, GameStatus.playerActiveCreature.accuracyReductionPercentage - 0.10);
            System.out.printf("%s used **%s**! It healed for %.0f HP and removed a debuff! (%s)\n", GameStatus.playerActiveCreature.name, move.name, healAmount, move.flavorText != null ? move.flavorText : "Effect: Healed."); // MODIFIED PRINT
            return false;
        }

        if (move.damage == 0 && move.effect.equals("sacred_pact")) {
            GameStatus.rivalCreature.defenseReductionPercentage = Math.max(0.0, GameStatus.rivalCreature.defenseReductionPercentage - 0.25);
            GameStatus.playerActiveCreature.hp = Math.min(GameStatus.playerActiveCreature.maxHp, GameStatus.playerActiveCreature.hp + 25);
            System.out.printf("%s used **%s**! It healed for 25 HP and reduced %s's defense. (%s)\n", GameStatus.playerActiveCreature.name, move.name, GameStatus.rivalCreature.name, move.flavorText != null ? move.flavorText : "Effect: Healed & Debuffed."); // MODIFIED PRINT
            return false;
        }

        if (move.damage == 0 && move.effect.equals("passive") || move.effect.equals("special_effect")) {
            System.out.printf("%s used **%s**! (%s)\n", GameStatus.playerActiveCreature.name, move.name, move.flavorText != null ? move.flavorText : "Special effect activated."); // MODIFIED PRINT
            return false;
        }

        if (move.damage == 0 && move.effect.startsWith("boost_speed")) {
            double boost = 0.0;
            if (move.effect.equals("boost_speed_5")) {
                boost = 0.05;
                GameStatus.playerActiveCreature.hasShapeshifted = true;
            } else if (move.effect.equals("boost_speed_15_percent_2_turns")) {
                boost = 0.15;
            }
            GameStatus.playerActiveCreature.speedReductionPercentage = Math.max(-boost, GameStatus.playerActiveCreature.speedReductionPercentage - boost);
            System.out.printf("%s used **%s**! Speed increased by %d%%. (%s)\n", GameStatus.playerActiveCreature.name, move.name, (int)(boost * 100), move.flavorText != null ? move.flavorText : "Speed Boost."); // MODIFIED PRINT
            return false;
        }

        if (move.damage == 0 && move.effect.startsWith("lower_accuracy")) {
            double reduction = 0.10;
            if (move.effect.endsWith("percent")) {
                if (move.effect.startsWith("lower_accuracy_5")) reduction = 0.05;
                else if (move.effect.startsWith("lower_accuracy_20")) reduction = 0.20;
                else if (move.effect.startsWith("accuracy_down_25")) reduction = 0.25;
            }
            GameStatus.rivalCreature.accuracyReductionPercentage = Math.min(1.0, GameStatus.rivalCreature.accuracyReductionPercentage + reduction);
            System.out.printf("%s used **%s** and reduced %s's accuracy by %d%%! (%s)\n", GameStatus.playerActiveCreature.name, move.name, GameStatus.rivalCreature.name, (int)(reduction * 100), move.flavorText != null ? move.flavorText : "Accuracy Debuff."); // MODIFIED PRINT
            return false;
        }

        if (move.damage == 0 && move.effect.startsWith("lower_defense")) {
            double reduction = 0.05;
            GameStatus.rivalCreature.defenseReductionPercentage = Math.min(1.0, GameStatus.rivalCreature.defenseReductionPercentage + reduction);
            System.out.printf("%s used **%s** and reduced %s's defense! (%s)\n", GameStatus.playerActiveCreature.name, move.name, GameStatus.rivalCreature.name, move.flavorText != null ? move.flavorText : "Defense Debuff."); // MODIFIED PRINT
            return false;
        }

        if (move.damage == 0 && move.effect.startsWith("reduce_speed")) {
            double reduction = 0.50;
            GameStatus.rivalCreature.speedReductionPercentage = Math.min(1.0, GameStatus.rivalCreature.speedReductionPercentage + reduction);
            System.out.printf("%s used **%s**! Speed fell sharply by 50%%. (%s)\n", GameStatus.playerActiveCreature.name, move.name, move.flavorText != null ? move.flavorText : "Speed Debuff."); // MODIFIED PRINT
            return false;
        }

        if (move.damage == 0 && move.effect.startsWith("speed_down_30_percent")) {
            GameStatus.rivalCreature.speedReductionPercentage = Math.min(1.0, GameStatus.rivalCreature.speedReductionPercentage + 0.30);
            System.out.printf("%s used **%s** and slowed %s by 30%%! (%s)\n", GameStatus.playerActiveCreature.name, move.name, GameStatus.rivalCreature.name, move.flavorText != null ? move.flavorText : "Speed Debuff."); // MODIFIED PRINT
            return false;
        }

        if (move.damage == 0 && move.effect.equals("lower_atk_def_20_percent_3_turns")) {
            GameStatus.rivalCreature.accuracyReductionPercentage = Math.min(1.0, GameStatus.rivalCreature.accuracyReductionPercentage + 0.20);
            GameStatus.rivalCreature.defenseReductionPercentage = Math.min(1.0, GameStatus.rivalCreature.defenseReductionPercentage + 0.20);
            System.out.printf("%s used **%s**! %s's Attack and Defense fell sharply (20%% reduction)! (%s)\n", GameStatus.playerActiveCreature.name, move.name, GameStatus.rivalCreature.name, move.flavorText != null ? move.flavorText : "Multi-Debuff."); // MODIFIED PRINT
            return false;
        }

        if (move.damage == 0 && move.effect.equals("evasion")) {
            GameStatus.playerActiveCreature.hasUsedInvisibility = true;
            System.out.printf("%s used **%s** and is now invisible for 1 turn! (%s)\n", GameStatus.playerActiveCreature.name, move.name, move.flavorText != null ? move.flavorText : "Evasion buff."); // MODIFIED PRINT
            return false;
        }

        if (move.damage == 0 && move.effect.equals("def_buff_40_2_turns")) {
            GameStatus.playerActiveCreature.hasWindBarrierActive = true;
            System.out.printf("%s used **%s**! A barrier now reduces incoming damage by 40%%! (%s)\n", GameStatus.playerActiveCreature.name, move.name, move.flavorText != null ? move.flavorText : "Defense buff."); // MODIFIED PRINT
            return false;
        }

        // --- ADDED ALL REMAINING NON-DAMAGE EFFECTS ---
        if (move.damage == 0 && move.effect.equals("confusion_40_2_turns")) {
            if (TextAdventureGame.random.nextDouble() < 0.40) {
                GameStatus.rivalCreature.isStunned = true; // Simulating confusion as a stun for simplicity
                System.out.printf("%s used **%s**! %s became confused and will skip its turn! (%s)\n", GameStatus.playerActiveCreature.name, move.name, GameStatus.rivalCreature.name, move.flavorText != null ? move.flavorText : "Confusion Status.");
            } else {
                System.out.printf("%s used **%s**, but %s resisted the confusion. (%s)\n", GameStatus.playerActiveCreature.name, move.name, GameStatus.rivalCreature.name, move.flavorText != null ? move.flavorText : "Confusion Status.");
            }
            return false;
        }

        if (move.damage == 0 && move.effect.equals("miss_chance_50")) {
            // Note: This effect should be implemented as a continuous debuff in BattleCore/AttackHandler if needed long term.
            // For now, confirming move use:
            System.out.printf("%s used **%s**! %s is caught in a puzzle illusion (50%% miss chance next turn). (%s)\n", GameStatus.playerActiveCreature.name, move.name, GameStatus.rivalCreature.name, move.flavorText != null ? move.flavorText : "Evasion Debuff.");
            return false;
        }

        if (move.damage == 0 && move.effect.equals("sound_immune_shield")) {
            // Note: This shield effect needs further implementation for sound-type attacks.
            System.out.printf("%s used **%s**! %s is now shielded against Sound attacks. (%s)\n", GameStatus.playerActiveCreature.name, move.name, GameStatus.playerActiveCreature.name, move.flavorText != null ? move.flavorText : "Sound Immunity.");
            return false;
        }

        if (move.damage == 0 && move.effect.equals("evasion_up_30_3_turns")) {
            // Note: This requires a counter in Creature class for 3 turns. Applying for one turn here.
            GameStatus.playerActiveCreature.accuracyReductionPercentage = Math.max(-0.30, GameStatus.playerActiveCreature.accuracyReductionPercentage - 0.30); // Evasion buff on self
            System.out.printf("%s used **%s**! Evasion increased by 30%% for 3 turns. (%s)\n", GameStatus.playerActiveCreature.name, move.name, move.flavorText != null ? move.flavorText : "Evasion Buff.");
            return false;
        }

        if (move.damage == 0 && move.effect.equals("priority_move")) {
            // Note: This move is currently ignored as player always goes first. Confirming move use:
            System.out.printf("%s used **%s**! It prepared for a swift action. (%s)\n", GameStatus.playerActiveCreature.name, move.name, move.flavorText != null ? move.flavorText : "Priority move used.");
            return false;
        }


        // --- DAMAGE APPLICATION START ---

        if (!isHit(move, GameStatus.playerActiveCreature, GameStatus.rivalCreature)) {
            System.out.printf("%s's attack **%s** missed!\n", GameStatus.playerActiveCreature.name, move.name); // MODIFIED PRINT
            return false;
        }

        double typeMultiplier = GameData.typeEffectiveness.getOrDefault(move.type, Collections.emptyMap()).getOrDefault(GameStatus.rivalCreature.type, 1.0);
        double levelMultiplier = 1 + (GameStatus.playerActiveCreature.level * 0.1);
        double damage = (TextAdventureGame.random.nextDouble() * move.damage * 0.5 + move.damage * 0.5) * typeMultiplier * levelMultiplier;

        damage *= GameStatus.rivalCreature.getCurrentDefenseMultiplier();

        if (GameStatus.rivalCreature.hasWindBarrierActive) {
            damage *= 0.6;
            System.out.println(GameStatus.rivalCreature.name + "'s **Wind Barrier** absorbed some damage!");
        }

        if (GameStatus.rivalCreature.name.equals("Bakunawa") && GameStatus.timeOfDay.equals("night") && GameData.allMoves.get("lunar_fury") != null) {
            damage *= 1.1;
            System.out.println("Bakunawa's Lunar Fury is active! It deals 10% more damage!");
        }

        GameStatus.rivalCreature.hp -= damage;

        if (move.damage > 0) {
            System.out.printf("%s used %s! It dealt %.0f damage to %s.\n", GameStatus.playerActiveCreature.name, move.name, damage, GameStatus.rivalCreature.name);
        }

        // Post-damage effects
        if (move.effect.equals("lifesteal_50_double_if_low")) {
            double healAmount = damage * 0.5;
            if (GameStatus.rivalCreature.hp < GameStatus.rivalCreature.maxHp * 0.30) {
                healAmount *= 2;
            }
            GameStatus.playerActiveCreature.hp = Math.min(GameStatus.playerActiveCreature.maxHp, GameStatus.playerActiveCreature.hp + healAmount);
            System.out.printf("%s healed for %.0f HP from **Blood Drain**!\n", GameStatus.playerActiveCreature.name, healAmount);
        }

        // --- STATUS EFFECTS ON DAMAGE MOVE ---
        if (move.effect.equals("burn_25_2_turns")) {
            if (TextAdventureGame.random.nextDouble() < 0.25) {
                GameStatus.rivalCreature.isUnderBurnEffect = true;
                System.out.printf("%s used **%s** and **Burned** %s!\n", GameStatus.playerActiveCreature.name, move.name, GameStatus.rivalCreature.name);
            }
        } else if (move.effect.equals("burn_silence_20_2_turns")) {
            if (TextAdventureGame.random.nextDouble() < 0.20) {
                GameStatus.rivalCreature.isUnderBurnEffect = true;
                GameStatus.rivalCreature.isStunned = true;
                System.out.printf("%s used **%s**! It **Burned** and **Silenced** %s!\n", GameStatus.playerActiveCreature.name, move.name, GameStatus.rivalCreature.name);
            }
        } else if (move.effect.equals("stun_10_per_hit_3_hits") || move.effect.equals("knock_down_25_1_turn") || move.effect.equals("charm_35_1_turn") || move.effect.equals("fear_1_5_seconds")) {
            if (TextAdventureGame.random.nextDouble() < 0.35) {
                GameStatus.rivalCreature.isStunned = true;
                System.out.printf("%s used **%s**! %s is **Stunned** for 1 turn!\n", GameStatus.playerActiveCreature.name, move.name, GameStatus.rivalCreature.name);
            }
        }

        if (typeMultiplier > 1) {
            System.out.println("It's super effective!");
        } else if (typeMultiplier < 1) {
            System.out.println("It's not very effective...");
        }

        return false; // Not interrupted
    }

    public static void rivalAttack() {
        // --- NOTE: Rival's Turn header moved to BattleCore.runBattle() ---

        // Khaibalang Healing Logic
        if (GameStatus.rivalCreature.name.equals("Khaibalang") && GameStatus.rivalCreature.hp < GameStatus.rivalCreature.maxHp * 0.4) {
            if (GameStatus.rivalCreature.megaPotions > 0) {
                GameStatus.rivalCreature.megaPotions--;
                int healAmount = 100;
                GameStatus.rivalCreature.hp = Math.min(GameStatus.rivalCreature.maxHp, GameStatus.rivalCreature.hp + healAmount);
                System.out.printf("Khaibalang used a **Mega Lunas**! It healed for %d HP! (%.0f/%.0f)\n",
                        healAmount, GameStatus.rivalCreature.hp, GameStatus.rivalCreature.maxHp);
                return;
            } else if (GameStatus.rivalCreature.potions > 0 && GameStatus.rivalCreature.hp < GameStatus.rivalCreature.maxHp * 0.6) {
                GameStatus.rivalCreature.potions--;
                int healAmount = 30;
                GameStatus.rivalCreature.hp = Math.min(GameStatus.rivalCreature.maxHp, GameStatus.rivalCreature.hp + healAmount);
                System.out.printf("Khaibalang used a **Lunas**! It healed for %d HP! (%.0f/%.0f)\n",
                        healAmount, GameStatus.rivalCreature.hp, GameStatus.rivalCreature.maxHp);
                return;
            }
        }

        List<Move> eligibleMoves = GameStatus.rivalCreature.moves.stream()
                .filter(move -> GameStatus.rivalCreature.level >= GameStatus.rivalCreature.skillsByLevel.getOrDefault(move.name, Integer.MAX_VALUE) && move.pp > 0)
                .collect(Collectors.toList());

        if (eligibleMoves.isEmpty()) {
            System.out.println(GameStatus.rivalCreature.name + " has no eligible moves or is out of PP for all moves!");
            return;
        }

        Move rivalMove = eligibleMoves.get(TextAdventureGame.random.nextInt(eligibleMoves.size()));
        rivalMove.pp--;

        // **FIX: Always announce the rival's move**
        System.out.printf("%s used **%s**!\n", GameStatus.rivalCreature.name, rivalMove.name);

        GameStatus.playerActiveCreature.hasWindBarrierActive = false;

        // --- NON-DAMAGE EFFECTS (Stat/Healing/Utility) ---
        if (rivalMove.damage == 0 && rivalMove.effect.equals("heal_percentage")) {
            double healAmount = GameStatus.rivalCreature.maxHp * 0.05;
            GameStatus.rivalCreature.hp = Math.min(GameStatus.rivalCreature.maxHp, GameStatus.rivalCreature.hp + healAmount);
            System.out.printf("It healed for %.0f HP. (%s)\n", healAmount, rivalMove.flavorText != null ? rivalMove.flavorText : "Effect: Healed."); // MODIFIED PRINT
            return;
        }

        if (rivalMove.damage == 0 && rivalMove.effect.equals("heal_45_remove_1_debuff")) {
            double healAmount = 45;
            GameStatus.rivalCreature.hp = Math.min(GameStatus.rivalCreature.maxHp, GameStatus.rivalCreature.hp + healAmount);
            GameStatus.rivalCreature.accuracyReductionPercentage = Math.max(0.0, GameStatus.rivalCreature.accuracyReductionPercentage - 0.10);
            System.out.printf("It healed for %.0f HP and removed a debuff! (%s)\n", healAmount, rivalMove.flavorText != null ? rivalMove.flavorText : "Effect: Healed."); // MODIFIED PRINT
            return;
        }

        if (rivalMove.damage == 0 && rivalMove.effect.equals("sacred_pact")) {
            GameStatus.rivalCreature.defenseReductionPercentage = Math.max(0.0, GameStatus.rivalCreature.defenseReductionPercentage - 0.25);
            GameStatus.rivalCreature.hp = Math.min(GameStatus.rivalCreature.maxHp, GameStatus.rivalCreature.hp + 25);
            System.out.printf("It healed for 25 HP and reduced %s's defense. (%s)\n", GameStatus.playerActiveCreature.name, rivalMove.flavorText != null ? rivalMove.flavorText : "Effect: Healed & Debuffed."); // MODIFIED PRINT
            return;
        }

        if (rivalMove.damage == 0 && rivalMove.effect.equals("passive") || rivalMove.effect.equals("special_effect")) {
            System.out.printf("Special effect activated! (%s)\n", rivalMove.flavorText != null ? rivalMove.flavorText : "Special effect activated."); // MODIFIED PRINT
            return;
        }

        if (rivalMove.damage == 0 && rivalMove.effect.startsWith("boost_speed")) {
            double boost = 0.0;
            if (rivalMove.effect.equals("boost_speed_5")) {
                boost = 0.05;
                GameStatus.rivalCreature.hasShapeshifted = true;
            } else if (rivalMove.effect.equals("boost_speed_15_percent_2_turns")) {
                boost = 0.15;
            }
            GameStatus.rivalCreature.speedReductionPercentage = Math.max(-boost, GameStatus.rivalCreature.speedReductionPercentage - boost);
            System.out.printf("Speed increased by %d%%. (%s)\n", (int)(boost * 100), rivalMove.flavorText != null ? rivalMove.flavorText : "Speed Boost."); // MODIFIED PRINT
            return;
        }

        if (rivalMove.damage == 0 && rivalMove.effect.startsWith("lower_accuracy")) {
            double reduction = 0.10;
            if (rivalMove.effect.endsWith("percent")) {
                if (rivalMove.effect.startsWith("lower_accuracy_5")) reduction = 0.05;
                else if (rivalMove.effect.startsWith("lower_accuracy_20")) reduction = 0.20;
                else if (rivalMove.effect.startsWith("accuracy_down_25")) reduction = 0.25;
            }
            GameStatus.playerActiveCreature.accuracyReductionPercentage = Math.min(1.0, GameStatus.playerActiveCreature.accuracyReductionPercentage + reduction);
            System.out.printf("Reduced %s's accuracy by %d%%! (%s)\n", GameStatus.playerActiveCreature.name, (int)(reduction * 100), rivalMove.flavorText != null ? rivalMove.flavorText : "Accuracy Debuff."); // MODIFIED PRINT
            return;
        }

        if (rivalMove.damage == 0 && rivalMove.effect.startsWith("lower_defense")) {
            double reduction = 0.05;
            GameStatus.playerActiveCreature.defenseReductionPercentage = Math.min(1.0, GameStatus.playerActiveCreature.defenseReductionPercentage + reduction);
            System.out.printf("Reduced %s's defense! (%s)\n", GameStatus.playerActiveCreature.name, rivalMove.flavorText != null ? rivalMove.flavorText : "Defense Debuff."); // MODIFIED PRINT
            return;
        }

        if (rivalMove.damage == 0 && rivalMove.effect.startsWith("reduce_speed")) {
            double reduction = 0.50;
            GameStatus.playerActiveCreature.speedReductionPercentage = Math.min(1.0, GameStatus.playerActiveCreature.speedReductionPercentage + reduction);
            System.out.printf("Speed fell sharply by 50%%! (%s)\n", rivalMove.flavorText != null ? rivalMove.flavorText : "Speed Debuff."); // MODIFIED PRINT
            return;
        }

        if (rivalMove.damage == 0 && rivalMove.effect.startsWith("speed_down_30_percent")) {
            GameStatus.playerActiveCreature.speedReductionPercentage = Math.min(1.0, GameStatus.playerActiveCreature.speedReductionPercentage + 0.30);
            System.out.printf("Slowed %s by 30%%! (%s)\n", GameStatus.playerActiveCreature.name, rivalMove.flavorText != null ? rivalMove.flavorText : "Speed Debuff."); // MODIFIED PRINT
            return;
        }

        if (rivalMove.damage == 0 && rivalMove.effect.equals("lower_atk_def_20_percent_3_turns")) {
            GameStatus.playerActiveCreature.accuracyReductionPercentage = Math.min(1.0, GameStatus.playerActiveCreature.accuracyReductionPercentage + 0.20);
            GameStatus.playerActiveCreature.defenseReductionPercentage = Math.min(1.0, GameStatus.playerActiveCreature.defenseReductionPercentage + 0.20);
            System.out.printf("%s's Attack and Defense fell sharply (20%% reduction)! (%s)\n", GameStatus.playerActiveCreature.name, rivalMove.flavorText != null ? rivalMove.flavorText : "Multi-Debuff."); // MODIFIED PRINT
            return;
        }

        if (rivalMove.damage == 0 && rivalMove.effect.equals("evasion")) {
            GameStatus.rivalCreature.hasUsedInvisibility = true;
            System.out.printf("It is now invisible for 1 turn! (%s)\n", rivalMove.flavorText != null ? rivalMove.flavorText : "Evasion buff."); // MODIFIED PRINT
            return;
        }

        if (rivalMove.damage == 0 && rivalMove.effect.equals("def_buff_40_2_turns")) {
            GameStatus.rivalCreature.hasWindBarrierActive = true;
            System.out.printf("A barrier now reduces incoming damage by 40%%! (%s)\n", rivalMove.flavorText != null ? rivalMove.flavorText : "Defense buff."); // MODIFIED PRINT
            return;
        }

        if (rivalMove.damage == 0 && rivalMove.effect.equals("stun")) {
            if (TextAdventureGame.random.nextDouble() < 0.75) {
                GameStatus.playerActiveCreature.isStunned = true;
                System.out.printf("%s is **Stunned**! (%s)\n", GameStatus.playerActiveCreature.name, rivalMove.flavorText != null ? rivalMove.flavorText : "Stun Status."); // MODIFIED PRINT
            } else {
                System.out.printf("%s resisted the stun! (%s)\n", GameStatus.playerActiveCreature.name, rivalMove.flavorText != null ? rivalMove.flavorText : "Stun resisted."); // MODIFIED PRINT
            }
            return;
        }

        if (rivalMove.damage == 0 && rivalMove.effect.equals("self_heal_atk_buff")) {
            GameStatus.rivalCreature.hp = Math.min(GameStatus.rivalCreature.maxHp, GameStatus.rivalCreature.hp + 50);
            GameStatus.rivalCreature.attack *= 1.25;
            System.out.printf("%s healed for 50 HP and its Attack was raised! (%s)\n", GameStatus.rivalCreature.name, rivalMove.flavorText != null ? rivalMove.flavorText : "Heal/Attack Buff."); // MODIFIED PRINT
            return;
        }

        // --- ADDED ALL REMAINING NON-DAMAGE EFFECTS ---
        if (rivalMove.damage == 0 && rivalMove.effect.equals("confusion_40_2_turns")) {
            if (TextAdventureGame.random.nextDouble() < 0.40) {
                GameStatus.playerActiveCreature.isStunned = true; // Simulating confusion as a stun for simplicity
                System.out.printf("%s became confused and will skip its turn! (%s)\n", GameStatus.playerActiveCreature.name, rivalMove.flavorText != null ? rivalMove.flavorText : "Confusion Status.");
            } else {
                System.out.printf("%s resisted the confusion. (%s)\n", GameStatus.playerActiveCreature.name, rivalMove.flavorText != null ? rivalMove.flavorText : "Confusion Status.");
            }
            return;
        }

        if (rivalMove.damage == 0 && rivalMove.effect.equals("miss_chance_50")) {
            System.out.printf("%s is caught in a puzzle illusion (50%% miss chance next turn). (%s)\n", GameStatus.playerActiveCreature.name, rivalMove.flavorText != null ? rivalMove.flavorText : "Evasion Debuff.");
            return;
        }

        if (rivalMove.damage == 0 && rivalMove.effect.equals("sound_immune_shield")) {
            GameStatus.rivalCreature.defenseReductionPercentage = Math.max(-0.20, GameStatus.rivalCreature.defenseReductionPercentage - 0.20); // Placeholder for effect
            System.out.printf("%s is now shielded against Sound attacks. (%s)\n", GameStatus.rivalCreature.name, rivalMove.flavorText != null ? rivalMove.flavorText : "Sound Immunity.");
            return;
        }

        if (rivalMove.damage == 0 && rivalMove.effect.equals("evasion_up_30_3_turns")) {
            GameStatus.rivalCreature.accuracyReductionPercentage = Math.max(-0.30, GameStatus.rivalCreature.accuracyReductionPercentage - 0.30);
            System.out.printf("Evasion increased by 30%% for 3 turns. (%s)\n", rivalMove.flavorText != null ? rivalMove.flavorText : "Evasion Buff.");
            return;
        }

        if (rivalMove.damage == 0 && rivalMove.effect.equals("priority_move")) {
            System.out.printf("It prepared for a swift action. (%s)\n", rivalMove.flavorText != null ? rivalMove.flavorText : "Priority move used.");
            return;
        }

        // --- DAMAGE APPLICATION START ---

        if (!isHit(rivalMove, GameStatus.rivalCreature, GameStatus.playerActiveCreature)) {
            System.out.printf("%s's attack **%s** missed!\n", GameStatus.rivalCreature.name, rivalMove.name); // MODIFIED PRINT
            return;
        }

        double typeMultiplier = GameData.typeEffectiveness.getOrDefault(rivalMove.type, Collections.emptyMap()).getOrDefault(GameStatus.playerActiveCreature.type, 1.0);
        double levelMultiplier = 1 + (GameStatus.rivalCreature.level * 0.1);
        double damage = (TextAdventureGame.random.nextDouble() * rivalMove.damage * 0.5 + rivalMove.damage * 0.5) * typeMultiplier * levelMultiplier;

        if (!rivalMove.effect.equals("percent_hp_damage")) {
            damage *= GameStatus.playerActiveCreature.getCurrentDefenseMultiplier();
        }

        if (GameStatus.playerActiveCreature.hasWindBarrierActive) {
            damage *= 0.6;
            System.out.println(GameStatus.playerActiveCreature.name + "'s **Wind Barrier** absorbed some damage!");
        }

        if (GameStatus.playerActiveCreature.name.equals("Bakunawa") && GameStatus.timeOfDay.equals("night") && GameData.allMoves.get("lunar_fury") != null) {
            damage *= 1.1;
            System.out.println("Bakunawa's Lunar Fury is active! It deals 10% more damage!");
        }

        if (GameStatus.playerActiveCreature.name.equals("Aswang") && GameStatus.timeOfDay.equals("night") && GameData.allMoves.get("night_stalker") != null) {
            GameStatus.playerActiveCreature.speedReductionPercentage = Math.max(-0.10, GameStatus.playerActiveCreature.speedReductionPercentage - 0.10);
            GameStatus.playerActiveCreature.attack *= 1.05;
            System.out.println("Aswang's Night Stalker is active! It's faster and stronger!");
        }

        // APPLY PHYSICAL DAMAGE FROM "YOU DID NOT PASS!" (80 base damage)
        double totalDamage = damage;
        boolean isPhysicalDamageApplied = false;

        if (rivalMove.effect.equals("percent_hp_damage") && rivalMove.damage > 0) {
            // Recalculate physical portion (Move.damage is 80)
            double physicalDamagePortion = (TextAdventureGame.random.nextDouble() * rivalMove.damage * 0.5 + rivalMove.damage * 0.5) * typeMultiplier * levelMultiplier;
            physicalDamagePortion *= GameStatus.playerActiveCreature.getCurrentDefenseMultiplier();

            totalDamage = physicalDamagePortion;
            isPhysicalDamageApplied = true;
        }

        GameStatus.playerActiveCreature.hp -= totalDamage;

        if (rivalMove.damage > 0 || rivalMove.effect.equals("percent_hp_damage")) {
            if (isPhysicalDamageApplied) {
                System.out.printf("%s used %s! It dealt %.0f base physical damage to %s.\n", GameStatus.rivalCreature.name, rivalMove.name, totalDamage, GameStatus.playerActiveCreature.name);
            } else {
                System.out.printf("%s used %s! It dealt %.0f damage to %s.\n", GameStatus.rivalCreature.name, rivalMove.name, totalDamage, GameStatus.playerActiveCreature.name);
            }
        }

        // Post-damage effects
        if (rivalMove.effect.equals("lifesteal_50_double_if_low")) {
            double healAmount = totalDamage * 0.5;
            if (GameStatus.playerActiveCreature.hp < GameStatus.playerActiveCreature.maxHp * 0.30) {
                healAmount *= 2;
            }
            GameStatus.rivalCreature.hp = Math.min(GameStatus.rivalCreature.maxHp, GameStatus.rivalCreature.hp + healAmount);
            System.out.printf("%s healed for %.0f HP from **Blood Drain**!\n", GameStatus.rivalCreature.name, healAmount);
        }

        if (rivalMove.effect.equals("percent_hp_damage")) {
            double flatDamage = GameStatus.playerActiveCreature.maxHp * 0.10;
            GameStatus.playerActiveCreature.hp -= flatDamage;
            System.out.printf("%s lost an additional %.0f Max HP damage! (%s)\n", GameStatus.playerActiveCreature.name, flatDamage, rivalMove.flavorText != null ? rivalMove.flavorText : "Max HP Damage."); // MODIFIED PRINT
        }

        // --- STATUS EFFECTS ON DAMAGE MOVE ---
        if (rivalMove.effect.equals("burn_25_2_turns")) {
            if (TextAdventureGame.random.nextDouble() < 0.25) {
                GameStatus.playerActiveCreature.isUnderBurnEffect = true;
                System.out.printf("It **Burned** %s!\n", GameStatus.playerActiveCreature.name); // MODIFIED PRINT
            }
        } else if (rivalMove.effect.equals("burn_silence_20_2_turns")) {
            if (TextAdventureGame.random.nextDouble() < 0.20) {
                GameStatus.playerActiveCreature.isUnderBurnEffect = true;
                GameStatus.playerActiveCreature.isStunned = true;
                System.out.printf("It **Burned** and **Silenced** %s!\n", GameStatus.playerActiveCreature.name); // MODIFIED PRINT
            }
        } else if (rivalMove.effect.equals("stun_10_per_hit_3_hits") || rivalMove.effect.equals("knock_down_25_1_turn") || rivalMove.effect.equals("charm_35_1_turn") || rivalMove.effect.equals("fear_1_5_seconds")) {
            if (TextAdventureGame.random.nextDouble() < 0.35) {
                GameStatus.playerActiveCreature.isStunned = true;
                System.out.printf("%s is **Stunned** for 1 turn!\n", GameStatus.playerActiveCreature.name); // MODIFIED PRINT
            }
        }

        if (typeMultiplier > 1) {
            System.out.println("It's super effective!");
        } else if (typeMultiplier < 1) {
            System.out.println("It's not very effective...");
        }
    }

    public static void tryToRun(boolean isBossBattle) {
        if (isBossBattle) {
            System.out.println("You can't run from this fight!");
            return;
        }

        if (TextAdventureGame.random.nextDouble() < 0.5) {
            GameStatus.playerRanAway = true;
        } else {
            System.out.println("You couldn't escape!");
        }
    }
}