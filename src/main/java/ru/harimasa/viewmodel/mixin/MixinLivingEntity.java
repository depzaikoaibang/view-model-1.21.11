package ru.harimasa.viewmodel.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.harimasa.viewmodel.ViewModel;

@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity {

    @Inject(method = "getHandSwingDuration", at = @At("HEAD"), cancellable = true)
    private void onGetHandSwingDuration(CallbackInfoReturnable<Integer> cir) {
        if ((Object) this instanceof ClientPlayerEntity) {
            if (ViewModel.CONFIG != null && ViewModel.CONFIG.enabled) {
                cir.setReturnValue(ViewModel.CONFIG.swingSpeed);
            }
        }
    }
}
