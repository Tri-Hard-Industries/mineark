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

/** Upright, long-legged Dilophosaurus with a narrow torso and a swept neck frill. */
public final class DiloModel extends EntityModel<LivingEntityRenderState> {
    private final ModelPart rightHindThigh;
    private final ModelPart leftHindThigh;
    private final ModelPart rightHindShin;
    private final ModelPart leftHindShin;
    private final ModelPart rightForeLeg;
    private final ModelPart leftForeLeg;
    private final ModelPart tail;
    private final ModelPart tailTip;

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Raise the compact torso well above the ground on long, visible hind legs.
        root.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-5, -3, -8, 10, 6, 16),
                PartPose.offset(0, 8, 7.5f));
        root.addOrReplaceChild("hips",
                CubeListBuilder.create().texOffs(0, 0).addBox(-4, -2, -3, 8, 4, 6),
                PartPose.offset(0, 12, 11));

        // A long, narrow neck connects the raised torso to the high-set skull.
        root.addOrReplaceChild("neck",
                CubeListBuilder.create().texOffs(60, 0).addBox(-2.5f, -5, -3, 5, 10, 6),
                PartPose.offset(0, 3, -1.5f));
        root.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(90, 0).addBox(-2.5f, -2, -3.5f, 5, 4, 7),
                PartPose.offset(0, -4, -5));

        // Twin raised crests, an angular brow, and a narrow projecting snout sharpen the profile.
        root.addOrReplaceChild("head_crest_left",
                CubeListBuilder.create().texOffs(0, 40).addBox(-1, -2, -1.5f, 2, 2, 3),
                PartPose.offset(-1.5f, -9, -5));
        root.addOrReplaceChild("head_crest_right",
                CubeListBuilder.create().texOffs(0, 40).addBox(-1, -2, -1.5f, 2, 2, 3),
                PartPose.offset(1.5f, -9, -5));
        root.addOrReplaceChild("brow_left",
                CubeListBuilder.create().texOffs(90, 13).addBox(-2.8f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offset(-0.2f, -4.7f, -7.2f));
        root.addOrReplaceChild("brow_right",
                CubeListBuilder.create().texOffs(90, 13).addBox(0.8f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offset(0.2f, -4.7f, -7.2f));

        root.addOrReplaceChild("upper_jaw",
                CubeListBuilder.create().texOffs(0, 28).addBox(-2.5f, -1.2f, -2.5f, 5, 2.4f, 5),
                PartPose.offset(0, -2.5f, -8));
        root.addOrReplaceChild("lower_jaw",
                CubeListBuilder.create().texOffs(24, 28).addBox(-2.1f, -0.6f, -2.5f, 4.2f, 1.2f, 5),
                PartPose.offset(0, 1.5f, -8));
        root.addOrReplaceChild("snout_tip",
                CubeListBuilder.create().texOffs(48, 28).addBox(-1.8f, -0.7f, -1.5f, 3.6f, 1.4f, 1.5f),
                PartPose.offset(0, -2.5f, -9.75f));

        // Small triangular teeth remain visible along the open mouth.
        addTooth(root, "upper_tooth_r1", -2.1f, -1.5f, -9.7f);
        addTooth(root, "upper_tooth_l1", 1.4f, -1.5f, -9.7f);
        addTooth(root, "upper_tooth_r2", -2.1f, -1.5f, -7.8f);
        addTooth(root, "upper_tooth_l2", 1.4f, -1.5f, -7.8f);
        addTooth(root, "upper_tooth_r3", -2.1f, -1.5f, -6.3f);
        addTooth(root, "upper_tooth_l3", 1.4f, -1.5f, -6.3f);
        addTooth(root, "lower_tooth_r1", -1.8f, 0.5f, -9.5f);
        addTooth(root, "lower_tooth_l1", 1.1f, 0.5f, -9.5f);
        addTooth(root, "lower_tooth_r2", -1.8f, 0.5f, -7.6f);
        addTooth(root, "lower_tooth_l2", 1.1f, 0.5f, -7.6f);

        root.addOrReplaceChild("right_eye",
                CubeListBuilder.create().texOffs(72, 28).addBox(-0.3f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offset(-2.6f, -4.5f, -7));
        root.addOrReplaceChild("right_pupil",
                CubeListBuilder.create().texOffs(78, 28).addBox(-0.1f, -0.25f, -0.25f, 0.5f, 0.5f, 0.5f),
                PartPose.offset(-2.95f, -4.5f, -7));
        root.addOrReplaceChild("left_eye",
                CubeListBuilder.create().texOffs(72, 28).addBox(-0.7f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offset(2.6f, -4.5f, -7));
        root.addOrReplaceChild("left_pupil",
                CubeListBuilder.create().texOffs(78, 28).addBox(-0.4f, -0.25f, -0.25f, 0.5f, 0.5f, 0.5f),
                PartPose.offset(2.95f, -4.5f, -7));

        // Broad, overlapping orange blades read as a fan instead of separate short spokes.
        addFrillBlade(root, "frill_left_upper", true, 4.5f, -2.5f, 0.5f);
        addFrillBlade(root, "frill_left_middle", true, 4.5f, -2.5f, 0.0f);
        addFrillBlade(root, "frill_left_lower", true, 4.5f, -2.5f, -0.5f);
        addFrillBlade(root, "frill_right_upper", false, 4.5f, -2.5f, -0.5f);
        addFrillBlade(root, "frill_right_middle", false, 4.5f, -2.5f, 0.0f);
        addFrillBlade(root, "frill_right_lower", false, 4.5f, -2.5f, 0.5f);

        PartDefinition tailBase = root.addOrReplaceChild("tail",
                CubeListBuilder.create().texOffs(60, 20).addBox(-2, -1.5f, 0, 4, 3, 3),
                PartPose.offset(0, 8, 16));
        PartDefinition tailMiddle = tailBase.addOrReplaceChild("tail_middle",
                CubeListBuilder.create().texOffs(82, 20).addBox(-1.5f, -1, 0, 3, 2, 7),
                PartPose.offset(0, 0, 3));
        tailMiddle.addOrReplaceChild("tail_tip",
                CubeListBuilder.create().texOffs(60, 31).addBox(-0.75f, -0.6f, 0, 1.5f, 1.2f, 3),
                PartPose.offset(0, 0, 7));

        PartDefinition rightThigh = root.addOrReplaceChild("right_hind_thigh",
                CubeListBuilder.create().texOffs(0, 54).addBox(-1.5f, 0, -2, 3, 7, 4),
                PartPose.offset(-3, 12, 11));
        PartDefinition rightShin = root.addOrReplaceChild("right_hind_shin",
                CubeListBuilder.create().texOffs(14, 54).addBox(-1, 0, -1, 2, 5, 2),
                PartPose.offset(-3, 18, 11));
        PartDefinition rightFoot = rightShin.addOrReplaceChild("foot",
                CubeListBuilder.create().texOffs(48, 54).addBox(-2, 0, -4, 4, 1, 5),
                PartPose.offset(0, 5, 0));
        addHindClaws(rightFoot);

        PartDefinition leftThigh = root.addOrReplaceChild("left_hind_thigh",
                CubeListBuilder.create().texOffs(0, 54).addBox(-1.5f, 0, -2, 3, 7, 4),
                PartPose.offset(3, 12, 11));
        PartDefinition leftShin = root.addOrReplaceChild("left_hind_shin",
                CubeListBuilder.create().texOffs(14, 54).addBox(-1, 0, -1, 2, 5, 2),
                PartPose.offset(3, 18, 11));
        PartDefinition leftFoot = leftShin.addOrReplaceChild("foot",
                CubeListBuilder.create().texOffs(68, 54).addBox(-2, 0, -4, 4, 1, 5),
                PartPose.offset(0, 5, 0));
        addHindClaws(leftFoot);

        PartDefinition rightFore = root.addOrReplaceChild("right_fore_leg",
                CubeListBuilder.create().texOffs(28, 54).addBox(-1, 0, -1, 2, 4, 2),
                PartPose.offset(-4.8f, 8, -0.3f));
        rightFore.addOrReplaceChild("claw",
                CubeListBuilder.create().texOffs(86, 54).addBox(-0.5f, 3, -2, 1, 1, 2),
                PartPose.ZERO);
        PartDefinition leftFore = root.addOrReplaceChild("left_fore_leg",
                CubeListBuilder.create().texOffs(38, 54).addBox(-1, 0, -1, 2, 4, 2),
                PartPose.offset(4.8f, 8, -0.3f));
        leftFore.addOrReplaceChild("claw",
                CubeListBuilder.create().texOffs(86, 54).addBox(-0.5f, 3, -2, 1, 1, 2),
                PartPose.ZERO);

        return LayerDefinition.create(mesh, 128, 64);
    }

    private static void addTooth(PartDefinition root, String name, float x, float y, float z) {
        root.addOrReplaceChild(name,
                CubeListBuilder.create().texOffs(108, 28).addBox(-0.28f, 0, -0.4f, 0.56f, 1.4f, 0.8f),
                PartPose.offset(x, y, z));
    }

    private static void addHindClaws(PartDefinition foot) {
        addHindClaw(foot, "inner_claw", -1.25f);
        addHindClaw(foot, "middle_claw", -0.35f);
        addHindClaw(foot, "outer_claw", 0.55f);
    }

    private static void addHindClaw(PartDefinition foot, String name, float x) {
        foot.addOrReplaceChild(name,
                CubeListBuilder.create().texOffs(86, 54).addBox(0, 0, -1.3f, 0.7f, 0.8f, 1.3f),
                PartPose.offset(x, 0.2f, -3.8f));
    }

    private static void addFrillBlade(PartDefinition root, String name, boolean left,
                                      float y, float z, float rotation) {
        root.addOrReplaceChild(name,
                CubeListBuilder.create().texOffs(0, 40).addBox(left ? -7 : 0, -1, -2, 7, 2, 4),
                PartPose.offsetAndRotation(0, y, z, 0, 0, rotation));
    }

    public DiloModel(ModelPart root) {
        super(root);
        this.rightHindThigh = root.getChild("right_hind_thigh");
        this.leftHindThigh = root.getChild("left_hind_thigh");
        this.rightHindShin = root.getChild("right_hind_shin");
        this.leftHindShin = root.getChild("left_hind_shin");
        this.rightForeLeg = root.getChild("right_fore_leg");
        this.leftForeLeg = root.getChild("left_fore_leg");
        this.tail = root.getChild("tail");
        this.tailTip = this.tail.getChild("tail_middle").getChild("tail_tip");
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);
        if (state.pose == Pose.SITTING) {
            return;
        }

        float walk = state.walkAnimationPos * 0.6662f;
        float stride = 1.2f * state.walkAnimationSpeed;
        this.rightHindThigh.xRot = Mth.cos(walk) * stride;
        this.leftHindThigh.xRot = Mth.cos(walk + Mth.PI) * stride;
        this.rightHindShin.xRot = -Mth.cos(walk) * stride * 0.45f;
        this.leftHindShin.xRot = -Mth.cos(walk + Mth.PI) * stride * 0.45f;
        this.rightForeLeg.xRot = Mth.cos(walk + Mth.PI) * stride * 0.35f;
        this.leftForeLeg.xRot = Mth.cos(walk) * stride * 0.35f;
        this.tail.yRot = Mth.sin(state.ageInTicks * 0.08f) * 0.12f;
        this.tailTip.yRot = -this.tail.yRot * 0.5f;
    }
}
