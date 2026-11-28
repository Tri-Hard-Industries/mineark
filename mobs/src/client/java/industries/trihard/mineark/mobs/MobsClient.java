package industries.trihard.mineark.mobs;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.ChickenRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.LlamaSpitRenderer;
import net.minecraft.resources.Identifier;
import com.mojang.blaze3d.vertex.PoseStack;

public final class MobsClient implements ClientModInitializer {
    private static final ModelLayerLocation DODO_LAYER = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(MobsMod.MOD_ID, "dodo"), "main");
    private static final ModelLayerLocation DILO_LAYER = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(MobsMod.MOD_ID, "dilo"), "main");

    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(DODO_LAYER, DodoModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(DILO_LAYER, DiloModel::createBodyLayer);
        EntityRendererRegistry.register(MobsMod.DODO, DodoRenderer::new);
        EntityRendererRegistry.register(MobsMod.DILO, DiloRenderer::new);
        EntityRendererRegistry.register(MobsMod.DILO_SPIT, LlamaSpitRenderer::new);
    }

    private static final class DodoRenderer extends MobRenderer<DodoEntity, ChickenRenderState, DodoModel> {
        private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
                MobsMod.MOD_ID, "textures/entity/dodo.png");

        private DodoRenderer(EntityRendererProvider.Context context) {
            super(context, new DodoModel(context.bakeLayer(DODO_LAYER)), 0.45f);
        }

        @Override
        public ChickenRenderState createRenderState() {
            return new ChickenRenderState();
        }

        @Override
        public void extractRenderState(DodoEntity entity, ChickenRenderState state, float partialTick) {
            super.extractRenderState(entity, state, partialTick);
            state.flap = entity.flap;
            state.flapSpeed = entity.flapSpeed;
        }

        @Override
        public Identifier getTextureLocation(ChickenRenderState state) {
            return TEXTURE;
        }

        @Override
        protected void scale(ChickenRenderState state, PoseStack poseStack) {
            float scale = state.isBaby ? 0.55f : 1.0f;
            poseStack.scale(scale, scale, scale);
        }
    }

    private static final class DiloRenderer extends MobRenderer<DilophosaurusEntity, LivingEntityRenderState, DiloModel> {
        private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
                MobsMod.MOD_ID, "textures/entity/dilo.png");

        private DiloRenderer(EntityRendererProvider.Context context) {
            super(context, new DiloModel(context.bakeLayer(DILO_LAYER)), 0.58f);
        }

        @Override
        public LivingEntityRenderState createRenderState() {
            return new LivingEntityRenderState();
        }

        @Override
        public Identifier getTextureLocation(LivingEntityRenderState state) {
            return TEXTURE;
        }

        @Override
        protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
            float scale = state.isBaby ? 0.55f : 1.05f;
            poseStack.scale(scale, scale, scale);
        }
    }
}
