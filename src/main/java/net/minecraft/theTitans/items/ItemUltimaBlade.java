// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.util.Vec3;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockGrass;
import net.minecraft.block.IGrowable;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.entity.misc.EntityUrLightning;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.EnumRarity;
import net.minecraft.entity.SharedMonsterAttributes;
import cpw.mods.fml.relauncher.ReflectionHelper;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.world.storage.WorldInfo;
import net.minecraft.world.WorldServer;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.misc.EntityGammaLightning;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.potion.PotionEffect;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.server.MinecraftServer;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.block.BlockOre;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ChatComponentText;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.EntityLivingBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.misc.EntityImmortalItem;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.util.StatCollector;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.item.Item;

public class ItemUltimaBlade extends ItemTitanSword
{
    private int soundType;
    public static ToolMaterial enumToolMaterialUltima;
    
    public ItemUltimaBlade() {
        super("", ItemUltimaBlade.enumToolMaterialUltima, -1, -1);
        this.soundType = 0;
        this.setTextureName(TheTitans.getTextures("ultima_blade"));
        this.setUnlocalizedName("ultima_blade");
    }
    
    @Override
    public String getItemStackDisplayName(final ItemStack stack) {
        return ("" + StatCollector.translateToLocal(this.getUnlocalizedNameInefficiently(stack) + ".name")).trim();
    }
    
    public boolean isItemTool(final ItemStack p_77616_1_) {
        return true;
    }
    
    public boolean func_150897_b(final Block p_150897_1_) {
        return true;
    }
    
    public boolean isDamageable() {
        return false;
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return true;
    }
    
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return new EntityImmortalItem(world, location, itemstack);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(final ItemStack p_77624_1_, final EntityPlayer p_77624_2_, final List p_77624_3_, final boolean p_77624_4_) {
        super.addInformation(p_77624_1_, p_77624_2_, p_77624_3_, p_77624_4_);
        p_77624_3_.add("The ultimate weapon.");
        p_77624_3_.add("Cuts through all defences, even hacks.");
        p_77624_3_.add("Normally owned by Regnator");
    }
    
    public boolean onBlockDestroyed(final ItemStack p_150894_1_, final World p_150894_2_, final Block p_150894_3_, final int p_150894_4_, final int p_150894_5_, final int p_150894_6_, final EntityLivingBase p_150894_7_) {
        return true;
    }
    
    private void giveAdvice(final EntityPlayer player) {
        final List<?> list1 = player.worldObj.getEntitiesWithinAABBExcludingEntity(player, player.boundingBox.expand(16.0, 16.0, 16.0));
        if (list1 != null && !list1.isEmpty()) {
            for (Object o : list1) {
                final Entity entity = (Entity) o;
                if (entity instanceof IMob || entity instanceof EntityPlayer) {
                    if (player.canEntityBeSeen(entity)) {
                        player.addChatMessage(new ChatComponentText("Ultima Blade: \u00A7l\u00A7oThe " + entity.getCommandSenderName() + " is " + player.getDistanceToEntity(entity) + "\u00A7l\u00A7o blocks away from you."));
                    } else {
                        player.addChatMessage(new ChatComponentText("Ultima Blade: \u00A7l\u00A7oAn unseen mob is located out of your \u00A7l\u00A7osight " + player.getDistanceToEntity(entity) + " blocks away from you."));
                        player.addChatMessage(new ChatComponentText("Ultima Blade: \u00A7l\u00A7oThe mob's health: " + ((EntityLivingBase) entity).getHealth() + "/" + ((EntityLivingBase) entity).getMaxHealth()));
                        player.addChatMessage(new ChatComponentText("Ultima Blade: \u00A7l\u00A7oThe mob's name: " + entity.getCommandSenderName()));
                        player.playSound("mob.wither.hurt", 10.0f, (player.getRNG().nextFloat() - player.getRNG().nextFloat()) * 0.2f + 0.5f);
                    }
                }
            }
        }
    }
    
