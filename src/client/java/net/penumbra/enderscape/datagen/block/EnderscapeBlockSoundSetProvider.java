package net.penumbra.enderscape.datagen.block;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.penumbra.enderscape.registry.sound.EnderscapeSoundTypes;

import java.util.concurrent.CompletableFuture;

public class EnderscapeBlockSoundSetProvider extends FabricDynamicRegistryProvider {
    public EnderscapeBlockSoundSetProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> future) {
        super(output, future);
    }

    @Override
    protected void configure(HolderLookup.Provider provider, Entries entries) {
        EnderscapeSoundTypes.BLOCK_SOUND_SETS.forEach((key) -> add(provider, entries, key));
    }

    private void add(HolderLookup.Provider provider, Entries entries, ResourceKey<BlockSoundSet> key) {
        entries.add(key, provider.lookupOrThrow(Registries.BLOCK_SOUND_SET).getOrThrow(key).value());
    }

    @Override
    public String getName() {
        return "Block Sound Sets";
    }
}
