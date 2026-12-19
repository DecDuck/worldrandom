package dev.decduck.worldrandom.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.decduck.worldrandom.WorldSecret;
import net.minecraft.world.level.levelgen.structure.structures.DesertPyramidStructure;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(DesertPyramidStructure.class)
abstract class DesertPyramidStructureMixin {
	@ModifyExpressionValue(method = "afterPlace", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/WorldGenLevel;getSeed()J"))
	private long worldrandom$hideSeed(final long seed) {
		return WorldSecret.structureLevelSeed(seed);
	}
}
