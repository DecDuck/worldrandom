package dev.decduck.worldrandom.mixin;

import dev.decduck.worldrandom.WorldSecret;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.LevelResource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftServer.class)
abstract class MinecraftServerMixin {
	@Inject(method = "createLevels", at = @At("HEAD"))
	private void worldrandom$loadSecret(final CallbackInfo ci) {
		WorldSecret.load(((MinecraftServer)(Object)this).getWorldPath(LevelResource.ROOT));
	}
}
