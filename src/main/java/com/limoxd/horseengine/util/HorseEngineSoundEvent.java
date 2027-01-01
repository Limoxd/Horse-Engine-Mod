package com.limoxd.horseengine.util;

import com.limoxd.horseengine.HorseEngines;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class HorseEngineSoundEvent {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, HorseEngines.MODID);

    // CarEngine.wav by prometheus888 -- https://freesound.org/s/458461/ -- License: Creative Commons 0
    public static final DeferredHolder<SoundEvent, SoundEvent> CAR_ENGINE_START = SOUND_EVENTS.register(
            "carengine_start",
            () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(HorseEngines.MODID, "carengine_start")));

    public static void register(IEventBus eventBus){
        SOUND_EVENTS.register(eventBus);
    }
}
