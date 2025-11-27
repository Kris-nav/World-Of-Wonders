import java.util.*;
import java.util.stream.Collectors;

public class Creature {
    public String name;
    public String type;
    public double hp;
    public double maxHp;
    public int attack;
    public int defense;
    public int level;
    public int xp;
    public int xpToNextLevel;

    // NOTE: ONLY used for RIVAL/BOSS CREATURES (e.g., Khaibalang)
    public int potions;
    public int scrolls;
    public int herbs;
    public int megaPotions;

    public List<Move> moves;
    public Map<String, Integer> skillsByLevel;

    // --- NEW/UPDATED STAT FIELDS ---
    public int baseSpd;
    private double baseAccuracy = 1.0;

    // Temporary Battle Debuffs (reset after battle)
    public double speedReductionPercentage = 0.0; // Changed to public for AttackHandler direct access
    public double accuracyReductionPercentage = 0.0; // Changed to public
    public double defenseReductionPercentage = 0.0; // Changed to public

    // --- EXISTING STAT FIELDS (renamed/updated) ---
    public String age;
    public String habitat;
    public String personality;
    public boolean hasShapeshifted = false;
    public boolean hasUsedInvisibility = false;
    public boolean hasWindBarrierActive = false;
    public boolean isUnderBurnEffect = false;
    public boolean isStunned = false;
    public boolean isFocusLocked = false;

    // --- NEW GETTERS FOR CALCULATED BATTLE STATS ---
    public int getCurrentSpd() {
        return (int) (baseSpd * (1.0 - speedReductionPercentage));
    }

    public double getCurrentAccuracy() {
        return baseAccuracy * (1.0 - accuracyReductionPercentage);
    }

    public double getCurrentDefenseMultiplier() {
        return 1.0 - defenseReductionPercentage;
    }

    public Creature(String name, String type, int level, List<Move> moves,
                    Map<String, Integer> skillsByLevel, int spd, String age, String habitat, String personality, int hp, int attack, int defense, int potions, int scrolls, int herbs) {
        this.name = name;
        this.type = type;
        this.hp = hp;
        this.maxHp = this.hp;
        this.attack = attack;
        this.defense = defense;
        this.level = level;
        this.xp = 0;
        this.xpToNextLevel = 50 + (level - 1) * 10;
        this.potions = potions;
        this.scrolls = scrolls;
        this.herbs = herbs;
        this.megaPotions = 0;
        this.moves = new ArrayList<>();
        for (Move move : moves) {
            this.moves.add(new Move(move.name, move.damage, move.type, move.hitChance, move.maxPp, move.effect, move.flavorText));
        }
        this.skillsByLevel = skillsByLevel;
        this.baseSpd = spd;
        this.age = age;
        this.habitat = habitat;
        this.personality = personality;
    }

    public Creature(Creature other) {
        this.name = other.name;
        this.type = other.type;
        this.hp = other.hp;
        this.maxHp = other.maxHp;
        this.attack = other.attack;
        this.defense = other.defense;
        this.level = other.level;
        this.xp = other.xp;
        this.xpToNextLevel = other.xpToNextLevel;
        this.potions = other.potions;
        this.scrolls = other.scrolls;
        this.herbs = other.herbs;
        this.megaPotions = other.megaPotions;
        this.moves = new ArrayList<>();
        for (Move move : other.moves) {
            this.moves.add(new Move(move.name, move.damage, move.type, move.hitChance, move.maxPp, move.effect, move.flavorText));
        }
        this.skillsByLevel = other.skillsByLevel;
        this.baseSpd = other.baseSpd;
        this.age = other.age;
        this.habitat = other.habitat;
        this.personality = other.personality;
    }

    public void resetBattleStats() {
        this.speedReductionPercentage = 0.0;
        this.accuracyReductionPercentage = 0.0;
        this.defenseReductionPercentage = 0.0;
        this.hasShapeshifted = false;
        this.hasUsedInvisibility = false;
        this.hasWindBarrierActive = false;
        this.isUnderBurnEffect = false;
        this.isStunned = false;
        this.isFocusLocked = false;
    }
}