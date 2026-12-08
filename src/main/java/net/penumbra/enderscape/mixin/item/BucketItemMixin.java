package net.penumbra.enderscape.mixin.item;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluid;
import net.penumbra.enderscape.registry.block.EnderscapeFluids;
import net.penumbra.enderscape.registry.sound.EnderscapeItemSounds;
import net.penumbra.enderscape.registry.tag.EnderscapeFluidTags;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(BucketItem.class)
public abstract class BucketItemMixin extends Item {

    @Shadow
    @Final
    private Fluid content;

    public BucketItemMixin(Properties properties) {
        super(properties);
    }

    @ModifyArg(method = "playEmptySound", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/LevelAccessor;playSound(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V"), index = 2)
    private SoundEvent Enderscape$voidLachrymaEmptySound(SoundEvent sound) {
        return content == EnderscapeFluids.VOID_LACHRYMA ? EnderscapeItemSounds.VOID_LACHRYMA_BUCKET_EMPTY : sound;
    }

    @Definition(id = "contents", field = "Lnet/minecraft/world/item/BucketItem;content:Lnet/minecraft/world/level/material/Fluid;")
    @Definition(id = "WATER", field = "Lnet/minecraft/world/level/material/Fluids;WATER:Lnet/minecraft/world/level/material/FlowingFluid;")
    @Expression("this.contents == WATER")
    @WrapOperation(method = "emptyContents", at = @At(value = "MIXINEXTRAS:EXPRESSION", ordinal = 0))
    private boolean Enderscape$lachrymaEvaporatesInNether(Object left, Object right, Operation<Boolean> original) {
        return original.call(left, right) || left == EnderscapeFluids.VOID_LACHRYMA;
    }
}