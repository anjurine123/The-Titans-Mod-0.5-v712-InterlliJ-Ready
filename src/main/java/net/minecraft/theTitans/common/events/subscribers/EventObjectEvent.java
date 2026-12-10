// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.events.subscribers;

import cpw.mods.fml.common.eventhandler.Cancelable;
import net.minecraft.theTitans.common.events.EventObject;
import cpw.mods.fml.common.eventhandler.Event;

public class EventObjectEvent extends Event
{
    final EventObject eventObj;
    
    public EventObjectEvent(final EventObject eventObj) {
        this.eventObj = eventObj;
    }
    
    @Cancelable
    public static class EventDead extends EventObjectEvent
    {
        public EventDead(final EventObject eventObj) {
            super(eventObj);
        }
    }
}
