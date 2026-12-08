package net.penumbra.enderscape.datagen.block;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.penumbra.enderscape.block.dispenser.EnderscapeDispenseBehaviors;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class EnderscapeDispenseBehaviorProvider extends FabricDynamicRegistryProvider {
    public EnderscapeDispenseBehaviorProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> future) {
        super(output, future);
    }

    @Override
    protected void configure(HolderLookup.Provider provider, Entries entries) {
        EnderscapeDispenseBehaviors.DISPENSE_BEHAVIORS.forEach((key) -> add(provider, entries, key));
    }

    private void add(HolderLookup.Provider provider, Entries entries, ResourceKey<List<DispenseBehavior>> key) {
        entries.add(key, provider.lookupOrThrow(Registries.DISPENSE_BEHAVIOR).getOrThrow(key).value());
    }

    @Override
    public String getName() {
        return "Dispense Behaviors";
    }
}
