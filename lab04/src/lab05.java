public class lab05 {
    void main(){
        MageCharacter mage = new MageCharacter("Mage", 5);
        KnightCharacter knight = new KnightCharacter("Knight", 5);

        mage.showStatus();
        knight.showStatus();

        ArmorItem armor = new ArmorItem(
                "Iron Armor", 50, 20, 5
        );

        NecklaceItem necklace = new NecklaceItem(
                "Magic Necklace", 10, 30, 2
        );

        RingItem ring = new RingItem(
                "Speed Ring", 10, 5
        );

        SpellbookItem spellbook = new SpellbookItem(
                "Fire Book", 3, 20, 30, 25
        );

        GreatswordItem greatsword = new GreatswordItem(
                "Dragon Sword", 5, 15, 40, 10
        );

        mage.equip(armor);
        mage.equip(necklace);
        mage.equip(ring);

        mage.equipSpellbook(spellbook);
        knight.equipGreatsword(greatsword);

        mage.showStatus();
        knight.showStatus();

        IO.println("Mage can use skill : " + mage.canUseSkill());
        mage.useSkill(knight);

        IO.println("Knight can use skill : " + knight.canUseSkill());
        knight.useSkill(mage);

        mage.unequip("ARMOR");
        mage.unequip("NECKLACE");
        mage.unequip("RING");

        mage.unequip("ARMOR");
        mage.unequip("NECKLACE");
        mage.unequip("RING");
    }
}
