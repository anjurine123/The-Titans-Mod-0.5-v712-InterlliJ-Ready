// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client;

import net.minecraft.entity.misc.*;
import net.minecraft.entity.titan.og.EntityOgSkeletonTitan;
import net.minecraft.theTitans.*;
import net.minecraft.theTitans.client.api.userInterface.TitanBossBarGui;
import net.minecraft.theTitans.client.render.*;
import net.minecraft.entity.orespawnaddon.EntityBurningMobzilla;
import net.minecraft.entity.orespawnaddon.EntityMethuselahKraken;
import net.minecraft.entity.orespawnaddon.EntityOverlordScorpion;
import cpw.mods.fml.common.Loader;
import net.minecraft.entity.titan.EntityWitherzilla;
import net.minecraft.entity.titan.EntityIronGolemTitan;
import net.minecraft.entity.titan.EntityEnderColossus;
import net.minecraft.entity.titan.EntityGhastTitan;
import net.minecraft.entity.titan.EntityGargoyleTitan;
import net.minecraft.entity.titan.EntityBlazeTitan;
import net.minecraft.entity.titan.EntityPigZombieTitan;
import net.minecraft.entity.titan.EntityCreeperTitan;
import net.minecraft.entity.titan.EntitySkeletonTitan;
import net.minecraft.entity.titan.EntityZombieTitan;
import net.minecraft.entity.titan.EntitySpiderTitan;
import net.minecraft.entity.titan.EntityCaveSpiderTitan;
import net.minecraft.entity.titan.EntitySilverfishTitan;
import net.minecraft.entity.titan.EntityMagmaCubeTitan;
import net.minecraft.theTitans.client.models.ModelSlimeTitan;
import net.minecraft.entity.titan.EntitySlimeTitan;
import net.minecraft.entity.titan.EntitySnowGolemTitan;
import net.minecraft.client.renderer.entity.RenderSnowball;
import net.minecraft.entity.projectile.EntityGrowthSerum;
import net.minecraft.entity.projectile.EntityWebShot;
import net.minecraft.entity.titan.EntityTitanSpirit;
import net.minecraft.entity.projectile.EntityLavaSpit;
import net.minecraft.entity.projectile.EntityGargoyleTitanFireball;
import net.minecraft.entity.projectile.EntityTitanFireball;
import net.minecraft.entity.projectile.EntityLightningBall;
import net.minecraft.entity.projectile.EntityProtoBall;
import net.minecraft.entity.titan.EntityTitanPart;
import net.minecraft.entity.projectile.EntitySkeletonTitanGiantArrow;
import net.minecraft.entity.projectile.EntityHarcadiumArrow;
import net.minecraft.entity.titan.og.EntityOgPigZombieTitan;
import net.minecraft.theTitans.client.render.other.*;
import net.minecraft.entity.titan.og.EntityOgZombieTitan;
import net.minecraft.entity.titan.minion.EntityEnderColossusCrystal;
import net.minecraft.entity.titan.EntityGargoyle;
import net.minecraft.entity.titan.minion.EntityWitherzillaMinion;
import net.minecraft.entity.titan.minion.EntityDragonMinion;
import net.minecraft.entity.titan.minion.EntityWitherMinion;
import net.minecraft.client.renderer.entity.RenderGiantZombie;
import net.minecraft.client.model.ModelZombie;
import net.minecraft.entity.titan.minion.EntityGiantZombieBetter;
import net.minecraft.entity.titan.minion.EntityGhastGuard;
import net.minecraft.theTitans.client.render.minions.RenderEndermanMinion;
import net.minecraft.entity.titan.minion.EntityEndermanMinion;
import net.minecraft.theTitans.client.render.minions.RenderGhastMinion;
import net.minecraft.entity.titan.minion.EntityGhastMinion;
import net.minecraft.theTitans.client.render.minions.RenderBlazeMinion;
import net.minecraft.entity.titan.minion.EntityBlazeMinion;
import net.minecraft.theTitans.client.render.minions.RenderPigZombieMinion;
import net.minecraft.entity.titan.minion.EntityPigZombieMinion;
import net.minecraft.theTitans.client.render.minions.RenderCreeperMinion;
import net.minecraft.entity.titan.minion.EntityCreeperMinion;
import net.minecraft.theTitans.client.render.minions.RenderSkeletonMinion;
import net.minecraft.entity.titan.minion.EntitySkeletonMinion;
import net.minecraft.theTitans.client.render.minions.RenderZombieMinion;
import net.minecraft.entity.titan.minion.EntityZombieMinion;
import net.minecraft.theTitans.client.render.minions.RenderSpiderMinion;
import net.minecraft.entity.titan.minion.EntitySpiderMinion;
import net.minecraft.theTitans.client.render.minions.RenderCaveSpiderMinion;
import net.minecraft.entity.titan.minion.EntityCaveSpiderMinion;
import cpw.mods.fml.client.registry.RenderingRegistry;
import net.minecraft.theTitans.client.render.minions.RenderSilverfishMinion;
import net.minecraft.entity.titan.minion.EntitySilverfishMinion;
import net.minecraft.theTitans.common.CommonProxy;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.theTitans.init.TitanRenders;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.theTitans.client.render.items.RenderWitherzillaSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderEnderColossusSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderGhastTitanSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderGargoyleKingSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderUltimaIronGolemTitanSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderSnowGolemTitanSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderWitherSkeletonTitanSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderWitherJockeyTitanSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderBlazeTitanSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderZombiePigmanTitanSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderChargedCreeperTitanSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderCreeperTitanSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderZombieTitanSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderSkeletonTitanSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderSpiderJockeyTitanSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderMagmaCubeTitanSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderSlimeTitanSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderSpiderTitanSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderCaveSpiderTitanSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderOmegafishSpawnEgg;
import net.minecraft.theTitans.client.render.items.RenderOptimaAxe;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.theTitans.client.render.items.RenderUltimaBlade;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.util.ResourceLocation;

