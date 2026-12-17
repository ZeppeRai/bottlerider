package com.meuusuario.bottlerider.logic;

import com.meuusuario.bottlerider.component.BottleState;
import com.meuusuario.bottlerider.item.FullBottleItem;
import com.meuusuario.bottlerider.registry.ModDataComponents;
import com.meuusuario.bottlerider.registry.ModSounds;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/** Regras compartilhadas entre as duas maos (dual wield). Seguro para uso no cliente e no servidor. */
public final class FullBottleLogic {

    public static boolean isBottle(ItemStack stack) {
        return stack.getItem() instanceof FullBottleItem;
    }

    public static BottleState getState(ItemStack stack) {
        return stack.getOrDefault(ModDataComponents.BOTTLE_STATE.get(), BottleState.DEFAULT);
    }

    /** Garrafas na mao principal e/ou secundaria (nessa ordem). */
    public static List<ItemStack> heldBottles(Player player) {
        List<ItemStack> list = new ArrayList<>(2);
        for (InteractionHand hand : InteractionHand.values()) {
            ItemStack stack = player.getItemInHand(hand);
            if (isBottle(stack)) {
                list.add(stack);
            }
        }
        return list;
    }

    public static boolean isDualWielding(Player player) {
        return heldBottles(player).size() == 2;
    }

    /** Jogador esta chacoalhando (segurando botao direito com uma garrafa). Vale para as duas maos. */
    public static boolean isShaking(Player player) {
        return player.isUsingItem() && isBottle(player.getUseItem());
    }

    // ---- Servidor ----

    public static void markAllShaken(Player player) {
        for (ItemStack stack : heldBottles(player)) {
            stack.set(ModDataComponents.BOTTLE_STATE.get(), getState(stack).withShaken(true));
        }
    }

    public static void playShakeSound(Player player) {
        float pitch = 1.0F;
        List<ItemStack> held = heldBottles(player);
        if (!held.isEmpty() && held.get(0).getItem() instanceof FullBottleItem item) {
            pitch = item.type().soundPitch();
        }
        play(player, ModSounds.SHAKE.get(), 0.7F, pitch);
        if (held.size() == 2 && held.get(1).getItem() instanceof FullBottleItem second) {
            // segunda garrafa: som ligeiramente diferente, para o efeito de "duas ao mesmo tempo"
            play(player, ModSounds.SHAKE.get(), 0.6F, second.type().soundPitch() * 1.12F);
        }
    }

    /**
     * Clique esquerdo:
     * - Shift, ou alguma garrafa ja aberta -> fecha e reseta (shaken=false, open=false) em todas.
     * - Caso contrario, abre as garrafas ja chacoalhadas.
     */
    public static void handleLeftClick(Player player) {
        List<ItemStack> held = heldBottles(player);
        if (held.isEmpty()) {
            return;
        }
        boolean anyOpen = held.stream().anyMatch(s -> getState(s).open());
        if (player.isShiftKeyDown() || anyOpen) {
            held.forEach(s -> s.set(ModDataComponents.BOTTLE_STATE.get(), BottleState.DEFAULT));
            play(player, ModSounds.CAP_CLOSE.get(), 0.7F, 1.0F);
            return;
        }
        boolean opened = false;
        for (ItemStack stack : held) {
            BottleState state = getState(stack);
            if (state.shaken()) {
                stack.set(ModDataComponents.BOTTLE_STATE.get(), state.withOpen(true));
                opened = true;
            }
        }
        if (opened) {
            play(player, ModSounds.CAP_OPEN.get(), 0.8F, 1.0F);
        }
    }

    private static void play(Player player, SoundEvent sound, float volume, float pitch) {
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                sound, SoundSource.PLAYERS, volume, pitch);
    }

    private FullBottleLogic() {}
}
