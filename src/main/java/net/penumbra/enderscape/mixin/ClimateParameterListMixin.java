package net.penumbra.enderscape.mixin;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.DataResult;
import net.minecraft.world.level.biome.Climate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(Climate.ParameterList.class)
public class ClimateParameterListMixin {
    @Inject(method = "validate", at = @At("HEAD"), cancellable = true)
    private static void validationIsForThoseWhoAreAfraidToBeWrong(List<Pair<Climate.ParameterPoint, ?>> values, CallbackInfoReturnable<DataResult<List<Pair<Climate.ParameterPoint, ?>>>> cir) {
        cir.setReturnValue(DataResult.success(values));
    }
}
