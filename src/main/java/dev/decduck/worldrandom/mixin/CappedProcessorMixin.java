package dev.decduck.worldrandom.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.decduck.worldrandom.WorldSecret;
import net.minecraft.world.level.levelgen.structure.templatesystem.CappedProcessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CappedProcessor.class)
abstract class CappedProcessorMixin {
	// Suspicious sand/gravel placement in trail ruins and similar
	@ModifyExpressionValue(method = "finalizeProcessing", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;getSeed()J"))
	private long worldrandom$hideSeed(final long seed) {
		return WorldSecret.structureLevelSeed(seed);
	}
}
