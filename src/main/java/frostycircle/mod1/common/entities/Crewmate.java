package frostycircle.mod1.common.entities;

import frostycircle.mod1.core.ModEntities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class Crewmate extends Animal
{
    public Crewmate(EntityType<? extends Animal> animal, Level level)
    {
        super(animal, level);
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 6.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.ATTACK_DAMAGE, 2.0D)
                .add(Attributes.ATTACK_KNOCKBACK, 20D);
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob mob)
    {
        return ModEntities.CREWMATE.get().create(level);
    }

    @Override
    protected void registerGoals()
    {
        //this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0)); //priority where high number is low priority, goal(mob to which goal applies, speed)
        this.goalSelector.addGoal(3, new TemptGoal(this, 1.2, Ingredient.of(Items.IRON_SWORD), false)); //temptgoal(mob to which goal applies, speed, ingredient of item, loses interest boolean)
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 2, true));
        this.goalSelector.addGoal(1, new FloatGoal(this));

//        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
//        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Sheep.class, true));
//        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Cow.class, true));
//        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Chicken.class, true));
//        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Pig.class, true));
//
//        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Monster.class, true));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Skeleton.class, true));

        //this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Crewmate.class, true));
        super.registerGoals();
    }

}
