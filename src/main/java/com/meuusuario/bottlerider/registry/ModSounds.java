package com.meuusuario.bottlerider.registry;

import com.meuusuario.bottlerider.Bottlerider;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> REGISTER =
            DeferredRegister.create(Registries.SOUND_EVENT, Bottlerider.MOD_ID);

    public static final DeferredHolder<SoundEvent, SoundEvent> SHAKE = register("fullbottle.shake");
    public static final DeferredHolder<SoundEvent, SoundEvent> CAP_OPEN = register("fullbottle.cap_open");
    public static final DeferredHolder<SoundEvent, SoundEvent> CAP_CLOSE = register("fullbottle.cap_close");

    private static DeferredHolder<SoundEvent, SoundEvent> register(String name) {
        return REGISTER.register(name, () -> SoundEvent.createVariableRangeEvent(Bottlerider.id(name)));
    }

    private ModSounds() {}
}
