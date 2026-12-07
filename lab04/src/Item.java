public interface Item {
    String name();
    int speedPenalty();

    void onEquip(RPGCharacter character);
    void onUnequip(RPGCharacter character);
}

class BaseItem implements Item {
    private String name;
    private int speedPenalty;

    protected BaseItem(String name, int speedPenalty) {
        this.name = name;
        this.speedPenalty = speedPenalty;
    }

    public String name() {
        return name;
    }

    public int speedPenalty() {
        return speedPenalty;
    }

    public void onEquip(RPGCharacter character) {
        BaseRPGCharacter c = (BaseRPGCharacter) character;
        c.changeSpeed(0 - speedPenalty);
    }

    public void onUnequip(RPGCharacter character) {
        BaseRPGCharacter c = (BaseRPGCharacter) character;
        c.changeSpeed(speedPenalty);
    }
}
