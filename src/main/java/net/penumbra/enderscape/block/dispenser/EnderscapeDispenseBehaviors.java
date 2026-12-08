package net.penumbra.enderscape.block.dispenser;

import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.dispenser.DropItemDispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.penumbra.enderscape.Enderscape;

import java.util.ArrayList;
import java.util.List;

public class EnderscapeDispenseBehaviors {
    public static final List<ResourceKey<List<DispenseBehavior>>> DISPENSE_BEHAVIORS = new ArrayList<>();

    public static final ResourceKey<List<DispenseBehavior>> MIRROR = register("mirror");

    public static void bootstrap(BootstrapContext<List<DispenseBehavior>> context) {
        context.register(MIRROR, List.of(LodestoneTeleportationDispenserBehavior.INSTANCE));
    }

    private static ResourceKey<List<DispenseBehavior>> register(String name) {
        ResourceKey<List<DispenseBehavior>> key = ResourceKey.create(Registries.DISPENSE_BEHAVIOR, Enderscape.id(name));
        DISPENSE_BEHAVIORS.add(key);
        return key;
    }
}
