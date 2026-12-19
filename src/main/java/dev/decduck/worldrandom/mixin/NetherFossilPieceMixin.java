package dev.decduck.worldrandom.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.decduck.worldrandom.WorldSecret;
import net.minecraft.world.level.levelgen.structure.structures.NetherFossilPieces;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(NetherFossilPieces.NetherFossilPiece.class)
abstract class NetherFossilPieceMixin {
	@ModifyExpressionValue(method = "placeDriedGhast", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/WorldGenLevel;getSeed()J"))
	private long worldrandom$hideSeed(final long seed) {
		return WorldSecret.structureLevelSeed(seed);
	}
}
