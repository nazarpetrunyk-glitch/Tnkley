package ua.tinekryl.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import ua.tinekryl.TinekrylEntity;
import ua.tinekryl.TinekrylMod;

public class TinekrylRenderer extends MobRenderer<TinekrylEntity, TinekrylRenderState, TinekrylModel> {
    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(TinekrylMod.MOD_ID, "textures/entity/tinekryl.png");

    public TinekrylRenderer(EntityRendererProvider.Context context) {
        super(context, new TinekrylModel(context.bakeLayer(TinekrylModel.LAYER)), 0.7F);
    }

    @Override
    public TinekrylRenderState createRenderState() {
        return new TinekrylRenderState();
    }

    @Override
    public void extractRenderState(TinekrylEntity entity, TinekrylRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.flying = !entity.onGround();
        state.pitch = entity.getXRot();
        state.roll = Mth.clamp(Mth.wrapDegrees(entity.getYRot() - entity.yRotO) * 0.04F, -0.5F, 0.5F);
    }

    @Override
    public Identifier getTextureLocation(TinekrylRenderState state) {
        return TEXTURE;
    }
}
