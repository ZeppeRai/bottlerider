package com.meuusuario.bottlerider.item;

import com.meuusuario.bottlerider.logic.FullBottleLogic;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

public class FullBottleItem extends Item {
    /** Ticks segurando o botao direito ate a garrafa contar como "chacoalhada". */
    public static final int SHAKE_TICKS_REQUIRED = 20;
    /** Intervalo (ticks) entre sons de chacoalhar. */
    public static final int SHAKE_SOUND_INTERVAL = 5;

    private final FullBottleType type;

    public FullBottleItem(FullBottleType type, Properties properties) {
        super(properties);
        this.type = type;
    }

    public FullBottleType type() {
        return type;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 72000;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.NONE;
    }

    @Override
    public void onUseTick(Level level, LivingEntity entity, ItemStack stack, int remainingUseDuration) {
        if (level.isClientSide || !(entity instanceof Player player)) {
            return;
        }
        int used = getUseDuration(stack, entity) - remainingUseDuration;
        if (used % SHAKE_SOUND_INTERVAL == 0) {
            FullBottleLogic.playShakeSound(player);
        }
        if (used == SHAKE_TICKS_REQUIRED) {
            FullBottleLogic.markAllShaken(player);
        }
    }

    // Mudar o DataComponent nao deve causar animacao de "trocar item" nem resetar a quebra de bloco.
    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return slotChanged || oldStack.getItem() != newStack.getItem();
    }

    @Override
    public boolean shouldCauseBlockBreakReset(ItemStack oldStack, ItemStack newStack) {
        return oldStack.getItem() != newStack.getItem();
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        var state = FullBottleLogic.getState(stack);
        tooltip.add(Component.translatable("tooltip.bottlerider.shaken." + state.shaken()));
        tooltip.add(Component.translatable("tooltip.bottlerider.open." + state.open()));
    }
}
