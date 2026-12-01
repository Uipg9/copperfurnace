package dev.brian.copperfurnace;

import net.minecraft.core.BlockPos;
import net.minecraft.stats.Stats;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FurnaceBlock;
import net.minecraft.world.level.block.WeatheringCopper.WeatherState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Copper furnace at one oxidation stage. Extends the vanilla furnace for facing, lit state, light,
 * particles and sounds. Only {@link UnwaxedCopperFurnaceBlock} is {@code WeatheringCopper}: in 26.3 a
 * WeatheringCopper that never ages (a waxed one) would stop nearby copper from ageing, so waxed
 * furnaces ({@link WaxedCopperFurnaceBlock}) are not, like vanilla waxed copper. The next/previous
 * stages and wax pairs are registered with Fabric's {@code OxidizableBlocksRegistry}.
 */
public abstract class CopperFurnaceBlock extends FurnaceBlock {
	private final WeatherState stage;
	private final boolean waxed;

	protected CopperFurnaceBlock(WeatherState stage, boolean waxed, Properties properties) {
		super(properties);
		this.stage = stage;
		this.waxed = waxed;
	}

	public WeatherState stage() {
		return stage;
	}

	public boolean waxed() {
		return waxed;
	}

	/** Weathering, scraping and waxing swap the block; keep the block entity (items, progress) across them. */
	@Override
	protected boolean shouldChangedStateKeepBlockEntity(BlockState newState) {
		return newState.getBlock() instanceof CopperFurnaceBlock;
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new CopperFurnaceBlockEntity(pos, state);
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
		return createFurnaceTicker(level, type, ModBlocks.COPPER_FURNACE_ENTITY);
	}

	@Override
	protected void openContainer(Level level, BlockPos pos, Player player) {
		if (level.getBlockEntity(pos) instanceof CopperFurnaceBlockEntity furnace) {
			player.openMenu((MenuProvider) furnace);
			player.awardStat(Stats.INTERACT_WITH_FURNACE);
		}
	}
}
