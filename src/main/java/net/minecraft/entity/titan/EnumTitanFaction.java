package net.minecraft.entity.titan;


public enum EnumTitanFaction {
    TITAN_LEGION(0, "TitanLegion", 0xFF0000, "For the glory of the Titans!"),
    NATURE_GUARDIANS(1, "NatureGuardian", 0x00FF00, "Nature must be protected!"),
    NETHER_LOYALISTS(2, "NetherLoyalist", 0xFFA500, "Hellfire will purify everything!"),
    VOID_WALKERS(3, "VoidWalker", 0x800080, "The Void will eventually devour everything..."),
    NEUTRAL(4, "Neutrality", 0xFFFFFF, "What do you want to do?");

    public final int id;
    public final String name;
    public final int color;
    public final String greeting;

    EnumTitanFaction(int id, String name, int color, String greeting) {
        this.id = id;
        this.name = name;
        this.color = color;
        this.greeting = greeting;
    }

    public static EnumTitanFaction fromId(int id) {
        for (EnumTitanFaction faction : values()) {
            if (faction.id == id) {
                return faction;
            }
        }
        return NEUTRAL;
    }
}