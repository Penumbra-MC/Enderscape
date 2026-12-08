package net.penumbra.enderscape.registry.sound;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.sounds.BlockSoundCollection;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.penumbra.enderscape.Enderscape;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import static net.penumbra.enderscape.Enderscape.id;

public class EnderscapeSoundTypes {
    public static final List<ResourceKey<BlockSoundSet>> BLOCK_SOUND_SETS = new ArrayList<>();

    public static final ResourceKey<BlockSoundSet> ALLURING_MAGNIA = createKeyAndRegisterSoundEvents("alluring_magnia");
    public static final ResourceKey<BlockSoundSet> BLINKLAMP = createKeyAndRegisterSoundEvents("blinklamp");
    public static final ResourceKey<BlockSoundSet> BLINKLIGHT_VINES = createKeyAndRegisterSoundEvents("blinklight_vines");
    public static final ResourceKey<BlockSoundSet> BLISTERED_MAGNIA = createKeyAndRegisterSoundEvents("blistered_magnia");
    public static final ResourceKey<BlockSoundSet> BULB_FLOWER = createKeyAndRegisterSoundEvents("bulb_flower");
    public static final ResourceKey<BlockSoundSet> BULB_LANTERN = createKeyAndRegisterSoundEvents("bulb_lantern");
    public static final ResourceKey<BlockSoundSet> CELESTIAL_BRICKS = createKeyAndRegisterSoundEvents("celestial_bricks");
    public static final ResourceKey<BlockSoundSet> CELESTIAL_CAP = createKeyAndRegisterSoundEvents("celestial_cap");
    public static final ResourceKey<BlockSoundSet> CELESTIAL_CHANTERELLE = createKeyAndRegisterSoundEvents("celestial_chanterelle");
    public static final ResourceKey<BlockSoundSet> CELESTIAL_GROWTH = createKeyAndRegisterSoundEvents("celestial_growth");
    public static final ResourceKey<BlockSoundSet> CELESTIAL_HANGING_SIGN = createKeyAndRegisterSoundEvents("celestial_hanging_sign");
    public static final ResourceKey<BlockSoundSet> CELESTIAL_OVERGROWTH = createKeyAndRegisterSoundEvents("celestial_overgrowth");
    public static final ResourceKey<BlockSoundSet> CELESTIAL_PLANKS = createKeyAndRegisterSoundEvents("celestial_planks");
    public static final ResourceKey<BlockSoundSet> CELESTIAL_STEM = createKeyAndRegisterSoundEvents("celestial_stem");
    public static final ResourceKey<BlockSoundSet> CHORUS_CAKE_ROLL = createKeyAndRegisterSoundEvents("chorus_cake_roll");
    public static final ResourceKey<BlockSoundSet> CHORUS_FLOWER = createKeyAndRegisterSoundEvents("chorus_flower");
    public static final ResourceKey<BlockSoundSet> CHORUS_PLANT = createKeyAndRegisterSoundEvents("chorus_plant");
    public static final ResourceKey<BlockSoundSet> CHORUS_SPROUTS = createKeyAndRegisterSoundEvents("chorus_sprouts");
    public static final ResourceKey<BlockSoundSet> CORRUPT_GROWTH = createKeyAndRegisterSoundEvents("corrupt_growth");
    public static final ResourceKey<BlockSoundSet> CORRUPT_OVERGROWTH = createKeyAndRegisterSoundEvents("corrupt_overgrowth");
    public static final ResourceKey<BlockSoundSet> DRIFT_JELLY_BLOCK = createKeyAndRegisterSoundEvents("drift_jelly");
    public static final ResourceKey<BlockSoundSet> DRY_END_GROWTH = createKeyAndRegisterSoundEvents("dry_end_growth");
    public static final ResourceKey<BlockSoundSet> DUSK_PURPUR = createKeyAndRegisterSoundEvents("dusk_purpur");
    public static final ResourceKey<BlockSoundSet> END_GATEWAY = createKeyAndRegisterSoundEvents("end_gateway");
    public static final ResourceKey<BlockSoundSet> END_HAVEN_CORE = createKeyAndRegisterSoundEvents("end_haven_core");
    public static final ResourceKey<BlockSoundSet> END_LAMP = createKeyAndRegisterSoundEvents("end_lamp");
    public static final ResourceKey<BlockSoundSet> END_PORTAL = createKeyAndRegisterSoundEvents("end_portal");
    public static final ResourceKey<BlockSoundSet> END_PORTAL_FRAME = createKeyAndRegisterSoundEvents("end_portal_frame");
    public static final ResourceKey<BlockSoundSet> END_ROD = createKeyAndRegisterSoundEvents("end_rod");
    public static final ResourceKey<BlockSoundSet> END_STONE = createKeyAndRegisterSoundEvents("end_stone");
    public static final ResourceKey<BlockSoundSet> END_STONE_BRICKS = createKeyAndRegisterSoundEvents("end_stone_bricks");
    public static final ResourceKey<BlockSoundSet> END_VAULT = createKeyAndRegisterSoundEvents("end_vault");
    public static final ResourceKey<BlockSoundSet> ETCHED_MAGNIA = createKeyAndRegisterSoundEvents("etched_magnia");
    public static final ResourceKey<BlockSoundSet> PURUBERRY_BLOCK = createKeyAndRegisterSoundEvents("puruberry_block");
    public static final ResourceKey<BlockSoundSet> PURUBERRY_VINE = createKeyAndRegisterSoundEvents("puruberry_vine");
    public static final ResourceKey<BlockSoundSet> PURUBERRY_FLOWER = createKeyAndRegisterSoundEvents("puruberry_flower");
    public static final ResourceKey<BlockSoundSet> KURODITE = createKeyAndRegisterSoundEvents("kurodite");
    public static final ResourceKey<BlockSoundSet> KURODITE_BRICKS = createKeyAndRegisterSoundEvents("kurodite_bricks");
    public static final ResourceKey<BlockSoundSet> MAGNIA_RADIO = createKeyAndRegisterSoundEvents("magnia_radio");
    public static final ResourceKey<BlockSoundSet> MIRESTONE = createKeyAndRegisterSoundEvents("mirestone");
    public static final ResourceKey<BlockSoundSet> MIRESTONE_BRICKS = createKeyAndRegisterSoundEvents("mirestone_bricks");
    public static final ResourceKey<BlockSoundSet> MIRESTONE_NEBULITE_ORE = createKeyAndRegisterSoundEvents("mirestone_nebulite_ore");
    public static final ResourceKey<BlockSoundSet> MIRESTONE_SHADOLINE_ORE = createKeyAndRegisterSoundEvents("mirestone_shadoline_ore");
    public static final ResourceKey<BlockSoundSet> MURUBLIGHT_BRICKS = createKeyAndRegisterSoundEvents("murublight_bricks");
    public static final ResourceKey<BlockSoundSet> MURUBLIGHT_CAP = createKeyAndRegisterSoundEvents("murublight_cap");
    public static final ResourceKey<BlockSoundSet> MURUBLIGHT_HANGING_SIGN = createKeyAndRegisterSoundEvents("murublight_hanging_sign");
    public static final ResourceKey<BlockSoundSet> MURUBLIGHT_PLANKS = createKeyAndRegisterSoundEvents("murublight_planks");
    public static final ResourceKey<BlockSoundSet> MURUBLIGHT_BRACKET = createKeyAndRegisterSoundEvents("murublight_bracket");
    public static final ResourceKey<BlockSoundSet> MURUBLIGHT_STEM = createKeyAndRegisterSoundEvents("murublight_stem");
    public static final ResourceKey<BlockSoundSet> NEBULITE_BLOCK = createKeyAndRegisterSoundEvents("nebulite_block");
    public static final ResourceKey<BlockSoundSet> NEBULITE_ORE = createKeyAndRegisterSoundEvents("nebulite_ore");
    public static final ResourceKey<BlockSoundSet> PURPUR = createKeyAndRegisterSoundEvents("purpur");
    public static final ResourceKey<BlockSoundSet> POLARIZED_MAGNIA = createKeyAndRegisterSoundEvents("polarized_magnia");
    public static final ResourceKey<BlockSoundSet> REPULSIVE_MAGNIA = createKeyAndRegisterSoundEvents("repulsive_magnia");
    public static final ResourceKey<BlockSoundSet> SHADOLINE = createKeyAndRegisterSoundEvents("shadoline");
    public static final ResourceKey<BlockSoundSet> SHADOLINE_ORE = createKeyAndRegisterSoundEvents("shadoline_ore");
    public static final ResourceKey<BlockSoundSet> SHULKER_BOX = createKeyAndRegisterSoundEvents("shulker");
    public static final ResourceKey<BlockSoundSet> VEILED_END_STONE = createKeyAndRegisterSoundEvents("veiled_end_stone");
    public static final ResourceKey<BlockSoundSet> VEILED_HANGING_SIGN = createKeyAndRegisterSoundEvents("veiled_hanging_sign");
    public static final ResourceKey<BlockSoundSet> VEILED_LEAVES = createKeyAndRegisterSoundEvents("veiled_leaves");
    public static final ResourceKey<BlockSoundSet> VEILED_LOG = createKeyAndRegisterSoundEvents("veiled_log");
    public static final ResourceKey<BlockSoundSet> VEILED_PLANKS = createKeyAndRegisterSoundEvents("veiled_planks");
    public static final ResourceKey<BlockSoundSet> VERADITE = createKeyAndRegisterSoundEvents("veradite");
    public static final ResourceKey<BlockSoundSet> VERADITE_BRICKS = createKeyAndRegisterSoundEvents("veradite_bricks");
    public static final ResourceKey<BlockSoundSet> VOID_SHALE = createKeyAndRegisterSoundEvents("void_shale");
    public static final ResourceKey<BlockSoundSet> WISP_FLOWER = createKeyAndRegisterSoundEvents("wisp_flower");
    public static final ResourceKey<BlockSoundSet> WISP_GROWTH = createKeyAndRegisterSoundEvents("wisp_growth");


