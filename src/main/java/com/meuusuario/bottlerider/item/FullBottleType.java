package com.meuusuario.bottlerider.item;

/** Tipos de garrafa. Para adicionar uma nova, basta um novo valor aqui + modelos/texturas. */
public enum FullBottleType {
    RABBIT("rabbit_fullbottle", 1.0F),
    TANK("tank_fullbottle", 0.8F);

    private final String itemName;
    private final float soundPitch;

    FullBottleType(String itemName, float soundPitch) {
        this.itemName = itemName;
        this.soundPitch = soundPitch;
    }

    public String itemName() {
        return itemName;
    }

    public float soundPitch() {
        return soundPitch;
    }
}
