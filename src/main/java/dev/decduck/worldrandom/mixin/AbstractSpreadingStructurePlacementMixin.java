package dev.decduck.worldrandom.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.decduck.worldrandom.WorldSecret;
import net.minecraft.world.level.levelgen.structure.placement.AbstractSpreadingStructurePlacement;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractSpreadingStructurePlacement.class)
abstract class AbstractSpreadingStructurePlacementMixin {
	// Frequency reduction (e.g. outposts, ancient cities' rarity rolls)
	@WrapOperation(
		method = "applyAdditionalChunkRestrictions",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/levelgen/structure/placement/AbstractSpreadingStructurePlacement$FrequencyReductionMethod;shouldGenerate(JIIIF)Z"
		)
	)
	private boolean worldrandom$randomiseFrequency(
		final AbstractSpreadingStructurePlacement.FrequencyReductionMethod method,
		final long seed,
		final int salt,
		final int x,
		final int z,
		final float probability,
		final Operation<Boolean> original
	) {
		return original.call(method, WorldSecret.structurePlacementSeed(salt), WorldSecret.structureSalt(salt), x, z, probability);
	}
}
