package net.penumbra.enderscape.mixin.client.renderer;

import com.google.common.reflect.Reflection;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.penumbra.enderscape.registry.renderer.EnderscapeRenderPipelines;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RenderPipelines.class)
public class RenderPipelinesMixin {
    @Inject(method = "<clinit>", at = @At(value = "INVOKE", target = "Ljava/util/Set;copyOf(Ljava/util/Collection;)Ljava/util/Set;", shift = At.Shift.BEFORE))
    private static void initPipelines(CallbackInfo ci) {
        Reflection.initialize(EnderscapeRenderPipelines.class);
    }
}
