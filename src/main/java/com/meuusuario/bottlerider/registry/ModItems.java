package com.meuusuario.bottlerider.registry;

import com.meuusuario.bottlerider.Bottlerider;
import com.meuusuario.bottlerider.component.BottleState;
import com.meuusuario.bottlerider.item.FullBottleItem;
import com.meuusuario.bottlerider.item.FullBottleType;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(Bottlerider.MOD_ID);

    public static final DeferredItem<FullBottleItem> RABBIT_FULLBOTTLE = bottle(FullBottleType.RABBIT);
    public static final DeferredItem<FullBottleItem> TANK_FULLBOTTLE = bottle(FullBottleType.TANK);

    private static DeferredItem<FullBottleItem> bottle(FullBottleType type) {
        return REGISTER.register(type.itemName(), () -> new FullBottleItem(type, new Item.Properties()
                .stacksTo(1)
                .component(ModDataComponents.BOTTLE_STATE.get(), BottleState.DEFAULT)));
    }

    private ModItems() {}
}
