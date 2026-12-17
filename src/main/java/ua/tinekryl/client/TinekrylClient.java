package ua.tinekryl.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import ua.tinekryl.TinekrylMod;

public class TinekrylClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(TinekrylModel.LAYER, TinekrylModel::createLayer);
        EntityRendererRegistry.register(TinekrylMod.TINEKRYL, TinekrylRenderer::new);
    }
}
