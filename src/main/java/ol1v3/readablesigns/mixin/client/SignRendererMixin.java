package ol1v3.readablesigns.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.SignRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import ol1v3.readablesigns.client.SignTextScaler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * The text is scaled right after the game has placed it: the first PoseStack.scale in render is for the board, the
 * second for the text. Before 1.20 a sign has one side, and its line height and width are fixed.
 */
@Mixin(SignRenderer.class)
public abstract class SignRendererMixin {
    @Inject(method = "render(Lnet/minecraft/world/level/block/entity/SignBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V",
        at = @At(value = "INVOKE", shift = At.Shift.AFTER, ordinal = 1, target = "Lcom/mojang/blaze3d/vertex/PoseStack;scale(FFF)V"))
    private void readablesigns$fill(SignBlockEntity sign, float partialTick, PoseStack poseStack, MultiBufferSource buffer,
                                    int packedLight, int packedOverlay, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        Font font = mc.font;
        // the same lines the game is about to draw (it keeps them once they are made)
        Function<Component, FormattedCharSequence> split = component -> {
            List<FormattedCharSequence> parts = font.split(component, SignTextScaler.MAX_WIDTH);
            return parts.isEmpty() ? FormattedCharSequence.EMPTY : parts.get(0);
        };
        //? if >=1.17 {
        FormattedCharSequence[] lines = sign.getRenderMessages(mc.isTextFilteringEnabled(), split);
        //?} else {
        /*FormattedCharSequence[] lines = new FormattedCharSequence[4];
        for (int i = 0; i < lines.length; i++) {
            FormattedCharSequence line = sign.getRenderMessage(i, split);
            lines[i] = line == null ? FormattedCharSequence.EMPTY : line;
        }
        *///?}
        SignTextScaler.apply(poseStack, font, lines, SignTextScaler.LINE_HEIGHT, SignTextScaler.MAX_WIDTH);
    }
}
