// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common;

public class TitanVars
{
    public static String[] preInit;
    public static String[] postInit;
    
    public static Object getEntityDefaults(final int index, final String entityClassName) {
        switch (entityClassName) {
            case "yeet": {
                switch (index) {
                    case 1: {
                        return Double.MAX_VALUE;
                    }
                    case 2: {
                        return 2.0;
                    }
                    case 3: {
                        return 0.0;
                    }
                    case 4: {
                        return 0.0;
                    }
                    default: {
                        return 20.0;
                    }
                }
            }
            default: {
                return null;
            }
        }
    }
    
    static {
        TitanVars.preInit = new String[] { "Loading The Titans...", "Waking Up The Titans...", "Picking Up The Titans...", "Slapping Awake The Titans...", "Unloading Herobrine...", "Stomping On The Titans...", "Deleting The Dogo...", "Updating Titan.exe...", "Deleting Titan32...", "Dropping The Titans..." };
        TitanVars.postInit = new String[] { "Finished The Titans!", "The Titans Have Arrived!", "The Titans Have Awoken!", "They Have Awoken From Their Slumber!", "Tremble Before The Titans!", "Loaded The Titans!", "Thingy!", "The End Is Here!", "*Motionless Musamu*", "Finished The Titans!  Engender: \"Am I a joke to you?\"", "Witherzilla: \"Balance.  As All Things Should Be...\"", "Executor Dragon: \"I Am Eternal!\"" };
    }
}
