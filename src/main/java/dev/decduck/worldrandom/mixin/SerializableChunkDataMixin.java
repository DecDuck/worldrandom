package dev.decduck.worldrandom.mixin;

import dev.decduck.worldrandom.WorldSecret;
import net.minecraft.world.level.chunk.storage.SerializableChunkData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(SerializableChunkData.class)
abstract class SerializableChunkDataMixin {
	// Some structures (ocean monuments) rebuild their pieces from the seed when loaded
	@ModifyArg(
		method = "read",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/chunk/storage/SerializableChunkData;unpackStructureStart(Lnet/minecraft/world/level/levelgen/structure/pieces/StructurePieceSerializationContext;Lnet/minecraft/nbt/CompoundTag;J)Ljava/util/Map;"
		),
		index = 2
	)
	private long worldrandom$hideStructureSeed(final long seed) {
		return WorldSecret.structureLevelSeed(seed);
	}
}
