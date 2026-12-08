package net.penumbra.enderscape.block.dispenser;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Registry;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.BuiltInRegistries;
import net.penumbra.enderscape.Enderscape;

public class EnderscapeDispenseBehaviorTypes {
    private static void register(String string, MapCodec<? extends DispenseBehavior> behavior) {
        Registry.register(BuiltInRegistries.DISPENSE_BEHAVIOR_TYPE, Enderscape.id(string), behavior);
    }

    static {
        register("lodestone_teleportation", LodestoneTeleportationDispenserBehavior.CODEC);
    }
}
