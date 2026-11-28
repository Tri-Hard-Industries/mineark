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
import net.minecraft.world.entity.Pose;

/** Compact Dilophosaurus silhouette with the orange neck frill from the reference sketch. */
public final class DiloModel extends EntityModel<LivingEntityRenderState> {
    private final ModelPart rightHindLeg;
    private final ModelPart leftHindLeg;
    private final ModelPart rightForeLeg;
    private final ModelPart leftForeLeg;
    private final ModelPart tail;
    private final ModelPart tailTip;

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Low, broad torso occupies about 1.5 blocks from snout to hips.
        root.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-6, -4, -8.5f, 12, 8, 17),
                PartPose.offset(0, 13, 7.5f));
        root.addOrReplaceChild("neck",
                CubeListBuilder.create().texOffs(60, 0).addBox(-3, -3.5f, -4, 6, 7, 8),
                PartPose.offset(0, 9.5f, -2));
        root.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(90, 0).addBox(-3, -2.5f, -4, 6, 5, 8),
                PartPose.offset(0, 4, -5));
        root.addOrReplaceChild("head_crest_left",
                CubeListBuilder.create().texOffs(0, 40).addBox(-1, -2, -1.5f, 2, 2, 3),
                PartPose.offset(-1.5f, 2, -5));
        root.addOrReplaceChild("head_crest_right",
                CubeListBuilder.create().texOffs(0, 40).addBox(-1, -2, -1.5f, 2, 2, 3),
                PartPose.offset(1.5f, 2, -5));

        // Long, open jaws with visible block teeth on both sides.
        root.addOrReplaceChild("upper_jaw",
                CubeListBuilder.create().texOffs(0, 28).addBox(-3, -1.5f, -2.5f, 6, 3, 5),
                PartPose.offset(0, 4.5f, -8));
        root.addOrReplaceChild("lower_jaw",
                CubeListBuilder.create().texOffs(24, 28).addBox(-2.5f, -0.75f, -2.5f, 5, 1.5f, 5),
                PartPose.offset(0, 8.5f, -8));

        addTooth(root, "upper_tooth_r1", -2.7f, 5.65f, -9.7f);
        addTooth(root, "upper_tooth_l1", 2.0f, 5.65f, -9.7f);
        addTooth(root, "upper_tooth_r2", -2.7f, 5.65f, -7.8f);
        addTooth(root, "upper_tooth_l2", 2.0f, 5.65f, -7.8f);
        addTooth(root, "lower_tooth_r1", -2.3f, 7.55f, -9.5f);
        addTooth(root, "lower_tooth_l1", 1.6f, 7.55f, -9.5f);
        addTooth(root, "lower_tooth_r2", -2.3f, 7.55f, -7.6f);
        addTooth(root, "lower_tooth_l2", 1.6f, 7.55f, -7.6f);

        // Bright eyes are raised blocks, one on each side of the skull.
        root.addOrReplaceChild("right_eye",
                CubeListBuilder.create().texOffs(72, 28).addBox(-0.3f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offset(-3.1f, 3.5f, -7));
        root.addOrReplaceChild("right_pupil",
                CubeListBuilder.create().texOffs(78, 28).addBox(-0.1f, -0.25f, -0.25f, 0.5f, 0.5f, 0.5f),
                PartPose.offset(-3.45f, 3.5f, -7));
        root.addOrReplaceChild("left_eye",
                CubeListBuilder.create().texOffs(72, 28).addBox(-0.7f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offset(3.1f, 3.5f, -7));
        root.addOrReplaceChild("left_pupil",
                CubeListBuilder.create().texOffs(78, 28).addBox(-0.4f, -0.25f, -0.25f, 0.5f, 0.5f, 0.5f),
                PartPose.offset(3.45f, 3.5f, -7));

        // Six fan blades form the conspicuous orange-and-purple neck frill.
        addFrillBlade(root, "frill_left_upper", true, 8.0f, -2.5f, 0.42f);
        addFrillBlade(root, "frill_left_middle", true, 8.0f, -2.5f, 0.0f);
        addFrillBlade(root, "frill_left_lower", true, 8.0f, -2.5f, -0.42f);
        addFrillBlade(root, "frill_right_upper", false, 8.0f, -2.5f, -0.42f);
        addFrillBlade(root, "frill_right_middle", false, 8.0f, -2.5f, 0.0f);
        addFrillBlade(root, "frill_right_lower", false, 8.0f, -2.5f, 0.42f);

        // Long tapering tail reaches 1 block beyond the body.
        PartDefinition tailBase = root.addOrReplaceChild("tail",
                CubeListBuilder.create().texOffs(60, 20).addBox(-2.5f, -2, 0, 5, 4, 3),
                PartPose.offset(0, 13, 16));
        PartDefinition tailMiddle = tailBase.addOrReplaceChild("tail_middle",
                CubeListBuilder.create().texOffs(82, 20).addBox(-2, -1.5f, 0, 4, 3, 7),
                PartPose.offset(0, 0, 3));
        tailMiddle.addOrReplaceChild("tail_tip",
                CubeListBuilder.create().texOffs(60, 31).addBox(-1, -1, 0, 2, 2, 3),
                PartPose.offset(0, 0, 7));

        PartDefinition rightHind = root.addOrReplaceChild("right_hind_leg",
                CubeListBuilder.create().texOffs(0, 54).addBox(-1.5f, 0, -1.5f, 3, 5, 3),
                PartPose.offset(-3.5f, 14, 11));
        rightHind.addOrReplaceChild("foot",
                CubeListBuilder.create().texOffs(48, 54).addBox(-2, 0, -4, 4, 1, 5),
                PartPose.offset(0, 4, 0));
        PartDefinition leftHind = root.addOrReplaceChild("left_hind_leg",
                CubeListBuilder.create().texOffs(14, 54).addBox(-1.5f, 0, -1.5f, 3, 5, 3),
                PartPose.offset(3.5f, 14, 11));
        leftHind.addOrReplaceChild("foot",
                CubeListBuilder.create().texOffs(68, 54).addBox(-2, 0, -4, 4, 1, 5),
                PartPose.offset(0, 4, 0));

        PartDefinition rightFore = root.addOrReplaceChild("right_fore_leg",
                CubeListBuilder.create().texOffs(28, 54).addBox(-1, 0, -1, 2, 4, 2),
                PartPose.offset(-4, 13, 0));
        rightFore.addOrReplaceChild("claw",
                CubeListBuilder.create().texOffs(86, 54).addBox(-0.5f, 3, -2, 1, 1, 2),
                PartPose.ZERO);
        PartDefinition leftFore = root.addOrReplaceChild("left_fore_leg",
                CubeListBuilder.create().texOffs(38, 54).addBox(-1, 0, -1, 2, 4, 2),
                PartPose.offset(4, 13, 0));
        leftFore.addOrReplaceChild("claw",
                CubeListBuilder.create().texOffs(86, 54).addBox(-0.5f, 3, -2, 1, 1, 2),
                PartPose.ZERO);

        return LayerDefinition.create(mesh, 128, 64);
    }

    private static void addTooth(PartDefinition root, String name, float x, float y, float z) {
        root.addOrReplaceChild(name,
                CubeListBuilder.create().texOffs(108, 28).addBox(-0.35f, 0, -0.5f, 0.7f, 1.2f, 1),
                PartPose.offset(x, y, z));
    }

    private static void addFrillBlade(PartDefinition root, String name, boolean left,
                                      float y, float z, float rotation) {
        root.addOrReplaceChild(name,
                CubeListBuilder.create().texOffs(0, 40)
                        .addBox(left ? -7 : 0, -0.75f, -1.5f, 7, 1.5f, 3),
                PartPose.offsetAndRotation(0, y, z, 0, 0, rotation));
    }

    public DiloModel(ModelPart root) {
        super(root);
        this.rightHindLeg = root.getChild("right_hind_leg");
        this.leftHindLeg = root.getChild("left_hind_leg");
        this.rightForeLeg = root.getChild("right_fore_leg");
        this.leftForeLeg = root.getChild("left_fore_leg");
        this.tail = root.getChild("tail");
        this.tailTip = this.tail.getChild("tail_middle").getChild("tail_tip");
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);
        if (state.pose == Pose.SITTING) {
            // Ordered-to-sit is the wolf's stationary command, but the Dilo stays upright.
            return;
        }

        float walk = state.walkAnimationPos * 0.6662f;
        float stride = 1.25f * state.walkAnimationSpeed;
        this.rightHindLeg.xRot = Mth.cos(walk) * stride;
        this.leftHindLeg.xRot = Mth.cos(walk + Mth.PI) * stride;
        this.rightForeLeg.xRot = Mth.cos(walk + Mth.PI) * stride * 0.65f;
        this.leftForeLeg.xRot = Mth.cos(walk) * stride * 0.65f;
        this.tail.yRot = Mth.sin(state.ageInTicks * 0.08f) * 0.12f;
        this.tailTip.yRot = -this.tail.yRot * 0.5f;
    }
}
