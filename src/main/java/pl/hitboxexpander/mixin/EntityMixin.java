package pl.hitboxexpander.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.hitboxexpander.HitboxExpanderClient;

@Mixin(Entity.class)
public abstract class EntityMixin {

	@Inject(method = "getTargetingMargin", at = @At("HEAD"), cancellable = true)
	private void hitboxexpander$expand(CallbackInfoReturnable<Float> cir) {
		if (!HitboxExpanderClient.enabled) return;
		Object self = this;
		if (self instanceof PlayerEntity player && player != MinecraftClient.getInstance().player) {
			cir.setReturnValue(HitboxExpanderClient.MARGIN);
		}
	}
}
