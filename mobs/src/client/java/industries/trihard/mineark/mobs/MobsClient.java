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
import net.minecraft.world.entity.Mob;
import com.mojang.blaze3d.vertex.PoseStack;

public final class MobsClient implements ClientModInitializer {
    private static final ModelLayerLocation DODO_LAYER = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(MobsMod.MOD_ID, "dodo"), "main");
    private static final ModelLayerLocation DILO_LAYER = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(MobsMod.MOD_ID, "dilo"), "main");
    private static final ModelLayerLocation MEGANEURA_LAYER = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(MobsMod.MOD_ID, "meganeura"), "main");
    private static final ModelLayerLocation PARASAUROLOPHUS_LAYER = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(MobsMod.MOD_ID, "parasaurolophus"), "main");
    private static final ModelLayerLocation PTERANODON_LAYER = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(MobsMod.MOD_ID, "pteranodon"), "main");

    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(DODO_LAYER, DodoModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(DILO_LAYER, DiloModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(MEGANEURA_LAYER, DinosModel::meganeuraLayer);
        ModelLayerRegistry.registerModelLayer(PARASAUROLOPHUS_LAYER, DinosModel::parasaurolophusLayer);
        ModelLayerRegistry.registerModelLayer(PTERANODON_LAYER, DinosModel::pteranodonLayer);
        EntityRendererRegistry.register(MobsMod.DODO, DodoRenderer::new);
        EntityRendererRegistry.register(MobsMod.DILO, DiloRenderer::new);
        EntityRendererRegistry.register(MobsMod.DILO_SPIT, LlamaSpitRenderer::new);
        EntityRendererRegistry.register(MobsMod.MEGANEURA, context -> new DinoRenderer<>(context,
                new DinosModel(context.bakeLayer(MEGANEURA_LAYER), DinosModel.Kind.MEGANEURA),
                "meganeura", DinosModel.Kind.MEGANEURA, 0.25f));
        EntityRendererRegistry.register(MobsMod.PARASAUROLOPHUS, context -> new DinoRenderer<>(context,
                new DinosModel(context.bakeLayer(PARASAUROLOPHUS_LAYER), DinosModel.Kind.PARASAUROLOPHUS),
                "parasaurolophus", DinosModel.Kind.PARASAUROLOPHUS, 1.5f));
        EntityRendererRegistry.register(MobsMod.PTERANODON, context -> new DinoRenderer<>(context,
                new DinosModel(context.bakeLayer(PTERANODON_LAYER), DinosModel.Kind.PTERANODON),
                "pteranodon", DinosModel.Kind.PTERANODON, 0.8f));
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

    private static final class DinoRenderer<T extends Mob> extends MobRenderer<T, LivingEntityRenderState, DinosModel> {
        private final Identifier texture;
        private final DinosModel.Kind kind;

        private DinoRenderer(EntityRendererProvider.Context context, DinosModel model, String species,
                             DinosModel.Kind kind, float shadow) {
            super(context, model, shadow);
            this.texture = Identifier.fromNamespaceAndPath(MobsMod.MOD_ID, "textures/entity/" + species + ".png");
            this.kind = kind;
        }

        @Override
        public LivingEntityRenderState createRenderState() {
            return new DinosModel.State();
        }

        @Override
        public void extractRenderState(T entity, LivingEntityRenderState state, float partialTick) {
            super.extractRenderState(entity, state, partialTick);
            ((DinosModel.State) state).grounded = entity.onGround();
        }

        @Override
        public Identifier getTextureLocation(LivingEntityRenderState state) {
            return texture;
        }

        @Override
        protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
            float scale = switch (kind) {
                case MEGANEURA -> 0.65f;
                case PARASAUROLOPHUS -> state.isBaby ? 0.45f : 1.0f;
                case PTERANODON -> state.isBaby ? 0.5f : 1.0f;
            };
            poseStack.translate(0, (1.0f - scale) * 1.5f, 0);
            poseStack.scale(scale, scale, scale);
        }
    }
}
