package dev.decduck.worldrandom.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.decduck.worldrandom.WorldSecret;
import java.util.Set;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Noises.class)
abstract class NoisesMixin {
	@Unique
	private static final Set<ResourceKey<NormalNoise>> ORE_NOISES = Set.of(Noises.ORE_VEININESS, Noises.ORE_VEIN_A, Noises.ORE_VEIN_B, Noises.ORE_GAP);

	// Large copper/iron vein shapes
	@ModifyExpressionValue(
		method = "instantiate",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/levelgen/PositionalRandomFactory;fromHashOf(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/util/RandomSource;"
		)
	)
	private static RandomSource worldrandom$hideOreVeinNoise(
		final RandomSource original, @Local(argsOnly = true) final ResourceKey<NormalNoise> name
	) {
		return ORE_NOISES.contains(name) ? WorldSecret.oreNoiseRandom().fromHashOf(name.identifier()) : original;
	}
}
