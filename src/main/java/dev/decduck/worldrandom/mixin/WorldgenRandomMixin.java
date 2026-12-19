package dev.decduck.worldrandom.mixin;

import dev.decduck.worldrandom.WorldSecret;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(WorldgenRandom.class)
abstract class WorldgenRandomMixin {
	// Root of every placed feature (ores, trees, dungeons, geodes, ...) and initial mob spawns
	@ModifyVariable(method = "setDecorationSeed", at = @At("HEAD"), argsOnly = true)
	private long worldrandom$hideDecorationSeed(final long seed) {
		return WorldSecret.decorationSeed(seed);
	}
}
