package net.penumbra.enderscape.sound;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.Predicate;

public class SoundTypeOverride {
    private final ResourceKey<BlockSoundSet> soundType;
    private final Predicate<BlockState> predicate;

    public SoundTypeOverride(ResourceKey<BlockSoundSet> soundType, Predicate<BlockState> predicate) {
        this.soundType = soundType;
        this.predicate = predicate;
    }

    public ResourceKey<BlockSoundSet> getSoundType() {
        return soundType;
    }

    public boolean applies(BlockState block) {
        return predicate.test(block);
    }
}