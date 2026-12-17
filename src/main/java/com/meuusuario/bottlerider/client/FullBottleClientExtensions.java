package com.meuusuario.bottlerider.client;

import com.meuusuario.bottlerider.logic.FullBottleLogic;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

/** Animacao de chacoalhar na mao (primeira pessoa). Vale para as duas maos quando em dual wield. */
public class FullBottleClientExtensions implements IClientItemExtensions {

    @Override
    public boolean applyForgeHandTransform(PoseStack poseStack, LocalPlayer player, HumanoidArm arm,
                                           ItemStack itemInHand, float partialTick,
                                           float equipProcess, float swingProcess) {
        if (!FullBottleLogic.isShaking(player)) {
            return false; // transformacao padrao do vanilla
        }
        boolean right = arm == HumanoidArm.RIGHT;
        int side = right ? 1 : -1;

        // Mesma posicao base do vanilla (ItemInHandRenderer#applyItemArmTransform)
        poseStack.translate(side * 0.56F, -0.52F + equipProcess * -0.6F, -0.72F);

        // Garrafa sobe um pouco para ficar na frente do rosto
        poseStack.translate(side * -0.12F, 0.22F, 0.05F);

        // Chacoalhar: maos em fases opostas
        float t = (player.tickCount + partialTick) * 1.9F + (right ? 0.0F : Mth.PI);
        float s = Mth.sin(t);
        float c = Mth.cos(t);
        poseStack.translate(0.0F, s * 0.06F, c * 0.04F);
        poseStack.mulPose(Axis.XP.rotationDegrees(s * 14.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(c * 7.0F * side));
        return true;
    }
}
