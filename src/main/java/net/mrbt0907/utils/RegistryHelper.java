// 
// Decompiled by Procyon v0.6.0
// 

package net.mrbt0907.utils;

import java.util.Set;
import java.util.HashMap;
import java.util.Map;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.block.Block;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;

import java.util.ArrayList;
import java.util.List;

public class RegistryHelper
{
    private final List<IRegistry> list;

    @SafeVarargs
    public RegistryHelper(final DebugExtender debugger, final Class<? extends IRegistry>... registries) {
        this.list = new ArrayList<>();
        for (final Class<? extends IRegistry> registry : registries) {
            if (registry != null) {
                try {
                    this.list.add(registry.newInstance());
                }
                catch (final Exception e) {
                    debugger.fatal("Failed", e);
                }
            }
        }
    }
    
    public void preInit() {
        for (final IRegistry registry : this.list) {
            if (registry != null) {
                registry.preInit();
            }
        }
    }
    
    public void init() {
        for (final IRegistry registry : this.list) {
            if (registry != null) {
                registry.init();
            }
        }
    }
    
    public void postInit() {
        for (final IRegistry registry : this.list) {
            if (registry != null) {
                registry.postInit();
            }
        }
    }
    
    public void update(final Class<? extends IRegistry> clazz) {
        if (clazz != null) {
            for (final IRegistry registry : this.list) {
                if (registry != null && clazz.equals(registry.getClass())) {
                    registry.update();
                }
            }
        }
        else {
            for (final IRegistry registry : this.list) {
                if (registry != null) {
                    registry.update();
                }
            }
        }
    }
    
    public static void register(final Object... objects) {
        for (final Object object : objects) {
            if (object instanceof Item) {
                GameRegistry.registerItem((Item)object, ((Item)object).getUnlocalizedName().substring(5));
            }
            else if (object instanceof Block) {
                GameRegistry.registerBlock((Block)object, ((Block)object).getUnlocalizedName().substring(5));
            }
        }
    }
    
    public static void register(final String oreDictionary, final Object... objects) {
        for (final Object object : objects) {
            if (object instanceof Item) {
                GameRegistry.registerItem((Item)object, ((Item)object).getUnlocalizedName().substring(5));
                OreDictionary.registerOre(oreDictionary, (Item)object);
            }
            else if (object instanceof Block) {
                GameRegistry.registerBlock((Block)object, ((Block)object).getUnlocalizedName().substring(5));
                OreDictionary.registerOre(oreDictionary, (Block)object);
            }
        }
    }
    
    public static class Registry<T, E>
    {
        private final E defaultz;
        private final Map<Object[], E> registry;
        
        public Registry() {
            this.registry = new HashMap<>();
            this.defaultz = null;
        }
        
        public Registry(final E defaultValue) {
            this.registry = new HashMap<>();
            this.defaultz = defaultValue;
        }
        
        public int size() {
            return this.registry.size();
        }
        
        public Set<Map.Entry<Integer, E>> idSet() {
            final Map<Integer, E> entrySet = new HashMap<>();
            for (final Map.Entry<Object[], E> entry : this.registry.entrySet()) {
                entrySet.put((int)entry.getKey()[0], entry.getValue());
            }
            return entrySet.entrySet();
        }
        
        public Set<Map.Entry<T, E>> keySet() {
            final Map<T, E> entrySet = new HashMap<>();
            for (final Map.Entry<Object[], E> entry : this.registry.entrySet()) {
                entrySet.put((T)entry.getKey()[1], entry.getValue());
            }
            return entrySet.entrySet();
        }
        
        public Set<Map.Entry<Object[], E>> entrySet() {
            return this.registry.entrySet();
        }
        
        public E get(final int id) {
            for (final Map.Entry<Object[], E> entry : this.registry.entrySet()) {
                if ((int)entry.getKey()[0] == id) {
                    return entry.getValue();
                }
            }
            return null;
        }
        
        public E get(final T key) {
            for (final Map.Entry<Object[], E> entry : this.registry.entrySet()) {
                if (entry.getKey()[1] == key) {
                    return entry.getValue();
                }
            }
            return null;
        }
        
        public int getID(final T key) {
            for (final Map.Entry<Object[], E> entry : this.registry.entrySet()) {
                if (entry.getKey()[0].equals(key)) {
                    return (int)entry.getKey()[0];
                }
            }
            return -1;
        }
        
        public T getKey(final int id) {
            for (final Map.Entry<Object[], E> entry : this.registry.entrySet()) {
                if ((int)entry.getKey()[0] == id) {
                    return (T)entry.getKey()[1];
                }
            }
            return null;
        }
        
        @SafeVarargs
        public final boolean add(final T... keys) {
            if (keys.length < 1) {
                return false;
            }
            for (final T key : keys) {
                if (key == null) {
                    return false;
                }
                this.registry.put(new Object[] { this.registry.size(), key }, this.defaultz);
            }
            return true;
        }
        
        public boolean set(final int id, final E value) {
            if (id < this.registry.size()) {
                for (final Map.Entry<Object[], E> entry : this.registry.entrySet()) {
                    if ((int)entry.getKey()[0] == id) {
                        this.registry.replace(entry.getKey(), value);
                        return true;
                    }
                }
            }
            return false;
        }
        
        public boolean set(final T key, final E value) {
            for (final Map.Entry<Object[], E> entry : this.registry.entrySet()) {
                if (entry.getKey()[1].equals(key)) {
                    this.registry.replace(entry.getKey(), value);
                    return true;
                }
            }
            return false;
        }
        
        public boolean contains(final T key) {
            for (final Map.Entry<Object[], E> entry : this.registry.entrySet()) {
                if (entry.getKey()[1].equals(key)) {
                    return false;
                }
            }
            return true;
        }
    }
    
    public interface IRegistry
    {
        void preInit();
        
        void init();
        
        void postInit();
        
        void update();
    }
}
