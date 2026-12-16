package gg.vigesco.core;

import net.neoforged.fml.common.Mod;

/** NeoForge entry point shared by the client and the dedicated server. */
@Mod(CoreMod.ID)
public final class CoreMod {
	/** Namespace for this mod's resources and registry entries. */
	public static final String ID = "vigesco_core";

	/** NeoForge constructs this entry point on both physical sides. */
	public CoreMod() {
	}
}
