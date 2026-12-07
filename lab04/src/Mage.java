public interface Mage extends RPGCharacter {
    void equipSpellbook(Spellbook spellbook);
    Spellbook equipSpellbook();
}

class MageCharacter extends BaseRPGCharacter implements Mage {
    private Spellbook spellbook;

    public MageCharacter(String name, int level) {
        super(name, level, 70 + 10 * level, 100 + 15 * level, 12 + 3 * level, 4 + level, 10 + level);
    }

    @Override
    public void equipSpellbook(Spellbook spellbook) {
        if (this.spellbook != null) {
            this.spellbook.onUnequip(this);
        }
        this.spellbook = spellbook;
        if (spellbook != null) {
            spellbook.onEquip(this);
            IO.println(name() + " equips " + spellbook.name() + ".");
        }
    }

    @Override
    public Spellbook equipSpellbook() {
        return spellbook;
    }

    @Override
    public boolean canUseSkill() {
        return hp() > 0 && spellbook != null && mana() >= spellbook.manaCost();
    }

    @Override
    public void useSkill(RPGCharacter target) {
        if (!canUseSkill()) {
            IO.println(name() + " cannot use the skill.");
            return;
        }
        spendMana(spellbook.manaCost());
        IO.println(name() + " swings " + spellbook.name() + " at " + target.name() + ".");
        int rawDamage = attack() + spellbook.skillDamageBonus();
        int damageTaken = Math.max(0, rawDamage - target.defense());
        target.takeDamage(damageTaken);
        if (spellbook.healAmount() > 0) {
            heal(spellbook.healAmount());
        }
    }

    @Override
    public void showStatus() {
        super.showStatus();
        IO.println("  spellbook: " + (spellbook == null ? "-" : spellbook.name()));
    }
}
