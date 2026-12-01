package dev.brian.copperfurnace;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import net.minecraft.world.level.block.WeatheringCopper;
import org.junit.jupiter.api.Test;

/**
 * 26.3 ChangeOverTimeBlock stops a copper block ageing when any WeatheringCopper within 4 blocks is
 * younger. Waxed blocks never age, so (like vanilla waxed copper) they must not be WeatheringCopper.
 * Classes are loaded without initialising them, so no Minecraft bootstrap is needed.
 */
class WaxedFurnaceAgeingTest {
	private static Class<?> load(String simpleName) throws ClassNotFoundException {
		return Class.forName("dev.brian.copperfurnace." + simpleName, false, WaxedFurnaceAgeingTest.class.getClassLoader());
	}

	@Test
	void waxedFurnaceIsNotWeatheringCopper() throws ClassNotFoundException {
		Class<?> waxed = load("WaxedCopperFurnaceBlock");
		assertTrue(CopperFurnaceBlock.class.isAssignableFrom(waxed));
		assertFalse(WeatheringCopper.class.isAssignableFrom(waxed), "waxed furnace would freeze nearby copper");
	}

	@Test
	void unwaxedFurnaceStillWeathers() throws ClassNotFoundException {
		Class<?> unwaxed = load("UnwaxedCopperFurnaceBlock");
		assertTrue(CopperFurnaceBlock.class.isAssignableFrom(unwaxed));
		assertTrue(WeatheringCopper.class.isAssignableFrom(unwaxed));
	}

	@Test
	void baseFurnaceClassIsNotWeatheringCopper() {
		assertFalse(WeatheringCopper.class.isAssignableFrom(CopperFurnaceBlock.class));
	}
}