    private void offerAdvice(final EntityPlayer player) {
        final int y = MathHelper.floor_double(player.posY);
        final int x = MathHelper.floor_double(player.posX);
        final int z = MathHelper.floor_double(player.posZ);
        for (int l1 = -8; l1 <= 8; ++l1) {
            for (int i2 = -8; i2 <= 8; ++i2) {
                for (int j = -8; j <= 8; ++j) {
                    final int j2 = x + l1;
                    final int k = y + j;
                    final int m = z + i2;
                    final Block block = player.worldObj.getBlock(j2, k, m);
                    if (block instanceof BlockOre) {
                        player.addChatMessage(new ChatComponentText("Ultima Blade: \u00A7l\u00A7oI sense a " + block.getLocalizedName() + "\u00A7l\u00A7o within atleast " + player.getDistance(j2, k, m) + " blocks of you."));
                        player.playSound("mob.wither.hurt", 10.0f, 0.6f);
                    }
                }
            }
        }
    }
    
    public ItemStack onItemRightClick(final ItemStack p_77659_1_, final World p_77659_2_, final EntityPlayer p_77659_3_) {
        if (p_77659_3_.worldObj.isRemote) {
            if (p_77659_3_.isSneaking()) {
                this.giveAdvice(p_77659_3_);
            }
            else {
                this.offerAdvice(p_77659_3_);
            }
        }
        if (p_77659_3_.inventory.hasItem(TitanItems.optimaAxe)) {
            final WorldServer worldserver = MinecraftServer.getServer().worldServers[0];
            final WorldInfo worldinfo = worldserver.getWorldInfo();
            worldinfo.setRainTime(9999999);
            worldinfo.setThunderTime(1000000);
            worldinfo.setRaining(true);
            worldinfo.setThundering(true);
            final List<?> list = p_77659_3_.worldObj.getEntitiesWithinAABBExcludingEntity(p_77659_3_, p_77659_3_.boundingBox.expand(200.0, 100.0, 200.0));
            if (list != null && !list.isEmpty()) {
                for (Object o : list) {
                    final Entity entity = (Entity) o;
                    if (entity != null && entity.isEntityAlive() && entity instanceof EntityLivingBase && !(entity instanceof EntityTitan) && entity != p_77659_3_) {
                        if (p_77659_2_.isRemote) {
                            ((EntityLivingBase) entity).addPotionEffect(new PotionEffect(ClientProxy.electricJudgment.id, Integer.MAX_VALUE, 19));
                        }
                        entity.addVelocity(-MathHelper.sin(p_77659_3_.rotationYaw * 3.1415927f / 180.0f) * 1.25f, 1.0, MathHelper.cos(p_77659_3_.rotationYaw * 3.1415927f / 180.0f) * 1.25f);
                        entity.attackEntityFrom(DamageSourceExtra.lightningBolt, 49.0f);
                        p_77659_3_.worldObj.addWeatherEffect(new EntityGammaLightning(p_77659_3_.worldObj, entity.posX, entity.posY + entity.height, entity.posZ, p_77659_3_.getRNG().nextFloat(), p_77659_3_.getRNG().nextFloat(), p_77659_3_.getRNG().nextFloat()));
                        entity.attackEntityFrom(DamageSource.causePlayerDamage(p_77659_3_).setDamageBypassesArmor().setDamageIsAbsolute(), 49.0f);
                        if (entity.height >= 6.0f || entity.isEntityInvulnerable()) {
                            entity.setDead();
                            entity.getDataWatcher().updateObject(6, MathHelper.clamp_float(0.0f, 0.0f, ((EntityLivingBase) entity).getMaxHealth()));
                            entity.attackEntityFrom(DamageSource.outOfWorld, Float.MAX_VALUE);
                        }
                    }
                }
            }
        }
        return super.onItemRightClick(p_77659_1_, p_77659_2_, p_77659_3_);
    }
    
