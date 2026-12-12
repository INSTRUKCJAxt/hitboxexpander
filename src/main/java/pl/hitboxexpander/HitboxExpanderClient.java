package pl.hitboxexpander;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class HitboxExpanderClient implements ClientModInitializer {
	/**
	 * Margines dodawany z każdej strony hitboxa.
	 * Gracz ma szerokość 0.6, więc 0.3 z każdej strony = 1.2 (czyli 2x szerzej).
	 */
	public static final float MARGIN = 0.3f;

	public static boolean enabled = true;
	private static KeyBinding toggleKey;

	@Override
	public void onInitializeClient() {
		toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"key.hitboxexpander.toggle", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_H, "category.hitboxexpander"));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (toggleKey.wasPressed()) {
				enabled = !enabled;
				if (client.player != null) {
					client.player.sendMessage(
							Text.literal("Hitbox Expander: " + (enabled ? "WŁĄCZONY" : "WYŁĄCZONY")), true);
				}
			}
		});
	}
}
