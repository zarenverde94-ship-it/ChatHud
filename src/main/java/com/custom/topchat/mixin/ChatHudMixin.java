package com.custom.topchat.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ChatHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatHud.class)
public class ChatHudMixin {

    @Inject(method = "render", at = @At("HEAD"))
    private void moveChatUp(DrawContext context, TextRenderer textRenderer, int currentTick, int mouseX, int mouseY, boolean interactable, boolean bool, CallbackInfo ci) {
        int screenHeight = MinecraftClient.getInstance().getWindow().getScaledHeight();
        context.getMatrices().pushMatrix();
        // Shifts chat from bottom-left up toward the top-left (leaves 60px margin from the top edge)
        context.getMatrices().translate(0.0F, -(screenHeight - 60.0F));
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void restoreChatMatrix(DrawContext context, TextRenderer textRenderer, int currentTick, int mouseX, int mouseY, boolean interactable, boolean bool, CallbackInfo ci) {
        context.getMatrices().popMatrix();
    }
}
