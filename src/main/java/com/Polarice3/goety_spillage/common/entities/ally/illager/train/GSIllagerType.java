package com.Polarice3.goety_spillage.common.entities.ally.illager.train;

import com.Polarice3.Goety.api.entities.ally.illager.ITrainIllager;
import com.Polarice3.Goety.common.blocks.ModBlocks;
import com.Polarice3.Goety.common.entities.ally.illager.Neollager;
import com.Polarice3.Goety.common.ritual.RitualChecker;
import com.Polarice3.Goety.init.ModTags;
import com.Polarice3.Goety.utils.BlockFinder;
import com.Polarice3.goety_spillage.common.entities.GSEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.piston.PistonBaseBlock;
import net.minecraftforge.common.Tags;

public class GSIllagerType implements ITrainIllager {

    @Override
    public boolean canSpawn(Level level, BlockPos blockPos, int range) {
        return this.getIllager(level, blockPos, range) != null;
    }

    @Override
    public boolean mobCanTrainToType(Mob mob, EntityType<?> entityType) {
        return mob instanceof Neollager;
    }

    @Override
    public EntityType<? extends Mob> getIllager(Level level, BlockPos blockPos, int range) {
        RitualChecker checker = new RitualChecker(level, blockPos, (blockState) -> true, range, 0);
        if (checker.hasBlocks(blockState -> blockState.is(Blocks.MAGMA_BLOCK), 32)
                && checker.hasBlocks(blockState -> blockState.is(Blocks.SNOW_BLOCK), 16)
                && checker.hasBlocks(blockState -> blockState.is(ModTags.Blocks.CRAFTING_TABLE) || blockState.getBlock() instanceof CraftingTableBlock, 1)
                && checker.hasBlocks(blockState -> blockState.is(Tags.Blocks.STORAGE_BLOCKS_IRON), 2)
                && checker.hasBlocks(blockState -> blockState.is(Tags.Blocks.STORAGE_BLOCKS_COAL), 4)
                && checker.hasBlocks(blockState -> blockState.is(Tags.Blocks.STORAGE_BLOCKS_REDSTONE), 4)
                && checker.hasBlocks(blockState -> blockState.is(Blocks.COBBLESTONE), 64)) {
            return GSEntityTypes.IGNITER_SERVANT.get();
        } else if (BlockFinder.getNearbyEnchantPower(level, blockPos, range, 32)
                && checker.hasBlocks(blockState -> blockState.is(Tags.Blocks.STORAGE_BLOCKS_REDSTONE), 16)
                && checker.hasBlocks(blockState -> blockState.is(ModBlocks.STASH_URN.get()), 8)
                && checker.hasBlocks(blockState -> blockState.getBlock() instanceof DispenserBlock, 4)
                && checker.hasBlocks(blockState -> blockState.getBlock() instanceof BrewingStandBlock, 4)
                && checker.hasBlocks(blockState -> blockState.getBlock() instanceof ComparatorBlock, 4)
                && checker.hasBlocks(blockState -> blockState.is(ModTags.Blocks.CRAFTING_TABLE) || blockState.getBlock() instanceof CraftingTableBlock, 1)) {
            return GSEntityTypes.ENGINEER_SERVANT.get();
        } else if (checker.hasBlocks(blockState -> blockState.is(Blocks.HAY_BLOCK), 64)
                && checker.hasBlocks(blockState -> blockState.getBlock() instanceof BarrelBlock, 16)
                && checker.hasBlocks(blockState -> blockState.getBlock() instanceof PistonBaseBlock, 16)) {
            return GSEntityTypes.PRESERVER_SERVANT.get();
        }
        return null;
    }

    //Frick it, people who use Creative are gonna ask "Why doesn't it work???", since Stash Urns are empty from Creative menu so whatever.
    /*public static boolean hasFilledUrns(Level level, BlockPos blockPos, int range) {
        int amount = 0;
        for(int i = -range; i <= range; ++i) {
            for(int j = -range; j <= range; ++j) {
                for(int k = -range; k <= range; ++k) {
                    BlockPos blockpos1 = blockPos.offset(i, j, k);
                    BlockState blockstate = level.getBlockState(blockpos1);
                    if (blockstate.is(ModBlocks.STASH_URN.get())) {
                        BlockEntity entity = level.getBlockEntity(blockpos1);
                        if (entity instanceof UrnBlockEntity urnBlockEntity) {
                            if (!urnBlockEntity.isEmpty() && !urnBlockEntity.getItems().stream().filter(itemStack -> itemStack.is(Tags.Items.GEMS_EMERALD)).toList().isEmpty()) {
                                ++amount;
                            }
                        }
                        ++amount;
                    }
                }
            }
        }
        return amount >= 8;
    }*/
}
