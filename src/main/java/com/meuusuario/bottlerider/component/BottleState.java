package com.meuusuario.bottlerider.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

/** Estado de uma garrafa, guardado como DataComponent no ItemStack. */
public record BottleState(boolean shaken, boolean open) {
    public static final BottleState DEFAULT = new BottleState(false, false);

    public static final Codec<BottleState> CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.BOOL.optionalFieldOf("shaken", false).forGetter(BottleState::shaken),
            Codec.BOOL.optionalFieldOf("open", false).forGetter(BottleState::open)
    ).apply(i, BottleState::new));

    public static final StreamCodec<ByteBuf, BottleState> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, BottleState::shaken,
            ByteBufCodecs.BOOL, BottleState::open,
            BottleState::new);

    public BottleState withShaken(boolean value) {
        return new BottleState(value, open);
    }

    public BottleState withOpen(boolean value) {
        return new BottleState(shaken, value);
    }
}
