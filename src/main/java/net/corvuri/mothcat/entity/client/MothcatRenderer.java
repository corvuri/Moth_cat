package net.corvuri.mothcat.entity.client;

import net.corvuri.mothcat.entity.custom.MothcatEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.model.PigModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.resources.ResourceLocation;

public class MothcatRenderer extends MobRenderer<MothcatEntity, PigModel<MothcatEntity>> {

    public MothcatRenderer(EntityRendererProvider.Context context) {
        super(context, new PigModel<>(context.bakeLayer(ModelLayers.PIG)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(MothcatEntity entity) {
        return new ResourceLocation("minecraft", "textures/entity/pig/pig.png");
    }
}
