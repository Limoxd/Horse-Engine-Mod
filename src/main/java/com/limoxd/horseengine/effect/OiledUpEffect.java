package com.limoxd.horseengine.effect;

import com.limoxd.horseengine.util.HorseEngineSoundEvent;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;


public class OiledUpEffect extends MobEffect {
    public OiledUpEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean isBeneficial() {
        return true;
    }

    @Override
    public boolean applyEffectTick(LivingEntity livingEntity, int amplifier) {
        Level level = livingEntity.getCommandSenderWorld();
        double paX = livingEntity.getX();
        double paY = livingEntity.getY();
        double paZ = livingEntity.getZ();
        double SPX = 0;
        double SPY = 0.05;
        double SPZ = 0;
        level.addParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, paX, paY, paZ, SPX, SPY, SPZ);

        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {return true;}

    @Override
    public void onEffectAdded(LivingEntity entity, int amplifier) {
        entity.playSound(HorseEngineSoundEvent.CAR_ENGINE_START.get(), 1.4f, 1.0f);
        super.onEffectAdded(entity, amplifier);
    }

    @Override
    public void onEffectStarted(LivingEntity entity, int amplifier) {}
}
