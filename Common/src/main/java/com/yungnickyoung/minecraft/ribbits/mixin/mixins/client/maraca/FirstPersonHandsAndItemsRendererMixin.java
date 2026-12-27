package com.yungnickyoung.minecraft.ribbits.mixin.mixins.client.maraca;

import com.mojang.blaze3d.vertex.PoseStack;
import com.yungnickyoung.minecraft.ribbits.client.render.MaracaInHandRenderer;
import com.yungnickyoung.minecraft.ribbits.module.ItemModule;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FirstPersonHandsAndItemsRenderer.class)
public abstract class FirstPersonHandsAndItemsRendererMixin {
    @Shadow
    protected abstract void applyItemArmTransform(PoseStack poseStack, HumanoidArm arm, float inverseArmHeight);

    @Inject(method = "submitArmWithItem",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V", shift = At.Shift.AFTER),
            cancellable = true)
    private void ribbits$submitArmWithItem(PlayerRenderState playerState, FirstPersonHandsAndItemsRenderState state,
                                           float partialTick, float xRot, InteractionHand hand, float attack, ItemStack handItem,
                                           float inverseArmHeight, PoseStack poseStack, SubmitNodeCollector submitNodeCollector,
                                           int lightCoords, CallbackInfo ci) {
        if (!handItem.is(ItemModule.MARACA.get())) return;

        AvatarRenderState avatarState = playerState.avatarRenderState;
        if (avatarState.isUsingItem && state.useItemRemainingTicks > 0 && avatarState.useItemHand == hand) {
            boolean isMainHand = hand == InteractionHand.MAIN_HAND;
            HumanoidArm arm = isMainHand ? avatarState.mainArm : avatarState.mainArm.getOpposite();
            ItemStackRenderState itemState = isMainHand ? state.mainHandRenderState : state.offHandRenderState;

            this.applyItemArmTransform(poseStack, arm, inverseArmHeight);
            MaracaInHandRenderer.applyMaracaTransform(poseStack, partialTick, arm, state.useItemRemainingTicks);
            itemState.submit(poseStack, submitNodeCollector, lightCoords, OverlayTexture.NO_OVERLAY, 0);
            poseStack.popPose();
            ci.cancel();
        }
    }
}
