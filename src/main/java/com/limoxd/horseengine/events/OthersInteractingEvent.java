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
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = "horse_engine")
public class OthersInteractingEvent {

    @SubscribeEvent
    public void Interact(PlayerInteractEvent.EntityInteract interaction) {
        if (interaction.getLevel().isClientSide()) {
            return;
        }

        if (!(interaction.getTarget() instanceof Donkey donkey) || !(interaction.getTarget() instanceof Mule mule )) {
            return;
        }

        Player player = interaction.getEntity();

        if (player.getItemInHand(InteractionHand.MAIN_HAND).is(HorseEngineTags.Items.HORSE_DRINKABLE_OIL)) {
            if (interaction.getTarget() instanceof Donkey donkey1){
                player.getItemInHand(InteractionHand.MAIN_HAND).consumeAndReturn(1, donkey1);
            } else if (interaction.getTarget() instanceof Mule mule1) {
                player.getItemInHand(InteractionHand.MAIN_HAND).consumeAndReturn(1, mule1);
            }
        }

        interaction.setCancellationResult(InteractionResult.SUCCESS);
    }
}
