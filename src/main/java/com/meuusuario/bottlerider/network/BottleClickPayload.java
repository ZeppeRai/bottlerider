package com.meuusuario.bottlerider.network;

import com.meuusuario.bottlerider.Bottlerider;
import com.meuusuario.bottlerider.logic.FullBottleLogic;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/** Cliente -> servidor: o jogador apertou o botao esquerdo segurando uma garrafa. Sem dados. */
public record BottleClickPayload() implements CustomPacketPayload {
    public static final Type<BottleClickPayload> TYPE = new Type<>(Bottlerider.id("bottle_click"));
    public static final StreamCodec<ByteBuf, BottleClickPayload> STREAM_CODEC =
            StreamCodec.unit(new BottleClickPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(BottleClickPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> FullBottleLogic.handleLeftClick(context.player()));
    }
}
