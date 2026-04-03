package frostycircle.mod1.common.entities;

import frostycircle.mod1.Mod1;
import frostycircle.mod1.core.ModEntities;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class ModEntity extends Animal
{
    //public static final ModelLayerLocation LAYER_LOCATION =  new ModelLayerLocation(new ResourceLocation(Mod1.MOD_ID, "mod_entity"), "main");
    public ModEntity(EntityType<? extends Animal> animal, Level level)
    {
        super(animal, level);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 6.0D).add(Attributes.MOVEMENT_SPEED, 0.25D);
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob mob)
    {
        return ModEntities.MOD_ENTITY.get().create(level);
    }

    @Override
    protected void registerGoals()
    {
        this.goalSelector.addGoal(1, new WaterAvoidingRandomStrollGoal(this, 1.0)); //priority where high number is low priority, goal(mob to which goal applies, speed)
        this.goalSelector.addGoal(2, new TemptGoal(this, 1.2, Ingredient.of(Items.IRON_SWORD), false)); //temptgoal(mob to which goal applies, speed, ingredient of item, loses interest boolean)
        super.registerGoals();
    }
}
