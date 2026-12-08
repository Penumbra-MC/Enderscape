package net.penumbra.enderscape.mixin.block;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.penumbra.enderscape.registry.sound.EnderscapeSoundTypeOverrides;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(BlockBehaviour.class)
public abstract class BlockBehaviourMixin {

    @Inject(at = @At("HEAD"), method = "getSounds", cancellable = true)
    public void getSoundType(BlockState state, CallbackInfoReturnable<Optional<ResourceKey<BlockSoundSet>>> info) {
        var sound = EnderscapeSoundTypeOverrides.getSoundType(state);
        if (sound.isPresent()) {
            info.setReturnValue(sound);
        }
    }
}