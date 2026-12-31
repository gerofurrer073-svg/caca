package com.elpibe.mod.client;

import com.elpibe.mod.EntityPibe;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

/** Modelo generado. UV logico de 128x128, PNG a 4x (512x512). */
public class ModelPibe extends ModelBase {
    private final ModelRenderer head;
    private final ModelRenderer hairTop;
    private final ModelRenderer hairFringe;
    private final ModelRenderer nose;
    private final ModelRenderer earR;
    private final ModelRenderer earL;
    private final ModelRenderer body;
    private final ModelRenderer armRight;
    private final ModelRenderer armLeft;
    private final ModelRenderer legRight;
    private final ModelRenderer legLeft;

    public ModelPibe() {
        textureWidth = 128;
        textureHeight = 128;

        head = new ModelRenderer(this);
        head.setRotationPoint(0F, 0F, 0F);
        head.setTextureOffset(0, 0).addBox(-4F, -8F, -4F, 8, 8, 8, 0F);
        hairTop = new ModelRenderer(this);
        hairTop.setRotationPoint(0F, 0F, 0F);
        hairTop.setTextureOffset(0, 16).addBox(-4F, -9F, -4F, 8, 2, 8, 0.15F);
        head.addChild(hairTop);
        hairFringe = new ModelRenderer(this);
        hairFringe.setRotationPoint(0F, 0F, 0F);
        hairFringe.setTextureOffset(50, 26).addBox(-3F, -9F, -5F, 6, 2, 1, -0.05F);
        hairFringe.setTextureOffset(64, 16).addBox(-1F, -10F, -4F, 5, 1, 5, -0.1F);
        head.addChild(hairFringe);
        nose = new ModelRenderer(this);
        nose.setRotationPoint(0F, 0F, 0F);
        nose.setTextureOffset(120, 14).addBox(-1F, -4F, -5F, 2, 2, 1, -0.18F);
        head.addChild(nose);
        earR = new ModelRenderer(this);
        earR.setRotationPoint(0F, 0F, 0F);
        earR.setTextureOffset(84, 16).addBox(-5F, -5F, -1F, 1, 2, 1, -0.08F);
        head.addChild(earR);
        earL = new ModelRenderer(this);
        earL.setRotationPoint(0F, 0F, 0F);
        earL.setTextureOffset(120, 17).addBox(4F, -5F, -1F, 1, 2, 1, -0.08F);
        head.addChild(earL);
        body = new ModelRenderer(this);
        body.setRotationPoint(0F, 0F, 0F);
        body.setTextureOffset(32, 0).addBox(-4F, 0F, -2F, 8, 12, 4, 0.2F);
        armRight = new ModelRenderer(this);
        armRight.setRotationPoint(-5F, 2F, 0F);
        armRight.setTextureOffset(56, 0).addBox(-3F, -2F, -2F, 4, 12, 4, -0.12F);
        armRight.setTextureOffset(32, 16).addBox(-3F, -2F, -2F, 4, 6, 4, 0.22F);
        armLeft = new ModelRenderer(this);
        armLeft.setRotationPoint(5F, 2F, 0F);
        armLeft.setTextureOffset(72, 0).addBox(-1F, -2F, -2F, 4, 12, 4, -0.12F);
        armLeft.setTextureOffset(48, 16).addBox(-1F, -2F, -2F, 4, 6, 4, 0.22F);
        armLeft.setTextureOffset(18, 26).addBox(-1F, 6F, -2F, 4, 1, 4, 0.02F);
        armLeft.setTextureOffset(34, 26).addBox(-1F, 7F, -2F, 4, 1, 4, -0.06F);
        armLeft.setTextureOffset(124, 17).addBox(0F, 6F, -3F, 1, 2, 1, -0.15F);
        legRight = new ModelRenderer(this);
        legRight.setRotationPoint(-2F, 12F, 0F);
        legRight.setTextureOffset(88, 0).addBox(-2F, 0F, -2F, 4, 11, 4, -0.1F);
        legRight.setTextureOffset(88, 15).addBox(-2F, 0F, -2F, 4, 7, 4, 0.18F);
        legRight.setTextureOffset(120, 0).addBox(-3F, 3F, -2F, 1, 4, 3, -0.05F);
        legRight.setTextureOffset(106, 26).addBox(-2F, 10F, -3F, 4, 1, 1, -0.1F);
        legRight.setTextureOffset(64, 22).addBox(-2F, 11F, -3F, 4, 1, 5, 0.12F);
        legRight.setTextureOffset(82, 26).addBox(-2F, 10F, -2F, 4, 1, 2, 0.14F);
        legLeft = new ModelRenderer(this);
        legLeft.setRotationPoint(2F, 12F, 0F);
        legLeft.setTextureOffset(104, 0).addBox(-2F, 0F, -2F, 4, 11, 4, -0.1F);
        legLeft.setTextureOffset(104, 15).addBox(-2F, 0F, -2F, 4, 7, 4, 0.18F);
        legLeft.setTextureOffset(120, 7).addBox(2F, 3F, -2F, 1, 4, 3, -0.05F);
        legLeft.setTextureOffset(116, 26).addBox(-2F, 10F, -3F, 4, 1, 1, -0.1F);
        legLeft.setTextureOffset(0, 26).addBox(-2F, 11F, -3F, 4, 1, 5, 0.12F);
        legLeft.setTextureOffset(94, 26).addBox(-2F, 10F, -2F, 4, 1, 2, 0.14F);
    }

