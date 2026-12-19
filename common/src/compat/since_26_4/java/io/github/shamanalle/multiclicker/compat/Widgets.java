package io.github.shamanalle.multiclicker.compat;

import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;

/** Vanilla widget and text calls that were renamed or changed between Minecraft versions. */
public final class Widgets {
    private Widgets() {
    }

    public static void focus(EditBox box, boolean focused) {
        box.setFocused(focused);
    }

    public static int x(AbstractWidget widget) {
        return widget.getX();
    }

    public static int y(AbstractWidget widget) {
        return widget.getY();
    }

    public static boolean visible(AbstractWidget widget) {
        return widget.isVisible();
    }

    /** Plain string content of a {@link FormattedText} (the no-arg {@code getString()} was removed in 26.4). */
    public static String text(FormattedText text) {
        return text.getString(Integer.MAX_VALUE);
    }

    /** The grey text shown while the box is empty. */
    public static void hint(EditBox box, Component hint) {
        box.setHint(hint);
    }
}