    public static void bootstrap(BootstrapContext<BlockSoundSet> context) {
        registerBlockSoundSet(context, ALLURING_MAGNIA, 1, 1.2F);
        registerBlockSoundSet(context, BLINKLAMP, 1, 1.2F);
        registerBlockSoundSet(context, BLINKLIGHT_VINES, 1, 1.2F);
        registerBlockSoundSet(context, BLISTERED_MAGNIA, 1, 1.2F);
        registerBlockSoundSet(context, BULB_FLOWER, 1, 1.2F);
        registerBlockSoundSet(context, BULB_LANTERN, 1, 1.2F);
        registerBlockSoundSet(context, CELESTIAL_BRICKS, 0.8F, 1.2F);
        registerBlockSoundSet(context, CELESTIAL_CAP, 0.8F, 1.2F);
        registerBlockSoundSet(context, CELESTIAL_CHANTERELLE, 1, 1.2F);
        registerBlockSoundSet(context, CELESTIAL_GROWTH, 0.5F, 1);
        registerBlockSoundSet(context, CELESTIAL_HANGING_SIGN, 0.8F, 1.2F);
        registerBlockSoundSet(context, CELESTIAL_OVERGROWTH, 1, 1.1F);
        registerBlockSoundSet(context, CELESTIAL_PLANKS, 1, 1);
        registerBlockSoundSet(context, CELESTIAL_STEM, 1, 1);
        registerBlockSoundSet(context, CHORUS_CAKE_ROLL, 1, 1.2F);
        registerBlockSoundSet(context, CHORUS_FLOWER, 1, 1.15F);
        registerBlockSoundSet(context, CHORUS_PLANT, 1, 1.15F);
        registerBlockSoundSet(context, CHORUS_SPROUTS, 1, 1.15F);
        registerBlockSoundSet(context, CORRUPT_GROWTH, 0.5F, 1);
        registerBlockSoundSet(context, CORRUPT_OVERGROWTH, 1, 1.1F);
        registerBlockSoundSet(context, DRIFT_JELLY_BLOCK, 1, 1);
        registerBlockSoundSet(context, DRY_END_GROWTH, 1, 1.15F);
        registerBlockSoundSet(context, DUSK_PURPUR, 0.7F, 1.1F);
        registerBlockSoundSet(context, END_GATEWAY, 1, 1F);
        registerBlockSoundSet(context, END_HAVEN_CORE, 1, 1.2F);
        registerBlockSoundSet(context, END_LAMP, 1, 1.3F);
        registerBlockSoundSet(context, END_PORTAL, 1, 1F);
        registerBlockSoundSet(context, END_PORTAL_FRAME, 1, 1.2F);
        registerBlockSoundSet(context, END_ROD, 1, 1.3F);
        registerBlockSoundSet(context, END_STONE, 1, 1.3F);
        registerBlockSoundSet(context, END_STONE_BRICKS, 1, 1);
        registerBlockSoundSet(context, END_VAULT, 1, 1.2F);
        registerBlockSoundSet(context, ETCHED_MAGNIA, 1, 1.2F);
        registerBlockSoundSet(context, PURUBERRY_BLOCK, 1, 1.2F);
        registerBlockSoundSet(context, PURUBERRY_VINE, 1, 0.9F);
        registerBlockSoundSet(context, PURUBERRY_FLOWER, 1, 0.9F);
        registerBlockSoundSet(context, KURODITE, 1, 1.0F);
        registerBlockSoundSet(context, KURODITE_BRICKS, 1, 1.0F);
        registerBlockSoundSet(context, MAGNIA_RADIO, 1, 1.2F);
        registerBlockSoundSet(context, MIRESTONE, 1, 1);
        registerBlockSoundSet(context, MIRESTONE_BRICKS, 1, 1);
        registerBlockSoundSet(context, MIRESTONE_NEBULITE_ORE, 1, 1.3F);
        registerBlockSoundSet(context, MIRESTONE_SHADOLINE_ORE, 1, 1);
        registerBlockSoundSet(context, MURUBLIGHT_BRICKS, 0.8F, 1.2F);
        registerBlockSoundSet(context, MURUBLIGHT_CAP, 0.8F, 1.2F);
        registerBlockSoundSet(context, MURUBLIGHT_HANGING_SIGN, 0.8F, 1.2F);
        registerBlockSoundSet(context, MURUBLIGHT_PLANKS, 1, 1);
        registerBlockSoundSet(context, MURUBLIGHT_BRACKET, 1, 1);
        registerBlockSoundSet(context, MURUBLIGHT_STEM, 1, 1);
        registerBlockSoundSet(context, NEBULITE_BLOCK, 1, 1.23F);
        registerBlockSoundSet(context, NEBULITE_ORE, 1, 1.3F);
        registerBlockSoundSet(context, PURPUR, 0.7F, 1.1F);
        registerBlockSoundSet(context, POLARIZED_MAGNIA, 1F, 1F);
        registerBlockSoundSet(context, REPULSIVE_MAGNIA, 1, 1.2F);
        registerBlockSoundSet(context, SHADOLINE, 1.1F, 1.2F);
        registerBlockSoundSet(context, SHADOLINE_ORE, 1, 1.3F);
        registerBlockSoundSet(context, SHULKER_BOX, 1, 1.3F);
        registerBlockSoundSet(context, VEILED_END_STONE, 1, 1.2F);
        registerBlockSoundSet(context, VEILED_HANGING_SIGN, 0.8F, 1.2F);
        registerBlockSoundSet(context, VEILED_LEAVES, 0.8F, 1.2F);
        registerBlockSoundSet(context, VEILED_LOG, 1, 1.1F);
        registerBlockSoundSet(context, VEILED_PLANKS, 1, 1.1F);
        registerBlockSoundSet(context, VERADITE, 1, 1.0F);
        registerBlockSoundSet(context, VERADITE_BRICKS, 1, 1.0F);
        registerBlockSoundSet(context, VOID_SHALE, 1, 1.2F);
        registerBlockSoundSet(context, WISP_FLOWER, 1, 1);
        registerBlockSoundSet(context, WISP_GROWTH, 1, 1);
    }

    protected static String block(String name, String append) {
        return "block." + name + "." + append;
    }

    protected static void registerBlockSoundSet(BootstrapContext<BlockSoundSet> context, ResourceKey<BlockSoundSet> key, float volume, float pitch) {
        context.register(key, new BlockSoundSet(volume, pitch, BlockSoundCollection.createIdsForBlockSoundSet(key).map(BuiltInRegistries.SOUND_EVENT::get).map(x -> x.map(Function.identity()))));
    }

    protected static ResourceKey<BlockSoundSet> createKeyAndRegisterSoundEvents(String name) {
        Enderscape.registerSoundEvent(block(name, "break"));
        Enderscape.registerSoundEvent(block(name, "step"));
        Enderscape.registerSoundEvent(block(name, "place"));
        Enderscape.registerSoundEvent(block(name, "hit"));
        Enderscape.registerSoundEvent(block(name, "fall"));
        var res = ResourceKey.create(Registries.BLOCK_SOUND_SET, id(name));
        BLOCK_SOUND_SETS.add(res);
        return res;
    }
}
