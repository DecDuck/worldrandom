package dev.decduck.worldrandom.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.decduck.worldrandom.WorldSecret;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(RandomSpreadStructurePlacement.class)
abstract class RandomSpreadStructurePlacementMixin {
	@WrapOperation(
		method = "getPotentialStructureChunk",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/WorldgenRandom;setLargeFeatureWithSalt(JIII)V")
	)
	private void worldrandom$randomisePlacement(
		final WorldgenRandom random, final long seed, final int x, final int z, final int salt, final Operation<Void> original
	) {
		original.call(random, WorldSecret.structurePlacementSeed(salt), x, z, WorldSecret.structureSalt(salt));
	}
}
