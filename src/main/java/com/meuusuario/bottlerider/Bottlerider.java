package com.meuusuario.bottlerider;

import com.meuusuario.bottlerider.network.ModNetwork;
import com.meuusuario.bottlerider.registry.ModCreativeTabs;
import com.meuusuario.bottlerider.registry.ModDataComponents;
import com.meuusuario.bottlerider.registry.ModItems;
import com.meuusuario.bottlerider.registry.ModSounds;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Bottlerider.MOD_ID)
public class Bottlerider {
    public static final String MOD_ID = "bottlerider";

    public Bottlerider(IEventBus modBus) {
        ModDataComponents.REGISTER.register(modBus);
        ModItems.REGISTER.register(modBus);
        ModSounds.REGISTER.register(modBus);
        ModCreativeTabs.REGISTER.register(modBus);
        modBus.addListener(ModNetwork::register);
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
