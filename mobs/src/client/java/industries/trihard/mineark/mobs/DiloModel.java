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

/** Connected bipedal Dilophosaurus model with jointed legs and a counterbalancing tail. */
public final class DiloModel extends EntityModel<LivingEntityRenderState> {
    private final ModelPart body;
    private final ModelPart neck;
    private final ModelPart tail;
    private final ModelPart tailMiddle;
    private final ModelPart rightThigh;
    private final ModelPart leftThigh;
    private final ModelPart rightShin;
    private final ModelPart leftShin;
    private final ModelPart rightForeleg;
    private final ModelPart leftForeleg;

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // All torso parts live under one animated body pivot, high enough to leave room for legs.
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(),
                PartPose.offset(0, 12, 7));
        body.addOrReplaceChild("ribcage",
                CubeListBuilder.create().texOffs(0, 0).addBox(-4.5f, -3, -7, 9, 6, 15),
                PartPose.ZERO);
        body.addOrReplaceChild("belly",
                CubeListBuilder.create().texOffs(48, 0).addBox(-3.5f, 0, -6, 7, 3, 12),
                PartPose.ZERO);
        body.addOrReplaceChild("pelvis",
                CubeListBuilder.create().texOffs(0, 40).addBox(-4, -2, 5, 8, 4, 6),
                PartPose.ZERO);

        // Low, broken dorsal ridges give the back a sharper silhouette and echo the reference's
        // layered plates. They follow the spine from the shoulders to the base of the tail.
        addDorsalPlate(body, "spine_front", -4.5f, -2.4f, 0.45f, 4.5f, 0.8f, 3.2f);
        addDorsalPlate(body, "spine_mid", 0, -2.45f, -0.12f, 4.0f, 0.75f, 3.5f);
        addDorsalPlate(body, "spine_rear", 4.2f, -2.35f, -0.4f, 3.5f, 0.7f, 3.0f);

        // Neck pivots at the shoulder and carries every head piece as a connected hierarchy.
        PartDefinition neck = body.addOrReplaceChild("neck",
                CubeListBuilder.create().texOffs(60, 0).addBox(-2.5f, -10, -2, 5, 11, 5),
                PartPose.offsetAndRotation(0, -1, -5, 0.22f, 0, 0));
        PartDefinition head = neck.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(90, 0).addBox(-2.7f, -4, -5, 5.4f, 4, 8),
                PartPose.offset(0, -9, -1));
        head.addOrReplaceChild("cheek_left",
                CubeListBuilder.create().texOffs(90, 0).addBox(-2.8f, -2.8f, -3.6f, 1.2f, 2.4f, 2.8f),
                PartPose.ZERO);
        head.addOrReplaceChild("cheek_right",
                CubeListBuilder.create().texOffs(90, 0).addBox(1.6f, -2.8f, -3.6f, 1.2f, 2.4f, 2.8f),
                PartPose.ZERO);
        head.addOrReplaceChild("snout",
                CubeListBuilder.create().texOffs(0, 28).addBox(-1.8f, -3, -10, 3.6f, 2, 6),
                PartPose.ZERO);
        head.addOrReplaceChild("snout_bridge",
                CubeListBuilder.create().texOffs(48, 28).addBox(-1.45f, -3.2f, -7.6f, 2.9f, 1.5f, 3),
                PartPose.ZERO);
        head.addOrReplaceChild("lower_jaw",
                CubeListBuilder.create().texOffs(24, 28).addBox(-1.8f, -0.8f, -9.5f, 3.6f, 1.2f, 6),
                PartPose.ZERO);
        head.addOrReplaceChild("brow_left",
                CubeListBuilder.create().texOffs(90, 13).addBox(-2.7f, -3.2f, -4.6f, 1.8f, 1, 1),
                PartPose.ZERO);
        head.addOrReplaceChild("brow_right",
                CubeListBuilder.create().texOffs(90, 13).addBox(0.9f, -3.2f, -4.6f, 1.8f, 1, 1),
                PartPose.ZERO);
        addEye(head, "left", true);
        addEye(head, "right", false);
        head.addOrReplaceChild("crest_left",
                CubeListBuilder.create().texOffs(0, 40).addBox(-2.2f, -9, -2.8f, 1.6f, 5, 3),
                PartPose.ZERO);
        head.addOrReplaceChild("crest_right",
                CubeListBuilder.create().texOffs(0, 40).addBox(0.6f, -9, -2.8f, 1.6f, 5, 3),
                PartPose.ZERO);
        addTeeth(head);

        // Upright 24-by-24 pixel fan, stepped at the outside into separate plate-like lobes.
        addFrillPanel(neck, "frill_left_inner_top", -6, -10.5f, 0, 6, 12, 1.5f, false);
        addFrillPanel(neck, "frill_left_inner_bottom", -6, 1.5f, 0, 6, 12, 1.5f, false);
        addFrillPanel(neck, "frill_right_inner_top", 0, -10.5f, 0, 6, 12, 1.5f, false);
        addFrillPanel(neck, "frill_right_inner_bottom", 0, 1.5f, 0, 6, 12, 1.5f, false);
        addFrillPanel(neck, "frill_left_outer_top", -12, -9, 1.5f, 6, 9, 1.5f, true);
        addFrillPanel(neck, "frill_left_outer_bottom", -12, 0, 1.5f, 6, 9, 1.5f, true);
        addFrillPanel(neck, "frill_right_outer_top", 6, -9, 1.5f, 6, 9, 1.5f, true);
        addFrillPanel(neck, "frill_right_outer_bottom", 6, 0, 1.5f, 6, 9, 1.5f, true);

        // Tail pivots at the pelvis and has two connected, progressively smaller sections.
        PartDefinition tail = body.addOrReplaceChild("tail",
                CubeListBuilder.create().texOffs(60, 20).addBox(-2, -1, 0, 4, 3, 7),
                PartPose.offset(0, 0, 10));
        addDorsalPlate(tail, "tail_ridge_base", 2, -0.4f, 1.8f, 3.2f, 0.8f, 2.3f);
        PartDefinition tailMiddle = tail.addOrReplaceChild("tail_middle",
                CubeListBuilder.create().texOffs(82, 20).addBox(-1.5f, -0.8f, 0, 3, 2, 8),
                PartPose.offset(0, 0, 6));
        tailMiddle.addOrReplaceChild("tail_tip",
                CubeListBuilder.create().texOffs(60, 31).addBox(-0.6f, -0.45f, 0, 1.2f, 0.9f, 20),
                PartPose.offset(0, 0, 7));

        // Rotate complete legs from the hip. Shins and broad three-clawed feet are children of thighs.
        addLeg(body, "right", -3, 3);
        addLeg(body, "left", 3, 3);
        addForeleg(body, "right_foreleg", -3.5f);
        addForeleg(body, "left_foreleg", 3.5f);

        return LayerDefinition.create(mesh, 128, 64);
    }

    private static void addLeg(PartDefinition body, String side, float x, float z) {
        PartDefinition thigh = body.addOrReplaceChild(side + "_thigh",
                CubeListBuilder.create().texOffs(0, 54).addBox(-1.5f, 0, -1.5f, 3, 6, 4),
                PartPose.offset(x, 1, z));
        PartDefinition shin = thigh.addOrReplaceChild(side + "_shin",
                CubeListBuilder.create().texOffs(14, 54).addBox(-1, 0, -0.5f, 2, 6, 2),
                PartPose.offset(0, 5, 1));
        PartDefinition foot = shin.addOrReplaceChild("foot",
                CubeListBuilder.create().texOffs(side.equals("right") ? 48 : 68, 54)
                        .addBox(-2, 0, -4, 4, 1.5f, 5),
                PartPose.offset(0, 5, 0));
        for (int i = 0; i < 3; i++) {
            foot.addOrReplaceChild("claw_" + i,
                    CubeListBuilder.create().texOffs(86, 54).addBox(-0.35f, 0, -1.4f, 0.7f, 0.8f, 1.5f),
                    PartPose.offset(-1.25f + i * 1.05f, 0.3f, -3.7f));
        }
    }

    private static void addForeleg(PartDefinition body, String name, float x) {
        body.addOrReplaceChild(name,
                CubeListBuilder.create().texOffs(28, 54).addBox(-0.8f, 0, -0.8f, 1.6f, 4, 1.6f),
                PartPose.offset(x, -1, -4));
    }

    private static void addDorsalPlate(PartDefinition parent, String name, float z, float y,
                                       float depth, float width, float height, float length) {
        parent.addOrReplaceChild(name,
                CubeListBuilder.create().texOffs(0, 40)
                        .addBox(-width / 2, -height, 0, width, height, length),
                PartPose.offset(0, y, z + depth));
    }

    private static void addTeeth(PartDefinition head) {
        for (int i = 0; i < 4; i++) {
            float z = -9.2f + i * 1.5f;
            head.addOrReplaceChild("upper_tooth_" + i,
                    CubeListBuilder.create().texOffs(108, 28).addBox(-0.25f, 0, -0.3f, 0.5f, 1.1f, 0.6f),
                    PartPose.offset(i % 2 == 0 ? -1.5f : 1.1f, -1.7f, z));
        }
        for (int i = 0; i < 3; i++) {
            head.addOrReplaceChild("lower_tooth_" + i,
                    CubeListBuilder.create().texOffs(108, 28).addBox(-0.25f, -1, -0.3f, 0.5f, 1, 0.6f),
                    PartPose.offset(i % 2 == 0 ? -1.3f : 0.9f, -0.5f, -8.8f + i * 1.8f));
        }
    }

    private static void addEye(PartDefinition head, String side, boolean left) {
        float x = left ? -3.45f : 2.65f;
        float pupilX = left ? -3.68f : 3.38f;
        head.addOrReplaceChild(side + "_eye",
                CubeListBuilder.create().texOffs(112, 40).addBox(x, -3.65f, -5.25f, 0.8f, 1.9f, 1.8f),
                PartPose.ZERO);
        head.addOrReplaceChild(side + "_pupil",
                CubeListBuilder.create().texOffs(118, 40).addBox(pupilX, -3.3f, -5.08f, 0.25f, 1.0f, 0.9f),
                PartPose.ZERO);
        head.addOrReplaceChild(side + "_eye_glint",
                CubeListBuilder.create().texOffs(124, 40).addBox(pupilX, -3.12f, -4.96f, 0.28f, 0.25f, 0.25f),
                PartPose.ZERO);
    }

    private static void addFrillPanel(PartDefinition neck, String name, float x, float y, float z,
                                      float width, float height, float depth, boolean outer) {
        final float scale = 0.6f;
        final float centerY = -4.5f;
        final float centerZ = 1.5f;
        float scaledWidth = width * scale;
        float scaledHeight = height * scale;
        float scaledDepth = depth * scale;
        float scaledX = x * scale;
        float scaledY = centerY + (y - centerY) * scale;
        float scaledZ = centerZ + (z - centerZ) * scale;
        neck.addOrReplaceChild(name,
                CubeListBuilder.create().texOffs(outer ? 24 : 0, 34)
                        .addBox(scaledX, -scaledHeight / 2, -scaledDepth / 2,
                                scaledWidth, scaledHeight, scaledDepth),
                PartPose.offset(0, scaledY, scaledZ + scaledDepth / 2));
    }

    public DiloModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.neck = this.body.getChild("neck");
        this.tail = this.body.getChild("tail");
        this.tailMiddle = this.tail.getChild("tail_middle");
        this.rightThigh = this.body.getChild("right_thigh");
        this.leftThigh = this.body.getChild("left_thigh");
        this.rightShin = this.rightThigh.getChild("right_shin");
        this.leftShin = this.leftThigh.getChild("left_shin");
        this.rightForeleg = this.body.getChild("right_foreleg");
        this.leftForeleg = this.body.getChild("left_foreleg");
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);
        if (state.pose == Pose.SITTING) return;

        float walk = state.walkAnimationPos * 0.6662f;
        float amount = Mth.clamp(state.walkAnimationSpeed, 0, 1);
        float stride = 0.75f * amount;
        this.rightThigh.xRot = Mth.cos(walk) * stride;
        this.leftThigh.xRot = Mth.cos(walk + Mth.PI) * stride;
        this.rightShin.xRot = Math.max(0, -Mth.cos(walk)) * 0.55f * amount;
        this.leftShin.xRot = Math.max(0, -Mth.cos(walk + Mth.PI)) * 0.55f * amount;
        this.rightForeleg.xRot = Mth.cos(walk + Mth.PI) * 0.18f * amount;
        this.leftForeleg.xRot = Mth.cos(walk) * 0.18f * amount;
        this.body.xRot = 0;
        this.body.yRot = 0;
        this.neck.xRot = 0.22f;
        this.tail.yRot = 0;
        this.tailMiddle.yRot = 0;
    }
}
