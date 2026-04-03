package frostycircle.mod1.client.renderers;

import frostycircle.mod1.Mod1;
import frostycircle.mod1.client.models.CrewmateModel;
import frostycircle.mod1.common.entities.Crewmate;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class CrewmateRenderer<T extends Crewmate> extends MobRenderer<T, CrewmateModel<T>>
{

    public CrewmateRenderer(EntityRendererProvider.Context context)
    {
        super(context, new CrewmateModel<>(context.bakeLayer(CrewmateModel.LAYER_LOCATION)), 0.35F);
        this.shadowRadius = 0.4F;
    }

    @Override
    public ResourceLocation getTextureLocation(T entity)
    {
        /*
        String location = switch (getRandomNumber(0, 3))
                {
                    case 0 -> "textures/entity/crewmate_red.png";
                    case 1 -> "textures/entity/crewmate_green.png";
                    case 2 -> "textures/entity/crewmate_blue.png";
                    case 3 -> "textures/entity/crewmate_yellow.png";
                    default -> "textures/entity/crewmate_red.png";
                };
        return new ResourceLocation(Mod1.MOD_ID, location);
         */

        return new ResourceLocation(Mod1.MOD_ID, "textures/entity/crewmate_red.png");
    }

    private int getRandomNumber(int min, int max)
    {
        return (int) ((Math.random() * (max - min)) + min);
    }
}
