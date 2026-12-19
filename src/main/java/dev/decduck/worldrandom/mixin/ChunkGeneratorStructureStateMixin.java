package dev.decduck.worldrandom.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.decduck.worldrandom.WorldSecret;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ChunkGeneratorStructureState.class)
abstract class ChunkGeneratorStructureStateMixin {
	@ModifyReturnValue(method = "getLevelSeed", at = @At("RETURN"))
	private long worldrandom$hideStructureSeed(final long levelSeed) {
		return WorldSecret.structureLevelSeed(levelSeed);
	}

	// Strongholds
	@ModifyArg(
		method = "generateRingPositions",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/util/RandomSource;setSeed(J)V")
	)
	private long worldrandom$hideRingSeed(final long seed) {
		return WorldSecret.ringSeed(seed);
	}
}
