package frostycircle.mod1.client.renderers;

import frostycircle.mod1.Mod1;
import frostycircle.mod1.client.models.ModEntityModel;
import frostycircle.mod1.common.entities.ModEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ModEntityRenderer<T extends ModEntity> extends MobRenderer<T, ModEntityModel<T>>
{

    public ModEntityRenderer(EntityRendererProvider.Context context)
    {
        super(context, new ModEntityModel<>(context.bakeLayer(ModEntityModel.LAYER_LOCATION)), 0.35F);
        this.shadowRadius = 0.4F;
    }

    @Override
    public ResourceLocation getTextureLocation(T entity)
    {
        return new ResourceLocation(Mod1.MOD_ID, "textures/entity/mod_entity.png");
    }
}
