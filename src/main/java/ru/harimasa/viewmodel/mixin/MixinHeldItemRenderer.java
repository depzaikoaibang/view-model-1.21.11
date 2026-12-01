package ru.harimasa.viewmodel.mixin;

import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.harimasa.viewmodel.ViewModel;
import ru.harimasa.viewmodel.config.VMConfig;

@Mixin(HeldItemRenderer.class)
public class MixinHeldItemRenderer {

    @Inject(method = "renderFirstPersonItem", at = @At("HEAD"))
    private void onRenderFirstPersonItemHead(
            AbstractClientPlayerEntity player,
            float tickDelta,
            float pitch,
            Hand hand,
            float swingProgress,
            ItemStack item,
            float equipProgress,
            MatrixStack matrices,
            OrderedRenderCommandQueue queue,
            int light,
            CallbackInfo ci
    ) {
        VMConfig cfg = ViewModel.CONFIG;
        if (cfg == null || !cfg.enabled) return;

        if (hand == Hand.MAIN_HAND) {
            matrices.translate(cfg.mainX, cfg.mainY, cfg.mainZ);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(cfg.mainRotX));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(cfg.mainRotY));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(cfg.mainRotZ));
            matrices.scale(cfg.mainScale, cfg.mainScale, cfg.mainScale);
        } else {
            matrices.translate(cfg.offX, cfg.offY, cfg.offZ);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(cfg.offRotX));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(cfg.offRotY));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(cfg.offRotZ));
            matrices.scale(cfg.offScale, cfg.offScale, cfg.offScale);
        }
    }
}
