package dev.brian.copperfurnace;

import net.minecraft.world.level.block.WeatheringCopper.WeatherState;

/** A waxed copper furnace: never ages and, like vanilla waxed copper, is not a {@code WeatheringCopper}. */
public class WaxedCopperFurnaceBlock extends CopperFurnaceBlock {
	public WaxedCopperFurnaceBlock(WeatherState stage, Properties properties) {
		super(stage, true, properties);
	}
}
