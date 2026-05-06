abstract class GameCharacter {
    String name;
    int level;
    int healthPoints;

    GameCharacter(String name, int level, int healthPoints) {
        this.name = name;
        this.level = level;
        this.healthPoints = healthPoints;
    }

    abstract void attack();

    void chooseTarget() {
        System.out.println("Target selected.");
    }

    void animateAttack() {
        System.out.println("Attack animation played.");
    }
}

class Warrior extends GameCharacter {
    String weaponType;

    Warrior(String name, int level, int healthPoints, String weaponType) {
        super(name, level, healthPoints);
        this.weaponType = weaponType;
    }

    @Override
    void attack() {
        System.out.println("Performing melee attack with " + weaponType + ".");
    }
}

class Mage extends GameCharacter {
    String spellType;

    Mage(String name, int level, int healthPoints, String spellType) {
        super(name, level, healthPoints);
        this.spellType = spellType;
    }

    @Override
    void attack() {
        System.out.println("Casting spell: " + spellType + ".");
    }
}

class Archer extends GameCharacter {
    String arrowType;

    Archer(String name, int level, int healthPoints, String arrowType) {
        super(name, level, healthPoints);
        this.arrowType = arrowType;
    }

    @Override
    void attack() {
        System.out.println("Shooting arrow: " + arrowType + ".");
    }
}

// Main class to test
public class GameTest {
    public static void main(String[] args) {
        // Warrior example
        GameCharacter warrior = new Warrior("Conan", 5, 100, "Sword");
        warrior.attack();
        warrior.chooseTarget();
        warrior.animateAttack();

        GameCharacter mage = new Mage("Gandalf", 7, 120, "Fireball");
        mage.attack();
        mage.chooseTarget();
        mage.animateAttack();

        GameCharacter archer = new Archer("Legolas", 8, 110, "Elven Arrow");
        archer.attack();
        archer.chooseTarget();
        archer.animateAttack();
    }
}
