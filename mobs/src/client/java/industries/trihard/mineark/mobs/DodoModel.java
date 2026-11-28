package industries.trihard.mineark.mobs;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.ChickenRenderState;
import net.minecraft.util.Mth;

/** Full-bodied blocky Dodo model, animated with the inherited chicken movement state. */
public final class DodoModel extends EntityModel<ChickenRenderState> {
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;
    private final ModelPart rightWing;
    private final ModelPart leftWing;

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // One continuous torso prevents the hollow, disconnected look from the first model.
        root.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-5, -6, -5, 10, 9, 10),
                PartPose.offset(0, 17, 1));

        root.addOrReplaceChild("neck",
                CubeListBuilder.create().texOffs(42, 0).addBox(-2.5f, -6, -2.5f, 5, 8, 5),
                PartPose.offset(0, 12, -3));
        root.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(64, 0).addBox(-3, -4, -4, 6, 6, 6),
                PartPose.offset(0, 7, -5));

        // Two-part hooked bill, projecting forward from the face.
        root.addOrReplaceChild("beak",
                CubeListBuilder.create().texOffs(90, 0).addBox(-2, -2, -5, 4, 3, 5),
                PartPose.offset(0, 8, -9));
        root.addOrReplaceChild("lower_beak",
                CubeListBuilder.create().texOffs(90, 9).addBox(-1.5f, -1, -4, 3, 2, 4),
                PartPose.offset(0, 10, -9));

        // Layered slate crest behind the crown, in the style of the supplied sketch.
        root.addOrReplaceChild("crest_lower",
                CubeListBuilder.create().texOffs(108, 0).addBox(-3, -2, -2, 6, 3, 4),
                PartPose.offset(0, 2, -4));
        root.addOrReplaceChild("crest_upper",
                CubeListBuilder.create().texOffs(108, 8).addBox(-2, -2, -1.5f, 4, 2, 3),
                PartPose.offset(0, 0, -4));
        root.addOrReplaceChild("crest_tip",
                CubeListBuilder.create().texOffs(108, 14).addBox(-1.5f, -1, -1, 3, 1, 2),
                PartPose.offset(0, -1, -4));

        // Orange eyes sit on both sides of the head, with dark pupils facing outward.
        root.addOrReplaceChild("right_eye",
                CubeListBuilder.create().texOffs(62, 32).addBox(-0.25f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offset(-3.15f, 5.5f, -7));
        root.addOrReplaceChild("right_pupil",
                CubeListBuilder.create().texOffs(68, 32).addBox(-0.1f, -0.25f, -0.25f, 0.45f, 0.5f, 0.5f),
                PartPose.offset(-3.5f, 5.5f, -7));
        root.addOrReplaceChild("left_eye",
                CubeListBuilder.create().texOffs(62, 32).addBox(-0.75f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offset(3.15f, 5.5f, -7));
        root.addOrReplaceChild("left_pupil",
                CubeListBuilder.create().texOffs(68, 32).addBox(-0.35f, -0.25f, -0.25f, 0.45f, 0.5f, 0.5f),
                PartPose.offset(3.5f, 5.5f, -7));

        root.addOrReplaceChild("right_wing",
                CubeListBuilder.create().texOffs(42, 16).addBox(-1.5f, -3.5f, -4, 3, 7, 8),
                PartPose.offset(-4, 16, 1));
        root.addOrReplaceChild("left_wing",
                CubeListBuilder.create().texOffs(66, 16).addBox(-1.5f, -3.5f, -4, 3, 7, 8),
                PartPose.offset(4, 16, 1));
        root.addOrReplaceChild("tail",
                CubeListBuilder.create().texOffs(90, 17).addBox(-3, -2, 0, 6, 4, 6),
                PartPose.offset(0, 16, 5));

        PartDefinition rightLeg = root.addOrReplaceChild("right_leg",
                CubeListBuilder.create().texOffs(0, 22).addBox(-1, 0, -1, 2, 6, 2),
                PartPose.offset(-2, 18, 1));
        rightLeg.addOrReplaceChild("foot",
                CubeListBuilder.create().texOffs(20, 22).addBox(-2, 0, -4, 4, 1, 5),
                PartPose.offset(0, 5, 0));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg",
                CubeListBuilder.create().texOffs(10, 22).addBox(-1, 0, -1, 2, 6, 2),
                PartPose.offset(2, 18, 1));
        leftLeg.addOrReplaceChild("foot",
                CubeListBuilder.create().texOffs(40, 32).addBox(-2, 0, -4, 4, 1, 5),
                PartPose.offset(0, 5, 0));

        return LayerDefinition.create(mesh, 128, 64);
    }

    public DodoModel(ModelPart root) {
        super(root);
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
        this.rightWing = root.getChild("right_wing");
        this.leftWing = root.getChild("left_wing");
    }

    @Override
    public void setupAnim(ChickenRenderState state) {
        super.setupAnim(state);

        float walk = state.walkAnimationPos * 0.6662f;
        this.rightLeg.xRot = Mth.cos(walk) * 1.4f * state.walkAnimationSpeed;
        this.leftLeg.xRot = Mth.cos(walk + Mth.PI) * 1.4f * state.walkAnimationSpeed;

        float flap = (Mth.sin(state.flap) + 1.0f) * state.flapSpeed;
        this.rightWing.zRot = flap * 0.65f;
        this.leftWing.zRot = -flap * 0.65f;
    }
}
