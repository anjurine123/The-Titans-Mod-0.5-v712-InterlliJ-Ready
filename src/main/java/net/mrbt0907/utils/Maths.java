// 
// Decompiled by Procyon v0.6.0
// 

package net.mrbt0907.utils;

import java.util.Random;

public class Maths
{
    private static Random random;
    
    public static void updateRandom() {
        updateRandom(new Random());
    }
    
    public static void updateRandom(final Random rand) {
        Maths.random = rand;
    }
    
    public static double growth(final double start, final double rate, final double time) {
        return start * Math.pow(1.0 + rate, time);
    }
    
    public static double mean(final Object... numbers) {
        double mean = 0.0;
        for (Object number : numbers) {
            if (number instanceof Integer) {
                mean += (int) number;
            } else if (number instanceof Long) {
                mean += (long) number;
            } else if (number instanceof Short) {
                mean += (short) number;
            } else if (number instanceof Float) {
                mean += (float) number;
            } else if (number instanceof Double) {
                mean += (double) number;
            }
        }
        return (mean == 0.0) ? 0.0 : (mean / numbers.length);
    }
    
    public static double mean(final double... numbers) {
        double mean = 0.0;
        for (double number : numbers) {
            mean += number;
        }
        return (mean == 0.0) ? 0.0 : (mean / numbers.length);
    }
    
    public static float mean(final float... numbers) {
        float mean = 0.0f;
        for (float number : numbers) {
            mean += number;
        }
        return (mean == 0.0f) ? 0.0f : (mean / numbers.length);
    }
    
    public static int mean(final int... numbers) {
        int mean = 0;
        for (int number : numbers) {
            mean += number;
        }
        return (mean == 0) ? 0 : (mean / numbers.length);
    }
    
    public static boolean chance() {
        return random(1) == 1;
    }
    
    public static boolean chance(final int chance) {
        return random(0, 100) <= chance;
    }
    
    public static boolean chance(final float chance) {
        return random(0.0f, 1.0f) <= chance;
    }
    
    public static boolean chance(final double chance) {
        return random(0.0, 1.0) <= chance;
    }
    
    public static int random(final int integerA) {
        return random(0, integerA);
    }
    
    public static int random(final int integerA, final int integerB) {
        if (integerA >= integerB) {
            return integerA;
        }
        return Maths.random.nextInt(integerB - integerA) + integerA;
    }
    
    public static float random(final float floatA) {
        return random(0.0f, floatA);
    }
    
    public static float random(final float floatA, final float floatB) {
        if (floatA >= floatB) {
            return floatA;
        }
        return Maths.random.nextFloat() * (floatB - floatA) + floatA;
    }
    
    public static double random(final double doubleA) {
        return random(0.0, doubleA);
    }
    
    public static double random(final double doubleA, final double doubleB) {
        if (doubleA >= doubleB) {
            return doubleA;
        }
        return Maths.random.nextDouble() * (doubleB - doubleA) + doubleA;
    }
    
    static {
        Maths.random = new Random();
    }
    
    public static class Vec
    {
        public double vecX;
        public double vecY;
        
        public Vec() {
            this.vecX = 0.0;
            this.vecY = 0.0;
        }
        
        public Vec(final int vecX, final int vecY) {
            this.vecX = 0.0;
            this.vecY = 0.0;
            this.vecX = vecX;
            this.vecY = vecY;
        }
        
        public Vec(final float vecX, final float vecY) {
            this.vecX = 0.0;
            this.vecY = 0.0;
            this.vecX = vecX;
            this.vecY = vecY;
        }
        
        public Vec(final double vecX, final double vecY) {
            this.vecX = 0.0;
            this.vecY = 0.0;
            this.vecX = vecX;
            this.vecY = vecY;
        }
        
        public double distance(final double vecX, final double vecY) {
            return Math.sqrt((this.vecX - vecX) * (this.vecX - vecX) + (this.vecY - vecY) * (this.vecY - vecY));
        }
        
        public double distance(final Vec vector) {
            return this.distance(vector.vecX, vector.vecY);
        }
        
        public double distance(final Vec3 vector) {
            return this.distance(vector.vecX, vector.vecZ);
        }
        
        public double speed() {
            return this.speed(this.vecX, this.vecY);
        }
        
        public double speed(final Vec vector) {
            return this.speed(vector.vecX, vector.vecY);
        }
        
        public double speed(final Vec3 vector) {
            return this.speed(vector.vecX, vector.vecZ);
        }
        
        public double speed(final double motionX, final double motionY) {
            return motionX * motionX + motionY * motionY;
        }
    }
    
    public static class Vec3
    {
        public double vecX;
        public double vecY;
        public double vecZ;
        
        public Vec3() {
            this.vecX = 0.0;
            this.vecY = 0.0;
            this.vecZ = 0.0;
        }
        
        public Vec3(final int vecX, final int vecY, final int vecZ) {
            this.vecX = 0.0;
            this.vecY = 0.0;
            this.vecZ = 0.0;
            this.vecX = vecX;
            this.vecY = vecY;
            this.vecZ = vecZ;
        }
        
        public Vec3(final float vecX, final float vecY, final float vecZ) {
            this.vecX = 0.0;
            this.vecY = 0.0;
            this.vecZ = 0.0;
            this.vecX = vecX;
            this.vecY = vecY;
            this.vecZ = vecZ;
        }
        
        public Vec3(final double vecX, final double vecY, final double vecZ) {
            this.vecX = 0.0;
            this.vecY = 0.0;
            this.vecZ = 0.0;
            this.vecX = vecX;
            this.vecY = vecY;
            this.vecZ = vecZ;
        }
        
        public double distance(final double vecX, final double vecY, final double vecZ) {
            return Math.sqrt((this.vecX - vecX) * (this.vecX - vecX) + (this.vecY - vecY) * (this.vecY - vecY) + (this.vecZ - vecZ) * (this.vecZ - vecZ));
        }
        
        public double distance(final Vec vector) {
            return this.distance(vector.vecX, this.vecY, vector.vecY);
        }
        
        public double distance(final Vec3 vector) {
            return this.distance(vector.vecX, vector.vecY, vector.vecZ);
        }
        
        public double speed() {
            return this.speed(this.vecX, this.vecY, this.vecZ);
        }
        
        public double speed(final Vec vector) {
            return this.speed(vector.vecX, vector.vecY, 0.0);
        }
        
        public double speed(final Vec3 vector) {
            return this.speed(vector.vecX, vector.vecY, vector.vecZ);
        }
        
        public double speed(final double motionX, final double motionY, final double motionZ) {
            return motionX * motionX + motionY * motionY + motionZ * motionZ;
        }
        
        public double speed(final double motionX, final double motionY) {
            return this.speed(motionX, motionY, 0.0);
        }
    }
}