    @Override
    public void render(Entity entity, float limbSwing, float limbSwingAmount, float age,
                       float headYaw, float headPitch, float scale) {
        setRotationAngles(limbSwing, limbSwingAmount, age, headYaw, headPitch, scale, entity);
        head.render(scale);
        body.render(scale);
        armRight.render(scale);
        armLeft.render(scale);
        legRight.render(scale);
        legLeft.render(scale);
    }

    @Override
    public void setRotationAngles(float limbSwing, float limbSwingAmount, float age,
                                  float headYaw, float headPitch, float scale, Entity entity) {
        EntityPibe pibe = (EntityPibe) entity;
        boolean running = pibe.isRunning() && limbSwingAmount > 0.1F;
        // Se reinician todos los angulos: el modelo es compartido entre todos los NPC.
        ModelRenderer[] parts = {head, body, armRight, armLeft, legRight, legLeft};
        for (ModelRenderer part : parts) {
            part.rotateAngleX = 0;
            part.rotateAngleY = 0;
            part.rotateAngleZ = 0;
        }
        head.rotateAngleY = headYaw * 0.017453292F;
        head.rotateAngleX = headPitch * 0.017453292F;

        float swing = limbSwing * 0.6662F;
        float legAmp = running ? 1.5F : 1.1F;
        float armAmp = running ? 1.3F : 0.8F;
        legRight.rotateAngleX = MathHelper.cos(swing) * legAmp * limbSwingAmount;
        legLeft.rotateAngleX = MathHelper.cos(swing + (float) Math.PI) * legAmp * limbSwingAmount;
        armRight.rotateAngleX = MathHelper.cos(swing + (float) Math.PI) * armAmp * limbSwingAmount;
        armLeft.rotateAngleX = MathHelper.cos(swing) * armAmp * limbSwingAmount;
        body.rotateAngleY = MathHelper.cos(swing) * 0.08F * limbSwingAmount;
        if (running) {
            armRight.rotateAngleX -= 0.35F;
            armLeft.rotateAngleX -= 0.35F;
            head.rotateAngleX += 0.08F;
        }

        // respiracion
        armRight.rotateAngleZ = 0.04F + MathHelper.cos(age * 0.09F) * 0.03F;
        armLeft.rotateAngleZ = -armRight.rotateAngleZ;
        armRight.rotateAngleX += MathHelper.sin(age * 0.067F) * 0.03F;
        armLeft.rotateAngleX -= MathHelper.sin(age * 0.067F) * 0.03F;

        boolean airborne = !entity.onGround && !entity.isRiding() && !entity.isInWater()
                && Math.abs(entity.posY - entity.prevPosY) > 0.02D;
        if (airborne) {
            armRight.rotateAngleZ = 0.7F;
            armLeft.rotateAngleZ = -0.7F;
            armRight.rotateAngleX = -0.3F;
            armLeft.rotateAngleX = -0.3F;
            legRight.rotateAngleX = -0.5F;
            legLeft.rotateAngleX = 0.25F;
        }

        // gestos propios (saludo, mano en la frente, manos juntas)
        float t = pibe.getGestureProgress(age - pibe.ticksExisted);
        if (t > 0 && !airborne) {
            float k = Math.min(1F, MathHelper.sin(t * (float) Math.PI) * 2.5F);
            switch (pibe.getGesture()) {
                case EntityPibe.GESTURE_WAVE:
                    armRight.rotateAngleX = lerp(armRight.rotateAngleX, -2.8F, k);
                    armRight.rotateAngleZ = lerp(armRight.rotateAngleZ, MathHelper.sin(age * 0.7F) * 0.35F, k);
                    break;
                case EntityPibe.GESTURE_FOREHEAD:
                    armLeft.rotateAngleX = lerp(armLeft.rotateAngleX, -2.55F, k);
                    armLeft.rotateAngleY = lerp(0, 0.55F, k);
                    head.rotateAngleX = lerp(head.rotateAngleX, -0.15F, k);
                    break;
                case EntityPibe.GESTURE_HANDS:
                    float wiggle = MathHelper.sin(age * 0.5F) * 0.07F;
                    armRight.rotateAngleX = lerp(armRight.rotateAngleX, -1.0F + wiggle, k);
                    armLeft.rotateAngleX = lerp(armLeft.rotateAngleX, -1.0F - wiggle, k);
                    armRight.rotateAngleY = lerp(0, -0.6F, k);
                    armLeft.rotateAngleY = lerp(0, 0.6F, k);
                    break;
                default:
                    break;
            }
        }
    }

    private static float lerp(float a, float b, float k) {
        return a + (b - a) * k;
    }
}
