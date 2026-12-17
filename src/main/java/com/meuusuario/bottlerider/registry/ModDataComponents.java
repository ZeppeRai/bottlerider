package com.meuusuario.bottlerider.registry;

import com.meuusuario.bottlerider.Bottlerider;
import com.meuusuario.bottlerider.component.BottleState;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModDataComponents {
    public static final DeferredRegister.DataComponents REGISTER =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, Bottlerider.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<BottleState>> BOTTLE_STATE =
            REGISTER.registerComponentType("bottle_state", builder -> builder
                    .persistent(BottleState.CODEC)
                    .networkSynchronized(BottleState.STREAM_CODEC));

    private ModDataComponents() {}
}
