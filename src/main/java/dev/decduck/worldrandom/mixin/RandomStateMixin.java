package dev.decduck.worldrandom.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.decduck.worldrandom.WorldSecret;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.PositionalRandomFactory;
import net.minecraft.world.level.levelgen.RandomState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(RandomState.class)
abstract class RandomStateMixin {
	@Unique
	private static final Identifier ORE = Identifier.withDefaultNamespace("ore");

	// Which blocks inside a large ore vein become ore / raw ore blocks
	@ModifyReturnValue(method = "getOrCreateRandomFactory", at = @At("RETURN"))
	private PositionalRandomFactory worldrandom$hideOreVeinRandom(
		final PositionalRandomFactory original, @Local(argsOnly = true) final Identifier name
	) {
		return ORE.equals(name) ? WorldSecret.oreVeinRandom() : original;
	}
}
