public interface Accessory extends Item {
    String slot();
    int hpBonus();
    int maxManaBonus();
    int attackBonus();
    int defenseBonus();
    int speedBonus();
    int damageReduction();
}
class BaseAccessory extends BaseItem implements Accessory {

    private String slot;
    private int hpBonus;
    private int maxManaBonus;
    private int attackBonus;
    private int defenseBonus;
    private int speedBonus;
    private int damageReduction;
    protected BaseAccessory(String name, int speedPenalty, String slot, int hpBonus, int maxManaBonus, int attackBonus, int defenseBonus, int speedBonus, int damageReduction) {
        super(name, speedPenalty);
        this.slot = slot;
        this.hpBonus = hpBonus;
        this.maxManaBonus = maxManaBonus;
        this.attackBonus = attackBonus;
        this.defenseBonus = defenseBonus;
        this.speedBonus = speedBonus;
        this.damageReduction = damageReduction;
    }

    public String slot() {
        return slot;
    }

    public int hpBonus() {
        return hpBonus;
    }

    public int maxManaBonus() {
        return maxManaBonus;
    }

    public int attackBonus() {
        return attackBonus;
    }

    public int defenseBonus() {
        return defenseBonus;
    }

    public int speedBonus() {
        return speedBonus;
    }

    public int damageReduction() {
        return damageReduction;
    }

    public void onEquip(RPGCharacter character) {
        BaseRPGCharacter c = (BaseRPGCharacter) character;
        c.changeAccessoryStats(hpBonus, maxManaBonus, attackBonus, defenseBonus, speedBonus - speedPenalty());
    }

    public void onUnequip(RPGCharacter character) {
        BaseRPGCharacter c = (BaseRPGCharacter) character;
        c.changeAccessoryStats(0 - hpBonus, 0 - maxManaBonus, 0 - attackBonus, 0 - defenseBonus, speedPenalty() - speedBonus);
    }

}

interface Armor extends Accessory {
}

class ArmorItem extends BaseAccessory implements Armor {
    public ArmorItem(String name, int hpBonus, int damageReduction, int speedPenalty) {
        super(name, speedPenalty, "ARMOR", hpBonus, 0, 0, 0, 0, damageReduction);
    }
}

interface Necklace extends Accessory {
}

class NecklaceItem extends BaseAccessory implements Necklace {
    public NecklaceItem(String name, int attackBonus, int maxManaBonus, int speedPenalty) {
        super(name, speedPenalty, "NECKLACE",
                0, maxManaBonus, attackBonus, 0, 0, 0);
    }
}

interface Ring extends Accessory {
}

class RingItem extends BaseAccessory implements Ring {
    public RingItem(String name, int speedBonus, int defenseBonus) {
        super(name, 0, "RING", 0, 0, 0, defenseBonus, speedBonus, 0);
    }
}