    @Override
    public boolean hitEntity(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        attacker.worldObj.getGameRules().setOrCreateGameRule("keepInventory", "true");
        final float extradamage = EnchantmentHelper.func_152377_a(attacker.getHeldItem(), target.getCreatureAttribute());
        final int knockbackAmount = EnchantmentHelper.getKnockbackModifier(attacker, target);
        float bonusdamage = 1.0f;
        if (!TheTitans.isQuackos(target)) {
            target.setFire(Integer.MAX_VALUE);
            if (attacker.worldObj.isRemote) {
                target.addPotionEffect(new PotionEffect(ClientProxy.electricJudgment.id, Integer.MAX_VALUE, 19));
            }
            target.hurtResistantTime = 0;
            if (target instanceof EntityTitan) {
                if (attacker instanceof EntityPlayer) {
                    if (((EntityPlayer)attacker).inventory.hasItem(TitanItems.optimaAxe)) {
                        bonusdamage = this.getDamage() * 10000.0f;
                    }
                    target.attackEntityFrom(DamageSource.causePlayerDamage((EntityPlayer)attacker), this.getTitanDamage());
                    ((EntityTitan)target).hurt(this.getDamage() + extradamage + bonusdamage);
                }
                ((EntityTitan)target).setAttackTarget(attacker);
                ((EntityTitan)target).addTitanVelocity(-MathHelper.sin(attacker.rotationYaw * 3.1415927f / 180.0f) * 3.0f + knockbackAmount, 0.5 + knockbackAmount, MathHelper.cos(attacker.rotationYaw * 3.1415927f / 180.0f) * 3.0f + knockbackAmount);
            }
            else {
                Label_0397: {
                    if (target.height != 50.0f || target.width != 15.0f) {
                        if (!TheTitans.isAnOreSpawnBoss(target)) {
                            break Label_0397;
                        }
                    }
                    try {
                        ReflectionHelper.findField(target.getClass(), new String[] { "hurt_timer" }).setInt(target, 0);
                    }
                    catch (final Exception e) {
                        target.hurtResistantTime = 0;
                    }
                    final double originalHealth = target.getEntityAttribute(SharedMonsterAttributes.maxHealth).getBaseValue();
                    target.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(0.0);
                    target.attackEntityFrom(DamageSourceExtra.causeAntiTitanDamage(attacker).setDamageBypassesArmor().setDamageIsAbsolute(), 40.0f);
                    target.addPotionEffect(new PotionEffect(ClientProxy.death.id, Integer.MAX_VALUE, 19));
                    ++target.deathTime;
                    target.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(originalHealth);
                }
                target.getDataWatcher().updateObject(6, MathHelper.clamp_float(target.getHealth() - this.func_150931_i() - extradamage, 0.0f, target.getMaxHealth()));
                target.motionX = -MathHelper.sin(attacker.rotationYaw * 3.1415927f / 180.0f) * 6.0f + knockbackAmount;
                target.motionY = 6.0 + knockbackAmount;
                target.motionZ = MathHelper.cos(attacker.rotationYaw * 3.1415927f / 180.0f) * 6.0f + knockbackAmount;
                if (!target.isEntityAlive()) {
                    target.onDeath(DamageSource.magic);
                    target.worldObj.setEntityState(target, (byte)3);
                }
            }
        }
        return super.hitEntity(stack, target, attacker);
    }
    
