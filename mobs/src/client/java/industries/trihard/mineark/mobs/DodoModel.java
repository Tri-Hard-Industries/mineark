package industries.trihard.mineark.mobs;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.ChickenRenderState;

/** Blocky, full-bodied Dodo silhouette with a visible face and hooked beak. */
public final class DodoModel extends EntityModel<ChickenRenderState> {
    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Broad rounded torso. Cubes overlap slightly to avoid gaps while moving.
        root.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-5, -6, -5, 10, 9, 10),
                PartPose.offset(0, 17, 1));
        root.addOrReplaceChild("belly",
                CubeListBuilder.create().texOffs(0, 20).addBox(-4, -4, -4, 8, 7, 8),
                PartPose.offset(0, 18, 1));

        // Raised neck and head project forward (negative Z is the front).
        root.addOrReplaceChild("neck",
                CubeListBuilder.create().texOffs(36, 0).addBox(-2.5f, -6, -2.5f, 5, 8, 5),
                PartPose.offset(0, 12, -3));
        root.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(36, 14).addBox(-3, -4, -4, 6, 6, 6),
                PartPose.offset(0, 7, -5));
        root.addOrReplaceChild("beak",
                CubeListBuilder.create().texOffs(48, 14).addBox(-2, -2, -5, 4, 3, 5),
                PartPose.offset(0, 8, -9));
        root.addOrReplaceChild("lower_beak",
                CubeListBuilder.create().texOffs(48, 22).addBox(-1.5f, -1, -4, 3, 2, 4),
                PartPose.offset(0, 10, -9));
        root.addOrReplaceChild("crest",
                CubeListBuilder.create().texOffs(0, 0).addBox(-3, -2, -2, 6, 3, 4),
                PartPose.offset(0, 3, -4));

        root.addOrReplaceChild("right_wing",
                CubeListBuilder.create().texOffs(0, 35).addBox(-1, -4, -4, 3, 7, 8),
                PartPose.offset(-4, 16, 1));
        root.addOrReplaceChild("left_wing",
                CubeListBuilder.create().texOffs(0, 35).mirror().addBox(-2, -4, -4, 3, 7, 8),
                PartPose.offset(4, 16, 1));
        root.addOrReplaceChild("tail",
                CubeListBuilder.create().texOffs(22, 35).addBox(-3, -2, 0, 6, 4, 6),
                PartPose.offset(0, 16, 5));
        root.addOrReplaceChild("right_leg",
                CubeListBuilder.create().texOffs(26, 35).addBox(-1, 0, -1, 2, 6, 2)
                        .texOffs(26, 43).addBox(-2, 5, -3, 4, 1, 4),
                PartPose.offset(-2, 18, 1));
        root.addOrReplaceChild("left_leg",
                CubeListBuilder.create().texOffs(26, 35).mirror().addBox(-1, 0, -1, 2, 6, 2)
                        .texOffs(26, 43).mirror().addBox(-2, 5, -3, 4, 1, 4),
                PartPose.offset(2, 18, 1));

        return LayerDefinition.create(mesh, 64, 64);
    }

    public DodoModel(ModelPart root) {
        super(root);
    }
}
