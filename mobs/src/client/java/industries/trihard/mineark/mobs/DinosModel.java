package industries.trihard.mineark.mobs;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;

/** Pixel-scale prototype models for the three species from the design brief. */
public final class DinosModel extends EntityModel<LivingEntityRenderState> {
    public enum Kind { MEGANEURA, PARASAUROLOPHUS, PTERANODON }

    static final class State extends LivingEntityRenderState { boolean grounded; }

    private final Kind kind;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    private final ModelPart leftWing;
    private final ModelPart rightWing;

    public static LayerDefinition meganeuraLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
                        .addBox(-3, -2, -4, 6, 4, 8), PartPose.offset(0, 12, 0));
        root.addOrReplaceChild("abdomen", CubeListBuilder.create().texOffs(0, 14)
                        .addBox(-1.5f, -1.5f, 0, 3, 3, 17), PartPose.offset(0, 12, 3));
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(28, 0)
                        .addBox(-2.5f, -2.5f, -4, 5, 5, 5), PartPose.offset(0, 11, -4));
        root.addOrReplaceChild("eyes", CubeListBuilder.create().texOffs(52, 0)
                        .addBox(-3, -1.5f, -7.8f, 6, 2, 1), PartPose.offset(0, 11, 0));
        PartDefinition leftWing = root.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(0, 26)
                        .addBox(-15, 0, -3, 15, 0.3f, 3), PartPose.offset(-2, 9, -1));
        leftWing.addOrReplaceChild("left_wing_tip", CubeListBuilder.create().texOffs(40, 26)
                        .addBox(-13, 0, 0, 13, 0.25f, 4), PartPose.offsetAndRotation(0, 0, 3, 0, 0.23f, 0));
        PartDefinition rightWing = root.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(0, 40)
                        .addBox(0, 0, -3, 15, 0.3f, 3), PartPose.offset(2, 9, -1));
        rightWing.addOrReplaceChild("right_wing_tip", CubeListBuilder.create().texOffs(40, 40)
                        .addBox(0, 0, 0, 13, 0.25f, 4), PartPose.offsetAndRotation(0, 0, 3, 0, -0.23f, 0));
        for (int i = 0; i < 3; i++) {
            float z = -1 + i * 2.2f;
            root.addOrReplaceChild("left_leg_" + i, CubeListBuilder.create().texOffs(64, 0)
                            .addBox(-0.5f, 0, -0.5f, 1, 3, 1), PartPose.offset(-2.2f, 13, z));
            root.addOrReplaceChild("right_leg_" + i, CubeListBuilder.create().texOffs(64, 0)
                            .addBox(-0.5f, 0, -0.5f, 1, 3, 1), PartPose.offset(2.2f, 13, z));
        }
        return LayerDefinition.create(mesh, 128, 64);
    }

    public static LayerDefinition parasaurolophusLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0, 3, 0));
        body.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-12, -12, -14, 24, 20, 31), PartPose.ZERO);
        body.addOrReplaceChild("belly", CubeListBuilder.create().texOffs(0, 36)
                .addBox(-9, 3, -10, 18, 7, 23), PartPose.ZERO);
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(48, 0)
                .addBox(-6, -25, -6, 12, 28, 13), PartPose.offsetAndRotation(0, -6, -9, 0.36f, 0, 0));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create().texOffs(48, 34)
                .addBox(-5, -7, -10, 10, 8, 14), PartPose.offsetAndRotation(0, -23, -1, -0.36f, 0, 0));
        head.addOrReplaceChild("muzzle", CubeListBuilder.create().texOffs(88, 34)
                .addBox(-4, -4, -17, 8, 4, 8), PartPose.ZERO);
        head.addOrReplaceChild("left_eye", CubeListBuilder.create().texOffs(112, 40)
                .addBox(-5.8f, -5, -8, 1.4f, 1.8f, 1.5f), PartPose.ZERO);
        head.addOrReplaceChild("right_eye", CubeListBuilder.create().texOffs(112, 40)
                .addBox(4.4f, -5, -8, 1.4f, 1.8f, 1.5f), PartPose.ZERO);
        head.addOrReplaceChild("left_pupil", CubeListBuilder.create().texOffs(118, 40)
                .addBox(-6, -4.6f, -7.7f, 0.25f, 1, 0.8f), PartPose.ZERO);
        head.addOrReplaceChild("right_pupil", CubeListBuilder.create().texOffs(118, 40)
                .addBox(5.75f, -4.6f, -7.7f, 0.25f, 1, 0.8f), PartPose.ZERO);
        // The backward-facing tubular crest rises from the skull and sweeps toward the tail.
        head.addOrReplaceChild("crest", CubeListBuilder.create().texOffs(0, 48)
                .addBox(-2, -13, -2, 4, 7, 17), PartPose.ZERO);
        for (int i = 0; i < 6; i++) {
            body.addOrReplaceChild("dorsal_spine_" + i, CubeListBuilder.create().texOffs(44, 54)
                            .addBox(-1, -3, -1.5f, 2, 3, 2), PartPose.offset(0, -12, -2 + i * 3));
        }
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(80, 0)
                .addBox(-7, -6, 0, 14, 12, 14), PartPose.offset(0, -1, 14));
        tail.addOrReplaceChild("tail_tip", CubeListBuilder.create().texOffs(80, 24)
                .addBox(-4, -3, 0, 8, 6, 15), PartPose.offset(0, 0, 13));
        body.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 58)
                .addBox(-4, -2, -4, 8, 19, 9), PartPose.offset(-5, 4, 9));
        body.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 58)
                .addBox(-4, -2, -4, 8, 19, 9), PartPose.offset(5, 4, 9));
        body.addOrReplaceChild("left_foreleg", CubeListBuilder.create().texOffs(18, 58)
                .addBox(-2.5f, 0, -3, 5, 18, 6), PartPose.offset(-6, 3, -5));
        body.addOrReplaceChild("right_foreleg", CubeListBuilder.create().texOffs(18, 58)
                .addBox(-2.5f, 0, -3, 5, 18, 6), PartPose.offset(6, 3, -5));
        return LayerDefinition.create(mesh, 128, 96);
    }

    public static LayerDefinition pteranodonLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0, 16, 0));
        body.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-7, -8, -9, 14, 13, 21), PartPose.ZERO);
        body.addOrReplaceChild("belly", CubeListBuilder.create().texOffs(0, 32)
                .addBox(-5, 1, -6, 10, 5, 16), PartPose.ZERO);
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(48, 0)
                .addBox(-3, -9, -3, 6, 10, 6), PartPose.offset(0, -1, -6));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create().texOffs(48, 20)
                .addBox(-3, -5, -9, 6, 5, 10), PartPose.offset(0, -7, -1));
        head.addOrReplaceChild("beak", CubeListBuilder.create().texOffs(80, 20)
                .addBox(-2, -3.5f, -17, 4, 2.5f, 9), PartPose.ZERO);
        head.addOrReplaceChild("left_eye", CubeListBuilder.create().texOffs(112, 40)
                .addBox(-3.7f, -3.7f, -8, 1, 1.4f, 1.6f), PartPose.ZERO);
        head.addOrReplaceChild("right_eye", CubeListBuilder.create().texOffs(112, 40)
                .addBox(2.7f, -3.7f, -8, 1, 1.4f, 1.6f), PartPose.ZERO);
        head.addOrReplaceChild("left_pupil", CubeListBuilder.create().texOffs(118, 40)
                .addBox(-3.9f, -3.4f, -7.7f, 0.25f, 0.8f, 0.8f), PartPose.ZERO);
        head.addOrReplaceChild("right_pupil", CubeListBuilder.create().texOffs(118, 40)
                .addBox(3.65f, -3.4f, -7.7f, 0.25f, 0.8f, 0.8f), PartPose.ZERO);
        head.addOrReplaceChild("crest", CubeListBuilder.create().texOffs(48, 40)
                .addBox(-2, -9, -3, 4, 5, 16), PartPose.ZERO);
        PartDefinition leftWing = body.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(0, 48)
                .addBox(-22, -0.5f, -4, 22, 1, 20), PartPose.offset(-4, -1, 0));
        leftWing.addOrReplaceChild("left_wingtip", CubeListBuilder.create().texOffs(0, 48)
                .addBox(-21, -0.5f, -2, 21, 1, 12), PartPose.offset(-21, 0, 2));
        PartDefinition rightWing = body.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(0, 48)
                .addBox(0, -0.5f, -4, 22, 1, 20), PartPose.offset(4, -1, 0));
        rightWing.addOrReplaceChild("right_wingtip", CubeListBuilder.create().texOffs(0, 48)
                .addBox(0, -0.5f, -2, 21, 1, 12), PartPose.offset(21, 0, 2));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(88, 0)
                .addBox(-2, -1, 0, 4, 2, 7), PartPose.offset(0, 0, 11));
        tail.addOrReplaceChild("tail_tip", CubeListBuilder.create().texOffs(88, 12)
                .addBox(-1, -0.5f, 0, 2, 1, 5), PartPose.offset(0, 0, 6));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(88, 48)
                .addBox(-1.5f, 0, -1.5f, 3, 8, 3), PartPose.offset(-3, 16, 7));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(88, 48)
                .addBox(-1.5f, 0, -1.5f, 3, 8, 3), PartPose.offset(3, 16, 7));
        return LayerDefinition.create(mesh, 128, 96);
    }

    public DinosModel(ModelPart root, Kind kind) {
        super(root);
        this.kind = kind;
        ModelPart legParent = kind == Kind.PARASAUROLOPHUS && root.hasChild("body") ? root.getChild("body") : root;
        this.leftLeg = legParent.hasChild("left_leg") ? legParent.getChild("left_leg") : null;
        this.rightLeg = legParent.hasChild("right_leg") ? legParent.getChild("right_leg") : null;
        ModelPart wingParent = kind == Kind.PTERANODON && root.hasChild("body") ? root.getChild("body") : root;
        this.leftWing = wingParent.hasChild("left_wing") ? wingParent.getChild("left_wing") : null;
        this.rightWing = wingParent.hasChild("right_wing") ? wingParent.getChild("right_wing") : null;
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);
        float walk = state.walkAnimationPos * 0.6662f;
        float speed = Mth.clamp(state.walkAnimationSpeed, 0, 1);
        if (leftLeg != null && kind != Kind.MEGANEURA) {
            leftLeg.xRot = Mth.cos(walk + Mth.PI) * 0.55f * speed;
            rightLeg.xRot = Mth.cos(walk) * 0.55f * speed;
        }
        if (leftWing != null) {
            float flap = Mth.sin(state.ageInTicks * (kind == Kind.MEGANEURA ? 2.7f : 0.32f))
                    * (kind == Kind.MEGANEURA ? 0.22f : 0.34f);
            if (kind == Kind.PTERANODON && state instanceof State pose && pose.grounded) {
                leftWing.yRot = 1.12f;
                rightWing.yRot = -1.12f;
                flap = 0.10f;
            }
            leftWing.zRot = flap;
            rightWing.zRot = -flap;
        }
    }
}