    public EnumRarity getRarity(final ItemStack stack) {
        return TheTitans.titan;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean hasEffect(final ItemStack stack) {
        return true;
    }
    
    @Override
    public void onUsingTick(final ItemStack stack, final EntityPlayer player, final int count) {
        final int sharpness = EnchantmentHelper.getEnchantmentLevel(Enchantment.sharpness.effectId, stack);
        if (sharpness <= 0) {
            stack.addEnchantment(Enchantment.sharpness, 100);
        }
        final int smite = EnchantmentHelper.getEnchantmentLevel(Enchantment.smite.effectId, stack);
        if (smite <= 0) {
            stack.addEnchantment(Enchantment.smite, 100);
        }
        final int bug = EnchantmentHelper.getEnchantmentLevel(Enchantment.baneOfArthropods.effectId, stack);
        if (bug <= 0) {
            stack.addEnchantment(Enchantment.baneOfArthropods, 100);
        }
        final int fire = EnchantmentHelper.getEnchantmentLevel(Enchantment.fireAspect.effectId, stack);
        if (fire <= 0) {
            stack.addEnchantment(Enchantment.fireAspect, 100);
        }
        final int titanslaying = EnchantmentHelper.getEnchantmentLevel(Enchantment.looting.effectId, stack);
        if (titanslaying <= 0) {
            stack.addEnchantment(Enchantment.looting, 100);
        }
    }
    
    @Override
    public void onUpdate(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        if (!stack.hasTagCompound()) {
            stack.setTagCompound(new NBTTagCompound());
        }
        else {
            stack.getTagCompound().setBoolean("Unbreakable", true);
        }
        entityIn.extinguish();
        if (entityIn instanceof EntityPlayer && !worldIn.isRemote) {
            ((EntityPlayer)entityIn).triggerAchievement(TitansAchievments.ultimaBlade);
            if (((EntityPlayer)entityIn).inventory.hasItem(TitanItems.optimaAxe)) {
                if (entityIn.motionY > 1.0 && !entityIn.isDead) {
                    entityIn.motionY /= entityIn.motionY;
                }
                if (!entityIn.onGround && entityIn.motionY < 0.0) {
                    entityIn.motionY *= 0.75;
                }
                if (entityIn.motionX > 1.0 && !entityIn.isDead) {
                    entityIn.motionX = 1.0;
                }
                if (entityIn.motionX < -1.0 && !entityIn.isDead) {
                    entityIn.motionX = -1.0;
                }
                if (entityIn.motionZ > 1.0 && !entityIn.isDead) {
                    entityIn.motionZ = 1.0;
                }
                if (entityIn.motionZ < -1.0 && !entityIn.isDead) {
                    entityIn.motionZ = -1.0;
                }
                if (((EntityPlayer)entityIn).isBlocking()) {
                    entityIn.motionX = 0.0;
                    entityIn.motionY = 0.0;
                    entityIn.motionZ = 0.0;
                    entityIn.posX = entityIn.lastTickPosX;
                    entityIn.posY = entityIn.lastTickPosY;
                    entityIn.posZ = entityIn.lastTickPosZ;
                }
                if (((EntityPlayer)entityIn).getRNG().nextInt(5) == 0) {
                    for (int l = 0; l < 5; ++l) {
                        final int i = MathHelper.floor_double(entityIn.posX + (((EntityPlayer)entityIn).getRNG().nextInt() * 200 - 100));
                        final int j = MathHelper.floor_double(entityIn.posY + (((EntityPlayer)entityIn).getRNG().nextInt() * 100 - 50));
                        final int k = MathHelper.floor_double(entityIn.posZ + (((EntityPlayer)entityIn).getRNG().nextInt() * 200 - 100));
                        final EntityUrLightning entitylightning = new EntityUrLightning(entityIn.worldObj, i, j, k);
                        if (World.doesBlockHaveSolidTopSurface(entityIn.worldObj, i, j - 1, k) && entityIn.worldObj.checkNoEntityCollision(entitylightning.boundingBox) && entityIn.worldObj.getCollidingBoundingBoxes(entitylightning, entitylightning.boundingBox).isEmpty() && !entityIn.worldObj.isAnyLiquid(entitylightning.boundingBox)) {
                            entityIn.worldObj.addWeatherEffect(entitylightning);
                        }
                    }
                }
                final List<?> list = entityIn.worldObj.getEntitiesWithinAABBExcludingEntity(entityIn, entityIn.boundingBox.expand(200.0, 100.0, 200.0));
                if (list != null && !list.isEmpty()) {
                    for (Object o : list) {
                        final Entity entity = (Entity) o;
                        if (entity != null && entity.isEntityAlive() && entity instanceof EntityLivingBase && ((EntityPlayer) entityIn).getRNG().nextInt(entity instanceof EntityTitan ? 10 : 100) == 0 && entity != entityIn && entity.isEntityAlive()) {
                            if (entity instanceof EntityPlayer) {
                                ((EntityPlayer) entity).addChatMessage(new ChatComponentText("\u00A7k" + ((EntityPlayer) entity).getRNG().nextInt(1234567890)));
                                if (((EntityPlayer) entity).inventory.hasItem(TitanItems.optimaAxe)) {
                                    entity.motionX = 0.0;
                                    entity.motionY = 0.0;
                                    entity.motionZ = 0.0;
                                    return;
                                }
                            }
                            final EntityUrLightning lightning = new EntityUrLightning(entity.worldObj, entity.posX, entity.posY, entity.posZ);
                            lightning.copyLocationAndAnglesFrom(entity);
                            entity.worldObj.addWeatherEffect(lightning);
                            if (entity.height >= 6.0f && !(entity instanceof EntityTitan)) {
                                ((EntityLivingBase) entity).setHealth(0.0f);
                            }
                            entity.motionY += 0.5;
                            entity.attackEntityFrom(new EntityDamageSource("playerwithgodpower", entityIn).setDamageAllowedInCreativeMode().setDamageBypassesArmor().setDamageIsAbsolute(), (entity instanceof EntityTitan || entity.height >= 6.0f) ? 20000.0f : 500.0f);
                        }
                    }
                }
            }
        }
        if (entityIn.posY < -45.0) {
            entityIn.motionY += 10.0;
        }
        stack.setStackDisplayName("\u00a7lThe Ultima Blade");
        entityIn.worldObj.spawnParticle("fireworksSpark", entityIn.posX + (((EntityLivingBase)entityIn).getRNG().nextDouble() - 0.5) * entityIn.width, entityIn.posY + ((EntityLivingBase)entityIn).getRNG().nextDouble() * entityIn.height, entityIn.posZ + (((EntityLivingBase)entityIn).getRNG().nextDouble() - 0.5) * entityIn.width, (((EntityLivingBase)entityIn).getRNG().nextDouble() - 0.5) * 2.0, 1.0, (((EntityLivingBase)entityIn).getRNG().nextDouble() - 0.5) * 2.0);
        entityIn.worldObj.spawnParticle("explode", entityIn.posX + (((EntityLivingBase)entityIn).getRNG().nextDouble() - 0.5) * entityIn.width, entityIn.posY + ((EntityLivingBase)entityIn).getRNG().nextDouble() * entityIn.height, entityIn.posZ + (((EntityLivingBase)entityIn).getRNG().nextDouble() - 0.5) * entityIn.width, (((EntityLivingBase)entityIn).getRNG().nextDouble() - 0.5) * 2.0, 1.0, (((EntityLivingBase)entityIn).getRNG().nextDouble() - 0.5) * 2.0);
        if (entityIn instanceof EntityPlayer && !worldIn.isRemote) {
            ((EntityPlayer)entityIn).heal(((EntityPlayer)entityIn).getMaxHealth() * 0.01f);
            if (((EntityPlayer)entityIn).getHealth() >= ((EntityPlayer)entityIn).getMaxHealth() && ((EntityPlayer)entityIn).getAbsorptionAmount() <= ((EntityPlayer)entityIn).getHealth() * 0.75f) {
                ((EntityPlayer)entityIn).setAbsorptionAmount(((EntityPlayer)entityIn).getAbsorptionAmount() + ((EntityPlayer)entityIn).getHealth() * 0.01f);
            }
        }
        super.onUpdate(stack, worldIn, entityIn, itemSlot, isSelected);
    }
    
    @Override
    public boolean onEntitySwing(final EntityLivingBase entityLiving, final ItemStack stack) {
        if (!entityLiving.worldObj.isRemote && entityLiving instanceof EntityPlayer && entityLiving.isSneaking()) {
            final List<?> list = entityLiving.worldObj.getEntitiesWithinAABBExcludingEntity(entityLiving, entityLiving.boundingBox.expand(64.0, 64.0, 64.0));
            if (list != null && !list.isEmpty()) {
                this.soundType = 0;
                entityLiving.playSound("thetitans:titanpunch", 2.0f, 0.5f + entityLiving.getRNG().nextFloat() * 0.25f);
                entityLiving.playSound("random.fizz", 2.0f, 2.0f);
                for (Object o : list) {
                    final Entity entity = (Entity) o;
                    if (entity != null && !(entity instanceof EntityTitan) && !TheTitans.isQuackos(entity)) {
                        entity.attackEntityFrom(DamageSource.outOfWorld, Float.MAX_VALUE);
                        if (entity instanceof EntityLivingBase) {
                            this.hitEntity(stack, (EntityLivingBase) entity, entityLiving);
                            if (this.soundType < 4) {
                                ++this.soundType;
                                entity.playSound("thetitans:slashFlesh", 10.0f, 1.0f);
                            }
                        }
                    }
                }
            }
        }
        if (!entityLiving.worldObj.isRemote && entityLiving instanceof EntityPlayer) {
            ((EntityPlayer)entityLiving).setItemInUse(stack, this.getMaxItemUseDuration(stack));
            for (int i2 = 0; i2 < 24; ++i2) {
                final Vec3 vec3 = entityLiving.getLook(1.0f);
                final double dx = vec3.xCoord * i2;
                final double dy = entityLiving.getEyeHeight() + vec3.yCoord * i2;
                final double dz = vec3.zCoord * i2;
                final int y = MathHelper.floor_double(entityLiving.posY + dy);
                final int x = MathHelper.floor_double(entityLiving.posX + dx);
                final int z = MathHelper.floor_double(entityLiving.posZ + dz);
                if (!entityLiving.worldObj.isAirBlock(x, y, z)) {
                    entityLiving.worldObj.playAuxSFXAtEntity(null, 1012, x, y, z, 0);
                }
                if (!entityLiving.worldObj.isRemote && !entityLiving.worldObj.isAirBlock(x, y, z)) {
                    final Block block = entityLiving.worldObj.getBlock(x, y, z);
                    if ((block instanceof IGrowable && !(block instanceof BlockGrass)) || block.getMaterial() == Material.circuits || block instanceof BlockOre) {
                        entityLiving.worldObj.func_147480_a(x, y, z, true);
                    }
                    else {
                        final int l = entityLiving.worldObj.getBlockMetadata(x, y, z);
                        entityLiving.worldObj.playAuxSFX(2001, x, y, z, Block.getIdFromBlock(block) + (l << 12));
                        final EntityItem entityitem = new EntityItem(entityLiving.worldObj, x, y, z, new ItemStack(Item.getItemFromBlock(block), 1, l));
                        entityLiving.worldObj.spawnEntityInWorld(entityitem);
                        entityLiving.worldObj.setBlockToAir(x, y, z);
                        entityitem.addVelocity(-MathHelper.sin(entityLiving.rotationYaw * 3.1415927f / 180.0f), 0.75, MathHelper.cos(entityLiving.rotationYaw * 3.1415927f / 180.0f));
                    }
                }
            }
        }
        entityLiving.playSound("thetitans:titanSwing", 10.0f, 1.0f);
        if (!entityLiving.worldObj.isRemote) {
            for (int i2 = 0; i2 < 24; ++i2) {
                final Vec3 vec3 = entityLiving.getLook(1.0f);
                final double dx = vec3.xCoord * i2;
                final double dy = entityLiving.getEyeHeight() + vec3.yCoord * i2;
                final double dz = vec3.zCoord * i2;
                final List<?> list2 = entityLiving.worldObj.getEntitiesWithinAABBExcludingEntity(entityLiving, entityLiving.boundingBox.expand(3.0, 3.0, 3.0).offset(dx, dy, dz));
                if (list2 != null && !list2.isEmpty()) {
                    for (Object o : list2) {
                        final Entity entity2 = (Entity) o;
                        if (entity2 instanceof EntityTNTPrimed && !entity2.isEntityInvulnerable()) {
                            entity2.worldObj.newExplosion(entityLiving, entity2.posX, entity2.posY, entity2.posZ, 4.0f, false, false);
                            entity2.setDead();
                        }
                        if (entity2 instanceof EntityFireball && !entity2.isEntityInvulnerable()) {
                            entity2.worldObj.newExplosion(entityLiving, entity2.posX, entity2.posY, entity2.posZ, 0.0f, false, false);
                            entity2.setDead();
                        }
                        if (entity2 instanceof EntityLivingBase && entity2.isEntityAlive() && entity2 != entityLiving) {
                            entity2.setFire(Integer.MAX_VALUE);
                            entityLiving.worldObj.getGameRules().setOrCreateGameRule("keepInventory", "true");
                            final float extradamage = EnchantmentHelper.func_152377_a(entityLiving.getHeldItem(), ((EntityLivingBase) entity2).getCreatureAttribute());
                            EnchantmentHelper.getKnockbackModifier(entityLiving, (EntityLivingBase) entity2);
                            entity2.attackEntityFrom(DamageSourceExtra.causeAntiTitanDamage((Entity) entityLiving), 20000.0f + extradamage);
                            entity2.hurtResistantTime = 0;
                            this.hitEntity(stack, (EntityLivingBase) entity2, entityLiving);
                            if (entity2 instanceof EntityTitan) {
                                ((EntityTitan) entity2).setAttackTarget(entityLiving);
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
    
    @Override
    protected double getRange() {
        return 24.0;
    }
    
    @Override
    protected double getDashSpeed() {
        return 10.0;
    }
    
    public int getUseTime() {
        return 5;
    }
    
    public int getHurtTime() {
        return 0;
    }
    
    @Override
    protected int getMaxUses() {
        return 10;
    }
    
    public float getTitanDamage() {
        return this.getDamage();
    }
    
    static {
        ItemUltimaBlade.enumToolMaterialUltima = EnumHelper.addToolMaterial("Ultima", Integer.MAX_VALUE, 2, 9999999.0f, Float.POSITIVE_INFINITY, 0);
    }
}