public class ClientProxy extends CommonProxy
{
    public static final ResourceLocation titanpotions;
    public static TitanBossBarGui ingameGui;
    
    @Override
    public void preInit(final FMLPreInitializationEvent e) {
        TitanRenders.init();
        super.preInit(e);
    }
    
    @Override
    public void init(final FMLInitializationEvent e) {
        super.init(e);
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent e) {
        super.postInit(e);
    }
    
    public static void generateGiantSmoke(final Entity theEntity, final double posX, final double posY, final double posZ) {
        final double motionX = theEntity.worldObj.rand.nextGaussian() * 0.1;
        final double motionY = theEntity.worldObj.rand.nextGaussian() * 0.1;
        final double motionZ = theEntity.worldObj.rand.nextGaussian() * 0.1;
        final EntityFX greenSmoke = new EntityGiantSmokeFX(theEntity.worldObj, posX, posY, posZ, motionX, motionY, motionZ);
        Minecraft.getMinecraft().effectRenderer.addEffect(greenSmoke);
    }
    
    @Override
    public void registerItemRenderers() {
        MinecraftForgeClient.registerItemRenderer(TitanItems.ultimaBlade, new RenderUltimaBlade());
        MinecraftForgeClient.registerItemRenderer(TitanItems.optimaAxe, new RenderOptimaAxe());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggOmegafish, new RenderOmegafishSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggCaveSpiderTitan, new RenderCaveSpiderTitanSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggSpiderTitan, new RenderSpiderTitanSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggSlimeTitan, new RenderSlimeTitanSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggMagmaCubeTitan, new RenderMagmaCubeTitanSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggSpiderJockeyTitan, new RenderSpiderJockeyTitanSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggSkeletonTitan, new RenderSkeletonTitanSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggZombieTitan, new RenderZombieTitanSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggCreeperTitan, new RenderCreeperTitanSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggChargedCreeperTitan, new RenderChargedCreeperTitanSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggZombiePigmanTitan, new RenderZombiePigmanTitanSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggBlazeTitan, new RenderBlazeTitanSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggWitherJockeyTitan, new RenderWitherJockeyTitanSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggWitherSkeletonTitan, new RenderWitherSkeletonTitanSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggSnowGolemTitan, new RenderSnowGolemTitanSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggUltimaIronGolemTitan, new RenderUltimaIronGolemTitanSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggGargoyleKing, new RenderGargoyleKingSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggGhastTitan, new RenderGhastTitanSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggEnderColossus, new RenderEnderColossusSpawnEgg());
        MinecraftForgeClient.registerItemRenderer(TitanItems.eggWitherzilla, new RenderWitherzillaSpawnEgg());
    }
    
    @Override
    public void registerRenderThings() {
        Minecraft mc = Minecraft.getMinecraft();
        ClientProxy.ingameGui = new TitanBossBarGui(mc);
        MinecraftForge.EVENT_BUS.register(ClientProxy.ingameGui);
        RenderingRegistry.registerEntityRenderingHandler(EntitySilverfishMinion.class, new RenderSilverfishMinion());
        RenderingRegistry.registerEntityRenderingHandler(EntityCaveSpiderMinion.class, new RenderCaveSpiderMinion());
        RenderingRegistry.registerEntityRenderingHandler(EntitySpiderMinion.class, new RenderSpiderMinion());
        RenderingRegistry.registerEntityRenderingHandler(EntityZombieMinion.class, new RenderZombieMinion());
        RenderingRegistry.registerEntityRenderingHandler(EntitySkeletonMinion.class, new RenderSkeletonMinion());
        RenderingRegistry.registerEntityRenderingHandler(EntityCreeperMinion.class, new RenderCreeperMinion());
        RenderingRegistry.registerEntityRenderingHandler(EntityPigZombieMinion.class, new RenderPigZombieMinion());
        RenderingRegistry.registerEntityRenderingHandler(EntityBlazeMinion.class, new RenderBlazeMinion());
        RenderingRegistry.registerEntityRenderingHandler(EntityGhastMinion.class, new RenderGhastMinion());
        RenderingRegistry.registerEntityRenderingHandler(EntityEndermanMinion.class, new RenderEndermanMinion());
        RenderingRegistry.registerEntityRenderingHandler(EntityGhastGuard.class, new RenderGhastGuard());
        RenderingRegistry.registerEntityRenderingHandler(EntityGiantZombieBetter.class, new RenderGiantZombie(new ModelZombie(), 0.5f, 6.0f));
        RenderingRegistry.registerEntityRenderingHandler(EntityWitherMinion.class, new RenderWitherMinion());
        RenderingRegistry.registerEntityRenderingHandler(EntityDragonMinion.class, new RenderDragonMinion());
        RenderingRegistry.registerEntityRenderingHandler(EntityWitherzillaMinion.class, new RenderWitherzillaMinion());
        RenderingRegistry.registerEntityRenderingHandler(EntityWitherTurret.class, new RenderWitherTurret());
        RenderingRegistry.registerEntityRenderingHandler(EntityWitherTurretGround.class, new RenderWitherTurretGround());
        RenderingRegistry.registerEntityRenderingHandler(EntityWitherTurretMortar.class, new RenderWitherTurretMortar());
        RenderingRegistry.registerEntityRenderingHandler(EntitySilverfishOther.class, new RenderSilverfishOther());
        RenderingRegistry.registerEntityRenderingHandler(EntityUndeadOther.class, new RenderUndeadOther());
        RenderingRegistry.registerEntityRenderingHandler(EntityThinUndeadOther.class, new RenderThinUndeadOther());
        RenderingRegistry.registerEntityRenderingHandler(EntityEvilGolem.class, new RenderEvilGolem());
        RenderingRegistry.registerEntityRenderingHandler(EntityMagicUser.class, new RenderSpellcaster());
        RenderingRegistry.registerEntityRenderingHandler(EntityWraith.class, new RenderWraith());
        RenderingRegistry.registerEntityRenderingHandler(EntityEnderSquid.class, new RenderEnderSquid());
        RenderingRegistry.registerEntityRenderingHandler(EntityGargoyle.class, new RenderGargoyle());
        RenderingRegistry.registerEntityRenderingHandler(EntityHarcadiumGolem.class, new RenderHarcadiumGolem());
        RenderingRegistry.registerEntityRenderingHandler(EntityVoidGolem.class, new RenderVoidGolem());
        RenderingRegistry.registerEntityRenderingHandler(EntityEnderColossusCrystal.class, new RenderEnderColossusCrystal());
        RenderingRegistry.registerEntityRenderingHandler(EntityOgZombieTitan.class, new RenderOGZombieTitan());
        RenderingRegistry.registerEntityRenderingHandler(EntityOgPigZombieTitan.class, new RenderOGZombieTitan());
        RenderingRegistry.registerEntityRenderingHandler(EntityOgSkeletonTitan.class, new RenderOGSkeletonTitan());
        RenderingRegistry.registerEntityRenderingHandler(EntityHarcadiumArrow.class, new RenderHarcadiumArrow());
        RenderingRegistry.registerEntityRenderingHandler(EntitySkeletonTitanGiantArrow.class, new RenderGiantArrow());
        RenderingRegistry.registerEntityRenderingHandler(EntityChaff.class, new RenderChaff());
        RenderingRegistry.registerEntityRenderingHandler(EntityXPBomb.class, new RenderXPBomb());
        RenderingRegistry.registerEntityRenderingHandler(EntityItemBomb.class, new RenderItemBomb());
        RenderingRegistry.registerEntityRenderingHandler(EntityTitanPart.class, new RenderTitanPart());
        RenderingRegistry.registerEntityRenderingHandler(EntityGammaLightning.class, new RenderGammaLightning());
        RenderingRegistry.registerEntityRenderingHandler(EntityProtoBall.class, new RenderProtoBall());
        RenderingRegistry.registerEntityRenderingHandler(EntityLightningBall.class, new RenderLightningBall(8.0f));
        RenderingRegistry.registerEntityRenderingHandler(EntityTitanFireball.class, new RenderTitanFireball());
        RenderingRegistry.registerEntityRenderingHandler(EntityGargoyleTitanFireball.class, new RenderGargoyleTitanFireball());
        RenderingRegistry.registerEntityRenderingHandler(EntityLavaSpit.class, new RenderLavaSpit());
        RenderingRegistry.registerEntityRenderingHandler(EntityTitanSpirit.class, new RenderInvisibleEntity());
        RenderingRegistry.registerEntityRenderingHandler(EntityWebShot.class, new RenderWebShot(8.0f));
        RenderingRegistry.registerEntityRenderingHandler(EntityGrowthSerum.class, new RenderSnowball(TitanItems.growthSerum));
        RenderingRegistry.registerEntityRenderingHandler(EntitySnowGolemTitan.class, new RenderSnowGolemTitan());
        RenderingRegistry.registerEntityRenderingHandler(EntitySlimeTitan.class, new RenderSlimeTitan(new ModelSlimeTitan(16), new ModelSlimeTitan(0), 0.25f));
        RenderingRegistry.registerEntityRenderingHandler(EntityMagmaCubeTitan.class, new RenderMagmaCubeTitan());
        RenderingRegistry.registerEntityRenderingHandler(EntitySilverfishTitan.class, new RenderOmegafish());
        RenderingRegistry.registerEntityRenderingHandler(EntityCaveSpiderTitan.class, new RenderCaveSpiderTitan());
        RenderingRegistry.registerEntityRenderingHandler(EntitySpiderTitan.class, new RenderSpiderTitan());
        RenderingRegistry.registerEntityRenderingHandler(EntityZombieTitan.class, new RenderZombieTitan());
        RenderingRegistry.registerEntityRenderingHandler(EntitySkeletonTitan.class, new RenderSkeletonTitan());
        RenderingRegistry.registerEntityRenderingHandler(EntityCreeperTitan.class, new RenderCreeperTitan());
        RenderingRegistry.registerEntityRenderingHandler(EntityPigZombieTitan.class, new RenderZombiePigmanTitan());
        RenderingRegistry.registerEntityRenderingHandler(EntityBlazeTitan.class, new RenderBlazeTitan());
        RenderingRegistry.registerEntityRenderingHandler(EntityGargoyleTitan.class, new RenderGargoyleTitan());
        RenderingRegistry.registerEntityRenderingHandler(EntityGhastTitan.class, new RenderGhastTitan());
        RenderingRegistry.registerEntityRenderingHandler(EntityEnderColossus.class, new RenderEnderColossus());
        RenderingRegistry.registerEntityRenderingHandler(EntityIronGolemTitan.class, new RenderUltimaIronGolemTitan());
        RenderingRegistry.registerEntityRenderingHandler(EntityWitherzilla.class, new RenderWitherzilla());
        if (Loader.isModLoaded("OreSpawn")) {
            RenderingRegistry.registerEntityRenderingHandler(EntityOverlordScorpion.class, new RenderOverlordScorpion());
            RenderingRegistry.registerEntityRenderingHandler(EntityMethuselahKraken.class, new RenderMethuselahKraken());
            RenderingRegistry.registerEntityRenderingHandler(EntityBurningMobzilla.class, new RenderBurningMobzilla());
        }
    }
    
    static {
        titanpotions = new ResourceLocation(TheTitans.getTextures("textures/entities", "effects/titanpotions.png"));
    }
}
