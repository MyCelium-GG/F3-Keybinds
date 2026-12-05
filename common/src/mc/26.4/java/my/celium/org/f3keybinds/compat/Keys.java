package my.celium.org.f3keybinds.compat;

import net.minecraft.client.input.KeyEvent;

/** Key events, whose shape differs between Minecraft lines (this copy: 26.4, events also say whether the key repeats). */
public final class Keys {
    private Keys() {
    }

    /** A key press that is not a repeat. */
    public static KeyEvent press(int key, int scancode, int modifiers) {
        return new KeyEvent(key, scancode, modifiers, false);
    }
}
