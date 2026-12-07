public interface Knight extends RPGCharacter {
    void equipGreatsword(Greatsword greatsword);
    Greatsword equipGreatsword();
}

class KnightCharacter extends BaseRPGCharacter implements Knight {
    private Greatsword greatsword;

    public KnightCharacter(String name, int level) {
        super(name, level, 120 + 15 * level, 30 + 5 * level, 14 + 3 * level, 10 + 2 * level, 8 + level);
    }

    @Override
    public void equipGreatsword(Greatsword greatsword) {
        if (this.greatsword != null) {
            this.greatsword.onUnequip(this);
        }
        this.greatsword = greatsword;
        if (greatsword != null) {
            greatsword.onEquip(this);
            IO.println(name() + " equips " + greatsword.name() + ".");
        }
    }

    @Override
    public Greatsword equipGreatsword() {
        return greatsword;
    }

    @Override
    public boolean canUseSkill() {
        return hp() > 0 && greatsword != null && mana() >= greatsword.manaCost();
    }

    @Override
    public void useSkill(RPGCharacter target) {
        if (!canUseSkill()) {
            IO.println(name() + " cannot use the skill.");
            return;
        }
        spendMana(greatsword.manaCost());
        IO.println(name() + " swings " + greatsword.name() + " at " + target.name() + ".");
        int rawDamage = attack() + greatsword.skillDamageBonus();
        int damageTaken = Math.max(0, rawDamage - target.defense());
        target.takeDamage(damageTaken);
        if (greatsword.defensePower() > 0) {
            changeDefense(greatsword.defensePower());
        }
    }

    @Override
    public void showStatus() {
        super.showStatus();
        IO.println("  greatsword: " + (greatsword == null ? "-" : greatsword.name()));
    }
}
