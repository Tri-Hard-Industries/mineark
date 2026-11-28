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
import net.minecraft.client.renderer.rendertype.RenderTypes;

/** Pixel-scale prototype models for the three species from the design brief. */
public final class DinosModel extends EntityModel<LivingEntityRenderState> {
    public enum Kind { MEGANEURA, PARASAUROLOPHUS, PTERANODON }

    static final class State extends LivingEntityRenderState { boolean grounded; }

    private final Kind kind;
    private final ModelPart body;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    private final ModelPart leftWing;
    private final ModelPart rightWing;

    public static LayerDefinition meganeuraLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2, 15, -4, 4, 4, 7)
                .texOffs(24, 0).addBox(-2, 15, -7, 4, 3, 4)
                .texOffs(42, 0).addBox(-3.5f, 14.5f, -7, 2.5f, 3, 3)
                .texOffs(55, 0).addBox(-2.1f, 18, -3, 1, 3, 1)
                .texOffs(55, 0).addBox(-2.1f, 18, -1, 1, 3, 1)
                .texOffs(55, 0).addBox(-2.1f, 18, 1, 1, 3, 1)
                .texOffs(42, 0).addBox(1, 14.5f, -7, 2.5f, 3, 3)
                .texOffs(55, 0).addBox(1.1f, 18, -3, 1, 3, 1)
                .texOffs(55, 0).addBox(1.1f, 18, -1, 1, 3, 1)
                .texOffs(55, 0).addBox(1.1f, 18, 1, 1, 3, 1)
                .texOffs(61, 0).addBox(-1.5f, 16, 2, 3, 2, 2)
                .texOffs(73, 0).addBox(-1.5f, 16, 4, 3, 2, 2)
                .texOffs(73, 0).addBox(-1.5f, 16, 6, 3, 2, 2)
                .texOffs(61, 0).addBox(-1.5f, 16, 8, 3, 2, 2)
                .texOffs(85, 0).addBox(-1, 16, 10, 2, 2, 2)
                .texOffs(85, 0).addBox(-1, 16, 12, 2, 2, 2)
                .texOffs(95, 0).addBox(-1, 16, 14, 2, 2, 2), PartPose.offset(0, 0, 0));
        body.addOrReplaceChild("left_wing", CubeListBuilder.create()
                .texOffs(105, 0).addBox(-4, 0, 0, 4, 0.5f, 2)
                .texOffs(119, 0).addBox(-10, 0, -1, 6, 0.5f, 3)
                .texOffs(105, 0).addBox(-14, 0, -2, 4, 0.5f, 2)
                .texOffs(139, 0).addBox(-16, 0, -2, 2, 0.5f, 1), PartPose.offset(-1.8f, 15.5f, -3));
        body.addOrReplaceChild("left_hindwing", CubeListBuilder.create()
                .texOffs(105, 0).addBox(-4, 0, 0, 4, 0.5f, 2)
                .texOffs(119, 0).addBox(-10, 0, 1, 6, 0.5f, 3)
                .texOffs(105, 0).addBox(-14, 0, 2, 4, 0.5f, 2)
                .texOffs(139, 0).addBox(-16, 0, 3, 2, 0.5f, 1), PartPose.offset(-1.8f, 15.5f, 0));
        body.addOrReplaceChild("right_wing", CubeListBuilder.create()
                .texOffs(105, 0).addBox(0, 0, 0, 4, 0.5f, 2)
                .texOffs(119, 0).addBox(4, 0, -1, 6, 0.5f, 3)
                .texOffs(105, 0).addBox(10, 0, -2, 4, 0.5f, 2)
                .texOffs(139, 0).addBox(14, 0, -2, 2, 0.5f, 1), PartPose.offset(1.8f, 15.5f, -3));
        body.addOrReplaceChild("right_hindwing", CubeListBuilder.create()
                .texOffs(105, 0).addBox(0, 0, 0, 4, 0.5f, 2)
                .texOffs(119, 0).addBox(4, 0, 1, 6, 0.5f, 3)
                .texOffs(105, 0).addBox(10, 0, 2, 4, 0.5f, 2)
                .texOffs(139, 0).addBox(14, 0, 3, 2, 0.5f, 1), PartPose.offset(1.8f, 15.5f, 0));
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition parasaurolophusLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-10, -15, -14, 20, 17, 15)
                .texOffs(72, 0).addBox(-12, -16, -5, 24, 20, 19)
                .texOffs(160, 0).addBox(-10, -13, 11, 20, 15, 9)
                .texOffs(0, 41).addBox(-8, 0, -10, 16, 6, 21)
                .texOffs(76, 41).addBox(-7, -22, -17, 14, 14, 13)
                .texOffs(132, 41).addBox(-6, -29, -21, 12, 13, 11)
                .texOffs(180, 41).addBox(-5, -33, -27, 10, 10, 13)
                .texOffs(0, 70).addBox(-4, -29, -34, 8, 5, 10)
                .texOffs(38, 70).addBox(-4, -26, -33, 8, 3, 9)
                .texOffs(74, 70).addBox(-3, -36, -23, 6, 5, 9)
                .texOffs(106, 70).addBox(-2, -39, -18, 4, 5, 12)
                .texOffs(140, 70).addBox(-2, -40, -8, 4, 4, 6)
                .texOffs(162, 70).addBox(-1, -17, -11, 2, 4, 3)
                .texOffs(162, 70).addBox(-1, -17, -7, 2, 4, 3)
                .texOffs(162, 70).addBox(-1, -19, -3, 2, 4, 3)
                .texOffs(162, 70).addBox(-1, -19, 1, 2, 4, 3)
                .texOffs(162, 70).addBox(-1, -19, 5, 2, 4, 3)
                .texOffs(162, 70).addBox(-1, -19, 9, 2, 4, 3)
                .texOffs(162, 70).addBox(-1, -17, 13, 2, 4, 3)
                .texOffs(174, 70).addBox(-5.5f, -32, -25, 1, 3, 3)
                .texOffs(184, 70).addBox(-5.9f, -32, -24, 1, 2, 1)
                .texOffs(174, 70).addBox(4.5f, -32, -25, 1, 3, 3)
                .texOffs(184, 70).addBox(4.9f, -32, -24, 1, 2, 1), PartPose.offset(0, 0, 0));
        body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(190, 70).addBox(-7.5f, -6, 0, 15, 12, 10)
                .texOffs(0, 94).addBox(-5.5f, -4.5f, 9, 11, 9, 9)
                .texOffs(42, 94).addBox(-3.5f, -3, 17, 7, 6, 8)
                .texOffs(74, 94).addBox(-1.5f, -1.5f, 24, 3, 3, 6), PartPose.offset(0, -8, 16));
        body.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(94, 94).addBox(-4, -5, -6, 8, 18, 12)
                .texOffs(136, 94).addBox(-3, 10, -3, 6, 10, 8)
                .texOffs(166, 94).addBox(-2.5f, 18, 1, 5, 9, 5)
                .texOffs(188, 94).addBox(-3, 25, -3, 6, 3, 9), PartPose.offset(-8, -4, 10));
        body.addOrReplaceChild("left_foreleg", CubeListBuilder.create()
                .texOffs(220, 94).addBox(-2.5f, 0, -3, 5, 13, 6)
                .texOffs(0, 126).addBox(-2, 11, -1, 4, 15, 5)
                .texOffs(20, 126).addBox(-2.5f, 25, -3, 5, 3, 7), PartPose.offset(-7, -4, -9));
        body.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(94, 94).addBox(-4, -5, -6, 8, 18, 12)
                .texOffs(136, 94).addBox(-3, 10, -3, 6, 10, 8)
                .texOffs(166, 94).addBox(-2.5f, 18, 1, 5, 9, 5)
                .texOffs(188, 94).addBox(-3, 25, -3, 6, 3, 9), PartPose.offset(8, -4, 10));
        body.addOrReplaceChild("right_foreleg", CubeListBuilder.create()
                .texOffs(220, 94).addBox(-2.5f, 0, -3, 5, 13, 6)
                .texOffs(0, 126).addBox(-2, 11, -1, 4, 15, 5)
                .texOffs(20, 126).addBox(-2.5f, 25, -3, 5, 3, 7), PartPose.offset(7, -4, -9));
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition pteranodonLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6, 1, -10, 12, 12, 14)
                .texOffs(54, 0).addBox(-5, 2, 2, 10, 10, 10)
                .texOffs(96, 0).addBox(-3, 4, 10, 6, 6, 8)
                .texOffs(126, 0).addBox(-2, 5, 17, 4, 3, 5)
                .texOffs(146, 0).addBox(-4, 0, -14, 8, 10, 9)
                .texOffs(182, 0).addBox(-3, -6, -17, 6, 11, 8)
                .texOffs(212, 0).addBox(-4, -10, -21, 8, 8, 10)
                .texOffs(0, 28).addBox(-3, -7, -28, 6, 4, 9)
                .texOffs(32, 28).addBox(-2, -6, -33, 4, 3, 6)
                .texOffs(54, 28).addBox(-1, -6, -35, 2, 2, 3)
                .texOffs(66, 28).addBox(-2, -12, -18, 4, 5, 10)
                .texOffs(96, 28).addBox(-1.5f, -14, -10, 3, 4, 8)
                .texOffs(120, 28).addBox(-1, -16, -4, 2, 3, 5)
                .texOffs(136, 28).addBox(-4.5f, -8, -19, 1, 2, 3)
                .texOffs(146, 28).addBox(-4.9f, -8, -18, 1, 1, 1)
                .texOffs(136, 28).addBox(3.5f, -8, -19, 1, 2, 3)
                .texOffs(146, 28).addBox(3.9000000000000004f, -8, -18, 1, 1, 1), PartPose.offset(0, 0, 0));
        PartDefinition left_wing = body.addOrReplaceChild("left_wing", CubeListBuilder.create()
                .texOffs(152, 28).addBox(-5, 0, -2, 5, 1, 17)
                .texOffs(198, 28).addBox(-5, -1, -2, 5, 2, 2)
                .texOffs(214, 28).addBox(-10, 0, -3, 5, 1, 15)
                .texOffs(198, 28).addBox(-10, -1, -3, 5, 2, 2)
                .texOffs(0, 48).addBox(-15, 0, -4, 5, 1, 13)
                .texOffs(198, 28).addBox(-15, -1, -4, 5, 2, 2)
                .texOffs(38, 48).addBox(-20, 0, -5, 5, 1, 11)
                .texOffs(198, 28).addBox(-20, -1, -5, 5, 2, 2), PartPose.offset(-5, 4, -6));
        left_wing.addOrReplaceChild("left_tip", CubeListBuilder.create()
                .texOffs(72, 48).addBox(-6, 0, 0, 6, 1, 10)
                .texOffs(106, 48).addBox(-6, -0.5f, 0, 6, 1, 1)
                .texOffs(122, 48).addBox(-11, 0, 1, 5, 1, 8)
                .texOffs(150, 48).addBox(-11, -0.5f, 1, 5, 1, 1)
                .texOffs(164, 48).addBox(-16, 0, 2, 5, 1, 6)
                .texOffs(150, 48).addBox(-16, -0.5f, 2, 5, 1, 1)
                .texOffs(188, 48).addBox(-20, 0, 3, 4, 1, 4)
                .texOffs(206, 48).addBox(-20, -0.5f, 3, 4, 1, 1)
                .texOffs(218, 48).addBox(-23, 0, 4, 3, 1, 2)
                .texOffs(230, 48).addBox(-23, -0.5f, 4, 3, 1, 1), PartPose.offset(-20, 0, -5));
        body.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(240, 48).addBox(-1.5f, 0, -1, 3, 7, 4)
                .texOffs(0, 64).addBox(-1, 6, 1, 2, 6, 3)
                .texOffs(12, 64).addBox(-1.5f, 11, -2, 3, 2, 6), PartPose.offset(-3, 11, 6));
        PartDefinition right_wing = body.addOrReplaceChild("right_wing", CubeListBuilder.create()
                .texOffs(152, 28).addBox(0, 0, -2, 5, 1, 17)
                .texOffs(198, 28).addBox(0, -1, -2, 5, 2, 2)
                .texOffs(214, 28).addBox(5, 0, -3, 5, 1, 15)
                .texOffs(198, 28).addBox(5, -1, -3, 5, 2, 2)
                .texOffs(0, 48).addBox(10, 0, -4, 5, 1, 13)
                .texOffs(198, 28).addBox(10, -1, -4, 5, 2, 2)
                .texOffs(38, 48).addBox(15, 0, -5, 5, 1, 11)
                .texOffs(198, 28).addBox(15, -1, -5, 5, 2, 2), PartPose.offset(5, 4, -6));
        right_wing.addOrReplaceChild("right_tip", CubeListBuilder.create()
                .texOffs(72, 48).addBox(0, 0, 0, 6, 1, 10)
                .texOffs(106, 48).addBox(0, -0.5f, 0, 6, 1, 1)
                .texOffs(122, 48).addBox(6, 0, 1, 5, 1, 8)
                .texOffs(150, 48).addBox(6, -0.5f, 1, 5, 1, 1)
                .texOffs(164, 48).addBox(11, 0, 2, 5, 1, 6)
                .texOffs(150, 48).addBox(11, -0.5f, 2, 5, 1, 1)
                .texOffs(188, 48).addBox(16, 0, 3, 4, 1, 4)
                .texOffs(206, 48).addBox(16, -0.5f, 3, 4, 1, 1)
                .texOffs(218, 48).addBox(20, 0, 4, 3, 1, 2)
                .texOffs(230, 48).addBox(20, -0.5f, 4, 3, 1, 1), PartPose.offset(20, 0, -5));
        body.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(240, 48).addBox(-1.5f, 0, -1, 3, 7, 4)
                .texOffs(0, 64).addBox(-1, 6, 1, 2, 6, 3)
                .texOffs(12, 64).addBox(-1.5f, 11, -2, 3, 2, 6), PartPose.offset(3, 11, 6));
        return LayerDefinition.create(mesh, 256, 256);
    }

    public DinosModel(ModelPart root, Kind kind) {
        super(root, kind == Kind.MEGANEURA ? RenderTypes::entityTranslucent : RenderTypes::entityCutout);
        this.kind = kind;
        this.body = root.getChild("body");
        ModelPart legParent = root.getChild("body");
        this.leftLeg = legParent.hasChild("left_leg") ? legParent.getChild("left_leg") : null;
        this.rightLeg = legParent.hasChild("right_leg") ? legParent.getChild("right_leg") : null;
        ModelPart wingParent = root.getChild("body");
        this.leftWing = wingParent.hasChild("left_wing") ? wingParent.getChild("left_wing") : null;
        this.rightWing = wingParent.hasChild("right_wing") ? wingParent.getChild("right_wing") : null;
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);
        float walk = state.walkAnimationPos * 0.6662f;
        float speed = Mth.clamp(state.walkAnimationSpeed, 0, 1);
        if (kind == Kind.MEGANEURA) {
            float phase = state.ageInTicks * 2.2f;
            leftWing.zRot = Mth.sin(phase) * 0.24f;
            rightWing.zRot = -leftWing.zRot;
            body.getChild("left_hindwing").zRot = Mth.sin(phase - 0.9f) * 0.20f;
            body.getChild("right_hindwing").zRot = -body.getChild("left_hindwing").zRot;
            return;
        }

        leftLeg.xRot = -Mth.cos(walk) * 0.42f * speed;
        rightLeg.xRot = -leftLeg.xRot;
        if (kind == Kind.PARASAUROLOPHUS) {
            body.getChild("left_foreleg").xRot = rightLeg.xRot;
            body.getChild("right_foreleg").xRot = leftLeg.xRot;
            body.getChild("tail").yRot = Mth.sin(walk) * speed * 0.10f;
            return;
        }

        boolean grounded = ((State) state).grounded;
        float fold = grounded ? 1.0f : 0.0f;
        leftWing.yRot = fold * 1.24f;
        rightWing.yRot = -leftWing.yRot;
        leftWing.getChild("left_tip").yRot = -fold * 2.88f;
        rightWing.getChild("right_tip").yRot = --fold * 2.88f;
        float flap = grounded ? 0.12f : Mth.sin(state.ageInTicks * 0.31f) * 0.31f;
        leftWing.zRot = flap;
        rightWing.zRot = -flap;
        if (!grounded) {
            leftLeg.xRot = 0.95f;
            rightLeg.xRot = 0.95f;
        }
    }
}
