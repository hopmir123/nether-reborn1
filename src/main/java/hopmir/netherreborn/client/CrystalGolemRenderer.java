package hopmir.netherreborn.client;

import hopmir.netherreborn.CrystalGolemEntity;
import hopmir.netherreborn.NetherRebornMobs;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.feature.EyesFeatureRenderer;
import net.minecraft.util.Identifier;

public class CrystalGolemRenderer extends MobEntityRenderer<CrystalGolemEntity, CrystalGolemModel> {
    private static final Identifier TEXTURE = NetherRebornMobs.id("textures/entity/crystal_golem.png");
    private static final RenderLayer GLOW = RenderLayer.getEyes(NetherRebornMobs.id("textures/entity/crystal_golem_glow.png"));

    public CrystalGolemRenderer(EntityRendererFactory.Context context) {
        super(context, new CrystalGolemModel(context.getPart(NetherRebornMobsClient.GOLEM_LAYER)), 0.8F);
        addFeature(new EyesFeatureRenderer<CrystalGolemEntity, CrystalGolemModel>(this) {
            @Override
            public RenderLayer getEyesTexture() {
                return GLOW;
            }
        });
    }

    @Override
    public Identifier getTexture(CrystalGolemEntity entity) {
        return TEXTURE;
    }
}
