package dev.evvie.waylandcraft.mixin;

import org.lwjgl.sdl.SDLHints;
import org.lwjgl.system.Platform;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.mojang.renderpearl.backend.opengl.GlBackend;

@Mixin(GlBackend.class)
public class GlBackendMixin {
	
	@Inject(method = "createWindow", at = @At("HEAD"))
	public void changeContextApi(CallbackInfoReturnable<Long> info) {
		if(Platform.get() != Platform.LINUX) return;
		SDLHints.SDL_SetHint(SDLHints.SDL_HINT_VIDEO_FORCE_EGL, "1");
	}
	
}
