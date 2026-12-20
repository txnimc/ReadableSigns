package ol1v3.readablesigns.mixin.client;

//? if <26.1 {
/*import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.SignRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.level.block.entity.SignText;
import ol1v3.readablesigns.client.SignTextScaler;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/^* Signs and hanging signs (which use this renderer too): the text is scaled right after the game has placed it. ^/
@Mixin(SignRenderer.class)
public abstract class SignRendererMixin {
    @Shadow @Final private Font font;

    @Inject(method = "renderSignText", at = @At(value = "INVOKE", shift = At.Shift.AFTER,
        target = "Lnet/minecraft/client/renderer/blockentity/SignRenderer;translateSignText(Lcom/mojang/blaze3d/vertex/PoseStack;ZLnet/minecraft/world/phys/Vec3;)V"))
    private void readablesigns$fill(BlockPos pos, SignText text, PoseStack poseStack, MultiBufferSource buffer, int packedLight,
                                    int lineHeight, int maxWidth, boolean isFrontText, CallbackInfo ci) {
        // the same lines the game is about to draw (it keeps them once they are made)
        FormattedCharSequence[] lines = text.getRenderMessages(Minecraft.getInstance().isTextFilteringEnabled(), component -> {
            List<FormattedCharSequence> split = this.font.split(component, maxWidth);
            return split.isEmpty() ? FormattedCharSequence.EMPTY : split.get(0);
        });
        SignTextScaler.apply(poseStack, this.font, lines, lineHeight, maxWidth);
    }
}
*///?}
