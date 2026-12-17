package com.meuusuario.bottlerider.registry;

import com.meuusuario.bottlerider.Bottlerider;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> REGISTER =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Bottlerider.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = REGISTER.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + Bottlerider.MOD_ID))
                    .icon(() -> new ItemStack(ModItems.RABBIT_FULLBOTTLE.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.RABBIT_FULLBOTTLE.get());
                        output.accept(ModItems.TANK_FULLBOTTLE.get());
                    })
                    .build());

    private ModCreativeTabs() {}
}
