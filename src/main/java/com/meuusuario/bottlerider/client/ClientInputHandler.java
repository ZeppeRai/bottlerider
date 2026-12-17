package com.meuusuario.bottlerider.client;

import com.meuusuario.bottlerider.Bottlerider;
import com.meuusuario.bottlerider.logic.FullBottleLogic;
import com.meuusuario.bottlerider.network.BottleClickPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.MovementInputUpdateEvent;
import net.neoforged.neoforge.network.PacketDistributor;

/** Eventos de entrada do cliente (bus do jogo). */
@EventBusSubscriber(modid = Bottlerider.MOD_ID, value = Dist.CLIENT)
public final class ClientInputHandler {

    /**
     * Botao esquerdo: avisa o servidor, mas NAO cancela o evento,
     * entao quebrar blocos / atacar continua funcionando normalmente.
     */
    @SubscribeEvent
    public static void onAttackKey(InputEvent.InteractionKeyMappingTriggered event) {
        if (!event.isAttack()) {
            return;
        }
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null && !FullBottleLogic.heldBottles(player).isEmpty()) {
            PacketDistributor.sendToServer(new BottleClickPayload());
        }
    }

    /**
     * Anula a lentidao de "usar item" enquanto chacoalha. O vanilla multiplica o movimento por 0.2
     * logo depois deste evento, entao multiplicamos por 5 antes.
     */
    @SubscribeEvent
    public static void onMovementInput(MovementInputUpdateEvent event) {
        if (event.getEntity() instanceof LocalPlayer player && FullBottleLogic.isShaking(player) && !player.isPassenger()) {
            event.getInput().leftImpulse *= 5.0F;
            event.getInput().forwardImpulse *= 5.0F;
        }
    }

    private ClientInputHandler() {}
}
