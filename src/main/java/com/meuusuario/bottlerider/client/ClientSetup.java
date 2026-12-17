package com.meuusuario.bottlerider.client;

import com.meuusuario.bottlerider.Bottlerider;
import com.meuusuario.bottlerider.logic.FullBottleLogic;
import com.meuusuario.bottlerider.registry.ModItems;
import net.minecraft.client.renderer.item.ItemProperties;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

/** Registro do lado do cliente (bus do mod). */
@EventBusSubscriber(modid = Bottlerider.MOD_ID, value = Dist.CLIENT)
public final class ClientSetup {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            // Propriedade "bottlerider:open" usada nos "overrides" dos modelos JSON.
            for (var item : new net.minecraft.world.item.Item[]{
                    ModItems.RABBIT_FULLBOTTLE.get(), ModItems.TANK_FULLBOTTLE.get()}) {
                ItemProperties.register(item, Bottlerider.id("open"),
                        (stack, level, entity, seed) -> FullBottleLogic.getState(stack).open() ? 1.0F : 0.0F);
            }
        });
    }

    @SubscribeEvent
    public static void onRegisterClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerItem(new FullBottleClientExtensions(),
                ModItems.RABBIT_FULLBOTTLE.get(), ModItems.TANK_FULLBOTTLE.get());
    }

    private ClientSetup() {}
}
