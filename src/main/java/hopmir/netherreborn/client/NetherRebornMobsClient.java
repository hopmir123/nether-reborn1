package hopmir.netherreborn.client;

import hopmir.netherreborn.NetherRebornMobs;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;

public class NetherRebornMobsClient implements ClientModInitializer {
    public static final EntityModelLayer GOLEM_LAYER = new EntityModelLayer(NetherRebornMobs.id("crystal_golem"), "main");

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(GOLEM_LAYER, CrystalGolemModel::getTexturedModelData);
        EntityRendererRegistry.register(NetherRebornMobs.CRYSTAL_GOLEM, CrystalGolemRenderer::new);
        EntityRendererRegistry.register(NetherRebornMobs.SHARD, FlyingItemEntityRenderer::new);
    }
}
