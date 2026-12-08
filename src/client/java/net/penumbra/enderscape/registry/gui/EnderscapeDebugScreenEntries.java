package net.penumbra.enderscape.registry.gui;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.components.debug.DebugEntryNoop;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.penumbra.enderscape.Enderscape;
import net.penumbra.enderscape.gui.debug.MusicDebugEntry;
import net.penumbra.enderscape.gui.debug.PlayerAttachmentsDebugEntry;
import net.penumbra.enderscape.gui.debug.PlayerSpeedDebugEntry;
import net.penumbra.enderscape.gui.debug.ServerStructureMusicDebugEntry;

public class EnderscapeDebugScreenEntries {
    public static final ResourceKey<DebugScreenEntry> MUSIC = register(Enderscape.id("music"), new MusicDebugEntry());
    public static final ResourceKey<DebugScreenEntry> PLAYER_SPEED = register(Enderscape.id("player_speed"), new PlayerSpeedDebugEntry());
    public static final ResourceKey<DebugScreenEntry> SERVER_STRUCTURE_MUSIC = register(Enderscape.id("server_structure_music"), new ServerStructureMusicDebugEntry());
    public static final ResourceKey<DebugScreenEntry> PLAYER_ATTACHMENTS = register(Enderscape.id("player_attachments"), new PlayerAttachmentsDebugEntry());

    public static final ResourceKey<DebugScreenEntry> MAGNIA_SPROUT_RANGE = register(Enderscape.id("magnia_sprout_range"), new DebugEntryNoop());

    private static ResourceKey<DebugScreenEntry> register(Identifier id, DebugScreenEntry entry) {
        Registry.register(BuiltInClientRegistries.DEBUG_SCREEN_ENTRY, id, entry);
        return ResourceKey.create(ClientRegistries.DEBUG_SCREEN_ENTRY, id);
    }
}
