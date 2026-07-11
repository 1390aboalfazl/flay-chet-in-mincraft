package ir.chets.yourname.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.options.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.LiteralText;
import org.lwjgl.glfw.GLFW;

public class MyClientMod implements ClientModInitializer {

    private static KeyBinding flyKeyBinding;

    @Override
    public void onInitializeClient() {
        // ثبت کلید F برای نسخه 1.14.4
        flyKeyBinding = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.mycustomfly.fly", 
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_F, 
                "category.mycustomfly.general"
        ));

        // بررسی فشرده شدن کلید در تیک‌های بازی
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (flyKeyBinding.wasPressed()) {
                if (client.player != null) {
                    toggleClientFly(client);
                }
            }
        });
    }

    private void toggleClientFly(MinecraftClient client) {
        // بررسی وضعیت پرواز در نسخه 1.14.4
        boolean canFly = client.player.abilities.allowFlying;

        client.player.abilities.allowFlying = !canFly;
        client.player.abilities.flying = !canFly;

        // در نسخه 1.14.4 متد ارسال آپدیت به این صورت است:
        client.player.sendAbilityUpdatePacket();

        // استفاده از LiteralText که مخصوص نسخه‌های قدیمی‌تر است
        if (!canFly) {
            client.player.sendMessage(new LiteralText("§aFly: Enabled"));
        } else {
            client.player.sendMessage(new LiteralText("§cFly: Disabled"));
        }
    }
}