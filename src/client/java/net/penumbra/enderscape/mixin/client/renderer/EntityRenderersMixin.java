package net.penumbra.enderscape.mixin.client.renderer;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.entity.EndermanRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.WritableRegistry;
import net.penumbra.enderscape.config.EnderscapeConfig;
import net.penumbra.enderscape.renderer.entity.enderman.ImprovedEndermanRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(EntityRenderers.class)
public class EntityRenderersMixin {
    @Definition(id = "register", method = "Lnet/minecraft/client/renderer/entity/EntityRenderers;register(Lnet/minecraft/core/Registry;Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/client/renderer/entity/EntityRendererProvider;)Lnet/minecraft/client/renderer/entity/EntityRendererProvider;")
    @Definition(id = "registry", local = @Local(type = WritableRegistry.class, name = "registry", argsOnly = true))
    @Definition(id = "ENDERMAN", field = "Lnet/minecraft/world/entity/EntityTypes;ENDERMAN:Lnet/minecraft/world/entity/EntityType;")
    @Definition(id = "EndermanRenderer", type = EndermanRenderer.class)
    @Expression("register(registry, ENDERMAN, EndermanRenderer::new)")
    @ModifyArg(method = "bootstrap", at = @At("MIXINEXTRAS:EXPRESSION"))
    private static EntityRendererProvider replaceEndermanRenderer(EntityRendererProvider provider) {
        if (EnderscapeConfig.getInstance().endermanUpdateRenderer) {
            return ImprovedEndermanRenderer::new;
        }

        return provider;
    }
}
