package com.limoxd.horseengine.events;

import com.limoxd.horseengine.effect.ModEffects;
import com.limoxd.horseengine.util.HorseEngineTags;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.animal.horse.Donkey;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.animal.horse.Mule;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = "horse_engine")
public class HorseInteractingEvent {

    @SubscribeEvent
    public void Interact(PlayerInteractEvent.EntityInteract interaction) {
        if (interaction.getLevel().isClientSide()) {
            return;
        }

        Player player = interaction.getEntity();
        Level level = interaction.getLevel();

        if(interaction.getTarget() instanceof Mule mule) {
            level.explode(mule, mule.getX(), mule.getY(), mule.getZ(), 2.4f, true, Level.ExplosionInteraction.MOB);
            mule.kill();
        } else if (interaction.getTarget() instanceof Donkey donkey) {
            level.explode(donkey, donkey.getX(), donkey.getY(), donkey.getZ(), 2.4f, true, Level.ExplosionInteraction.MOB);
            donkey.kill();
        }

        if (!(interaction.getTarget() instanceof Horse horse)) {
            return;
        }

        MobEffectInstance instance = new MobEffectInstance(ModEffects.OILED_UP, 6000, 0, true, true, true);

        if (player.getItemInHand(InteractionHand.MAIN_HAND).is(HorseEngineTags.Items.HORSE_DRINKABLE_OIL)) {
            horse.makeSound(SoundEvents.HORSE_EAT);
            player.getItemInHand(InteractionHand.MAIN_HAND).consumeAndReturn(1, horse);
            horse.addEffect(instance);
        }

        interaction.setCancellationResult(InteractionResult.SUCCESS);
    }
}
