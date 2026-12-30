package hopmir.netherreborn.client;

import hopmir.netherreborn.CrystalGolemEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;

// Сгенерировано из tools/texture.py (PARTS)
public class CrystalGolemModel extends SinglePartEntityModel<CrystalGolemEntity> {
    private final ModelPart root, head, leftLeg, rightLeg, leftArm, rightArm;

    public CrystalGolemModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("head");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        ModelPartData torso = root.addChild("torso", ModelPartBuilder.create().uv(0, 0).cuboid(-8.0F, -14.0F, -5.0F, 16.0F, 14.0F, 10.0F), ModelTransform.of(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        torso.addChild("spike_left", ModelPartBuilder.create().uv(56, 32).cuboid(-2.0F, -12.0F, -2.0F, 4.0F, 12.0F, 4.0F), ModelTransform.of(5.0F, -12.0F, 3.0F, -0.5F, 0.0F, 0.45F));
        torso.addChild("spike_right", ModelPartBuilder.create().uv(72, 32).cuboid(-2.0F, -10.0F, -2.0F, 4.0F, 10.0F, 4.0F), ModelTransform.of(-5.0F, -13.0F, 3.0F, -0.35F, 0.0F, -0.55F));
        torso.addChild("spike_back", ModelPartBuilder.create().uv(88, 32).cuboid(-1.0F, -9.0F, -1.0F, 3.0F, 9.0F, 3.0F), ModelTransform.of(0.0F, -7.0F, 4.0F, -0.9F, 0.0F, 0.0F));
        root.addChild("waist", ModelPartBuilder.create().uv(0, 26).cuboid(-5.0F, 0.0F, -3.0F, 10.0F, 4.0F, 6.0F), ModelTransform.of(0.0F, 8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        ModelPartData head = root.addChild("head", ModelPartBuilder.create().uv(0, 38).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F), ModelTransform.of(0.0F, -6.0F, -1.0F, 0.0F, 0.0F, 0.0F));
        head.addChild("crest", ModelPartBuilder.create().uv(104, 32).cuboid(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F), ModelTransform.of(0.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addChild("left_leg", ModelPartBuilder.create().uv(0, 56).cuboid(-3.0F, 0.0F, -3.0F, 6.0F, 12.0F, 6.0F), ModelTransform.of(4.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        root.addChild("right_leg", ModelPartBuilder.create().uv(24, 56).cuboid(-3.0F, 0.0F, -3.0F, 6.0F, 12.0F, 6.0F), ModelTransform.of(-4.0F, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        ModelPartData leftArm = root.addChild("left_arm", ModelPartBuilder.create().uv(56, 0).cuboid(-3.0F, -3.0F, -3.0F, 6.0F, 22.0F, 6.0F), ModelTransform.of(11.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        leftArm.addChild("shard_left", ModelPartBuilder.create().uv(104, 40).cuboid(-1.0F, -6.0F, -1.0F, 3.0F, 6.0F, 3.0F), ModelTransform.of(2.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.7F));
        ModelPartData rightArm = root.addChild("right_arm", ModelPartBuilder.create().uv(80, 0).cuboid(-3.0F, -3.0F, -3.0F, 6.0F, 22.0F, 6.0F), ModelTransform.of(-11.0F, -3.0F, 0.0F, 0.0F, 0.0F, 0.0F));
        rightArm.addChild("shard_right", ModelPartBuilder.create().uv(116, 40).cuboid(-1.0F, -6.0F, -1.0F, 3.0F, 6.0F, 3.0F), ModelTransform.of(-2.0F, -2.0F, 0.0F, 0.0F, 0.0F, -0.7F));
        return TexturedModelData.of(data, 128, 128);
    }

    @Override
    public ModelPart getPart() {
        return root;
    }

    @Override
    public void setAngles(CrystalGolemEntity entity, float limbAngle, float limbDistance, float age, float headYaw, float headPitch) {
        head.yaw = headYaw * MathHelper.RADIANS_PER_DEGREE;
        head.pitch = headPitch * MathHelper.RADIANS_PER_DEGREE;
        float swing = MathHelper.cos(limbAngle * 0.5F) * limbDistance;
        leftLeg.pitch = swing;
        rightLeg.pitch = -swing;
        leftArm.pitch = -swing * 0.6F;
        rightArm.pitch = swing * 0.6F;
        leftArm.roll = -0.04F - MathHelper.sin(age * 0.05F) * 0.03F;
        rightArm.roll = -leftArm.roll;
        if (entity.getAttackTicks() > 0) {
            float punch = -2.0F * MathHelper.sin(entity.getAttackTicks() / 10.0F * MathHelper.PI);
            leftArm.pitch = punch;
            rightArm.pitch = punch;
        }
    }
}
