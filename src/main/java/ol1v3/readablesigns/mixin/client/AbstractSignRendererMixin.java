package ol1v3.readablesigns.mixin.client;

//? if >=26.1 {
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.AbstractSignRenderer;
import net.minecraft.client.renderer.blockentity.state.SignRenderState;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.level.block.entity.SignText;
import ol1v3.readablesigns.client.SignTextScaler;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Signs and hanging signs: the text is scaled before the game draws it. The caller restores the pose afterwards. */
@Mixin(AbstractSignRenderer.class)
public abstract class AbstractSignRendererMixin {
    @Shadow @Final private Font font;

    @Inject(method = "submitSignText", at = @At("HEAD"))
    private void readablesigns$fill(SignRenderState state, PoseStack poseStack, SubmitNodeCollector collector, SignText text, CallbackInfo ci) {
        // the same lines the game is about to draw (it keeps them once they are made)
        FormattedCharSequence[] lines = text.getRenderMessages(state.isTextFilteringEnabled, component -> {
            List<FormattedCharSequence> split = this.font.split(component, state.maxTextLineWidth);
            return split.isEmpty() ? FormattedCharSequence.EMPTY : split.get(0);
        });
        SignTextScaler.apply(poseStack, this.font, lines, state.textLineHeight, state.maxTextLineWidth);
    }
}
//?}
