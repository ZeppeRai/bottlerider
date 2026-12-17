package com.meuusuario.bottlerider.network;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public final class ModNetwork {
    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(BottleClickPayload.TYPE, BottleClickPayload.STREAM_CODEC, BottleClickPayload::handle);
    }

    private ModNetwork() {}
}
