public interface RPGCharacter {
    String name();
    int level();
    int hp();
    int maxHp();
    int mana();
    int maxMana();
    int attack();
    int defense();
    int speed();

    void attack(RPGCharacter target);
    void takeDamage(int amount);
    void equip(Accessory accessory);
    void unequip(String slot);

    boolean canUseSkill();
    void useSkill(RPGCharacter target);
    void showStatus();
}

class BaseRPGCharacter implements RPGCharacter {
    private String name;
    private int level;
    private int hp;
    private int maxHp;
    private int mana;
    private int maxMana;
    private int attack;
    private int defense;
    private int speed;

    private Armor armor;
    private Necklace necklace;
    private Ring ring;

    protected BaseRPGCharacter(String name, int level, int maxHp, int maxMana, int attack, int defense, int speed) {
        this.name = name;
        this.level = level;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.maxMana = maxMana;
        this.mana = maxMana;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
    }

    public String name() {
        return name;
    }

    public int level() {
        return level;
    }

    public int hp() {
        return hp;
    }

    public int maxHp() {
        return maxHp;
    }

    public int mana() {
        return mana;
    }

    public int maxMana() {
        return maxMana;
    }

    public int attack() {
        return attack;
    }

    public int defense() {
        return defense;
    }

    public int speed() {
        return speed;
    }

    protected void changeSpeed(int amount) {
        speed += amount;
    }

    protected void changeDefense(int amount) {
        defense += amount;
    }

    protected void changeAccessoryStats(int hp, int mana, int atk, int def, int spd) {

        maxHp += hp;
        this.hp = Math.max(0, Math.min(this.hp + hp, maxHp));

        maxMana += mana;
        this.mana = Math.max(0, Math.min(this.mana + mana, maxMana));

        attack += atk;
        defense += def;
        speed += spd;
    }

    @Override
    public void attack(RPGCharacter target) {
        if (this.hp <= 0) {
            System.out.println(this.name + " Die.");
            return;
        }
        if (this.mana >= 10) {
            IO.println(this.name + " attacks " + target.name() + ".");
            IO.println("Damage : " + this.attack);
            IO.println("use mana : 10");

            this.mana -= 10;

            int damageTaken = Math.max(0, this.attack - target.defense());
            target.takeDamage(damageTaken);
        } else {
            IO.println("Insufficient mana cannot attack.");
        }
    }

    @Override
    public void takeDamage(int damageTaken) {
        int dr = 0;
        if (armor != null) dr += armor.damageReduction();
        if (necklace != null) dr += necklace.damageReduction();
        if (ring != null) dr += ring.damageReduction();
        dr = Math.min(dr, 90);

        int actual = damageTaken * (100 - dr) / 100;

        if (damageTaken > 0) {
            actual = Math.max(1, actual);
        }

        hp = Math.max(0, hp - actual);

        showStatus();
    }

    @Override
    public void equip(Accessory accessory) {

        if (accessory == null) {
            return;
        }

        String slot = accessory.slot();

        if ("ARMOR".equals(slot)) {
            unequip("ARMOR");
            armor = (Armor) accessory;

        } else if ("NECKLACE".equals(slot)) {
            unequip("NECKLACE");
            necklace = (Necklace) accessory;

        } else if ("RING".equals(slot)) {
            unequip("RING");
            ring = (Ring) accessory;

        } else {
            return;
        }

        accessory.onEquip(this);
        IO.println(name + " equips " + accessory.name() + ".");
    }


    @Override
    public void unequip(String slot) {
        if ("ARMOR".equals(slot) && armor != null) {
            Accessory removed = armor;
            armor = null;
            removed.onUnequip(this);
            IO.println(name + " removes " + removed.name() + ".");
        } else if ("NECKLACE".equals(slot) && necklace != null) {
            Accessory removed = necklace;
            necklace = null;
            removed.onUnequip(this);
            IO.println(name + " removes " + removed.name() + ".");
        } else if ("RING".equals(slot) && ring != null) {
            Accessory removed = ring;
            ring = null;
            removed.onUnequip(this);
            IO.println(name + " removes " + removed.name() + ".");
        }
    }

    @Override
    public boolean canUseSkill() {
        return hp > 0 && mana > 0;
    }

    @Override
    public void useSkill(RPGCharacter target) {
        if (!canUseSkill()) {
            IO.println("Cannot use skill.");
            return;
        }
        attack(target);
    }

    @Override
    public void showStatus() {
        int dr = 0;
        if (armor != null) dr += armor.damageReduction();
        if (necklace != null) dr += necklace.damageReduction();
        if (ring != null) dr += ring.damageReduction();
        dr = Math.min(dr, 90);

        IO.println("[" + name + " Lv." + level + "] HP " + hp + "/" + maxHp
                + " | MP " + mana + "/" + maxMana
                + " | ATK " + attack
                + " | DEF " + defense
                + " | SPD " + speed
                + " | DR " + dr + "%"
        );

        StringBuilder worn = new StringBuilder();
        if (armor != null) worn.append(armor.name());
        if (necklace != null) {
            if (worn.length() > 0) worn.append(", ");
            worn.append(necklace.name());
        }
        if (ring != null) {
            if (worn.length() > 0) worn.append(", ");
            worn.append(ring.name());
        }
        IO.println("  accessories: " + (worn.length() == 0 ? "-" : worn));
    }

    protected void heal(int amount) {
        hp = Math.min(maxHp, hp + amount);
        IO.println(name + " recovers " + amount + " HP (HP " + hp + "/" + maxHp + ").");
    }

    protected void spendMana(int cost) {
        mana = Math.max(0, mana - cost);
    }
}
