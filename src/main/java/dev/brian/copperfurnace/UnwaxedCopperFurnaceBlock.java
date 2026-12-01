package dev.brian.copperfurnace;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.level.block.state.BlockState;

/** An unwaxed copper furnace: weathers to the next stage on random ticks, like vanilla copper. */
public class UnwaxedCopperFurnaceBlock extends CopperFurnaceBlock implements WeatheringCopper {
	public UnwaxedCopperFurnaceBlock(WeatherState stage, Properties properties) {
		super(stage, false, properties);
	}

	@Override
	public WeatherState getAge() {
		return stage();
	}

	@Override
	protected boolean isRandomlyTicking(BlockState state) {
		return WeatheringCopper.getNext(state.getBlock()).isPresent();
	}

	@Override
	protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		changeOverTime(state, level, pos, random);
	}
}
