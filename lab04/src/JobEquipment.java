public interface JobEquipment extends Item {
    int manaCost();
    int skillDamageBonus();
}

class BaseJobEquipment extends BaseItem implements JobEquipment {
    private int manaCost;
    private int skillDamageBonus;

    protected BaseJobEquipment(String name, int speedPenalty, int manaCost, int skillDamageBonus) {
        super(name, speedPenalty);
        this.manaCost = manaCost;
        this.skillDamageBonus = skillDamageBonus;
    }

    public int manaCost() {
        return manaCost;
    }

    public int skillDamageBonus() {
        return skillDamageBonus;
    }
}

interface Spellbook extends JobEquipment {
    int healAmount();
}

class SpellbookItem extends BaseJobEquipment implements Spellbook {
    private final int healAmount;

    public SpellbookItem(String name, int speedPenalty, int manaCost, int skillDamageBonus, int healAmount) {
        super(name, speedPenalty, manaCost, skillDamageBonus);
        this.healAmount = healAmount;
    }

    @Override
    public int healAmount() {
        return healAmount;
    }
}

interface Greatsword extends JobEquipment {
    int defensePower();
}

class GreatswordItem extends BaseJobEquipment implements Greatsword {
    private final int defensePower;

    public GreatswordItem(String name, int speedPenalty, int manaCost, int skillDamageBonus, int defensePower) {
        super(name, speedPenalty, manaCost, skillDamageBonus);
        this.defensePower = defensePower;
    }

    @Override
    public int defensePower() {
        return defensePower;
    }
}
