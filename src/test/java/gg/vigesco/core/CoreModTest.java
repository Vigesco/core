package gg.vigesco.core;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

class CoreModTest {
	@Test
	void englishTranslationsUseTheModNamespace() {
		String path = "/assets/" + CoreMod.ID + "/lang/en_us.json";
		assertNotNull(getClass().getResource(path), path);
	}
}
