package io.github.shamanalle.multiclicker.compat;

import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundEvents;

/** Interface sounds: {@code SimpleSoundInstance.forUI} takes a registry holder in Minecraft 26.4+. */
public final class Sounds {
    private Sounds() {
    }

    public static SoundInstance click(float pitch, float volume) {
        return SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, pitch, volume);
    }

    /** The chime of a notification. */
    public static SoundInstance notice() {
        return SimpleSoundInstance.forUI(SoundEvents.NOTE_BLOCK_PLING, 1.5F, 0.5F);
    }
}
