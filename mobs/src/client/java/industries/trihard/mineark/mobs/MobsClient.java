package industries.trihard.mineark.mobs;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.entity.ChickenRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.ChickenRenderState;
import net.minecraft.resources.Identifier;
import com.mojang.blaze3d.vertex.PoseStack;

public final class MobsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(MobsMod.DODO, DodoRenderer::new);
    }

    private static final class DodoRenderer extends ChickenRenderer {
        private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
                MobsMod.MOD_ID, "textures/entity/dodo.png");

        private DodoRenderer(EntityRendererProvider.Context context) {
            super(context);
        }

        @Override
        public Identifier getTextureLocation(ChickenRenderState state) {
            return TEXTURE;
        }

        @Override
        protected void scale(ChickenRenderState state, PoseStack poseStack) {
            poseStack.scale(1.3f, 1.3f, 1.3f);
        }
    }
}
