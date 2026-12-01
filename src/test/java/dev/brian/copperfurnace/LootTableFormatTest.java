package dev.brian.copperfurnace;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

/**
 * The 26.3 loot codec reads a single {@code "condition": {"type": ...}} per pool and silently ignores
 * the old {@code "conditions": [{"condition": ...}]} list. Matches vanilla's furnace.json.
 */
class LootTableFormatTest {
	private static final Path BLOCKS = Path.of("src/main/resources/data/copperfurnace/loot_table/blocks");

	@Test
	void everyFurnaceLootTableUsesThe26_3Format() throws IOException {
		List<Path> files;
		try (Stream<Path> s = Files.list(BLOCKS)) {
			files = s.filter(p -> p.toString().endsWith(".json")).toList();
		}
		assertEquals(8, files.size(), "expected one loot table per furnace block");
		for (Path file : files) {
			String name = file.getFileName().toString().replace(".json", "");
			JsonObject json = JsonParser.parseString(Files.readString(file)).getAsJsonObject();
			assertEquals("copperfurnace:blocks/" + name, json.get("random_sequence").getAsString(), file + " random_sequence");
			for (JsonElement poolElement : json.getAsJsonArray("pools")) {
				JsonObject pool = poolElement.getAsJsonObject();
				assertFalse(pool.has("conditions"), file + ": old 'conditions' list is ignored in 26.3");
				assertTrue(pool.has("condition"), file + ": pool needs a 'condition'");
				assertEquals("minecraft:survives_explosion",
					pool.getAsJsonObject("condition").get("type").getAsString(), file + " condition type");
				JsonObject entry = pool.getAsJsonArray("entries").get(0).getAsJsonObject();
				assertEquals("copperfurnace:" + name, entry.get("name").getAsString(), file + " drops the wrong item");
				JsonObject modifier = entry.getAsJsonObject("modifier");
				assertTrue(modifier != null, file + ": missing copy_components modifier (renamed furnace loses its name)");
				assertEquals("minecraft:copy_components", modifier.get("type").getAsString());
				assertEquals("block_entity", modifier.get("source").getAsString());
				assertEquals("minecraft:custom_name", modifier.getAsJsonArray("include").get(0).getAsString());
			}
		}
	}
}
