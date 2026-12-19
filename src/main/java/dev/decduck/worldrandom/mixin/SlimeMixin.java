package dev.decduck.worldrandom.mixin;

import dev.decduck.worldrandom.WorldSecret;
import net.minecraft.world.entity.monster.cubemob.Slime;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Slime.class)
abstract class SlimeMixin {
	@ModifyArg(
		method = "checkSlimeSpawnRules",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/levelgen/WorldgenRandom;seedSlimeChunk(IIJJ)Lnet/minecraft/util/RandomSource;"
		),
		index = 2
	)
	private static long worldrandom$hideSlimeChunks(final long seed) {
		return WorldSecret.slimeSeed(seed);
	}
}
