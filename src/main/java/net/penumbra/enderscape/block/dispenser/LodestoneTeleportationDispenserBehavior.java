package net.penumbra.enderscape.block.dispenser;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.phys.AABB;
import net.penumbra.enderscape.item.LodestoneTeleportationCheck;
import net.penumbra.enderscape.item.LodestoneTrackerContext;
import net.penumbra.enderscape.item.component.LodestoneTeleportation;

import static net.penumbra.enderscape.registry.tag.EnderscapeEntityTags.BLACKLISTED_FROM_LODESTONE_TELEPORTATION;

public class LodestoneTeleportationDispenserBehavior implements DispenseBehavior {
    public static final LodestoneTeleportationDispenserBehavior INSTANCE = new LodestoneTeleportationDispenserBehavior();
    public static final MapCodec<LodestoneTeleportationDispenserBehavior> CODEC = MapCodec.unit(INSTANCE);

    @Override
    public DispenseResult execute(BlockSource source, ItemStack stack) {
        ServerLevel level = source.level();
        LodestoneTeleportation.updateLodestoneTracker(stack, level);

        if (!level.isClientSide()) {
            BlockPos pos = source.pos().relative(source.state().getValue(DispenserBlock.FACING));
            for (LivingEntity mob : level.getEntitiesOfClass(LivingEntity.class, new AABB(pos), EntitySelector.NO_SPECTATORS.and(entity -> !entity.is(BLACKLISTED_FROM_LODESTONE_TELEPORTATION)))) {
                if (tryTeleport(stack, mob, level)) {
                    return DispenseBehavior.DispenseResult.success(stack);
                } else {
                    return DispenseBehavior.DispenseResult.stoppingFailure();
                }
            }
        }

        return DispenseBehavior.DispenseResult.failure();
    }

    private static boolean tryTeleport(ItemStack stack, LivingEntity mob, ServerLevel level) {
        if (mob instanceof Player player && player.getCooldowns().isOnCooldown(stack)) return false;
        LodestoneTrackerContext tracker = new LodestoneTrackerContext(stack, level, mob);
        for (LodestoneTeleportationCheck check : LodestoneTeleportationCheck.CHECKS_IN_ORDER) if (check.fails(tracker)) return false;
        return LodestoneTeleportation.teleport(tracker, true);
    }

    @Override
    public MapCodec<? extends DispenseBehavior> codec() {
        return CODEC;
    }
}