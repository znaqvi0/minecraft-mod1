package frostycircle.mod1.common.items;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleGroup;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.TntBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import org.lwjgl.system.CallbackI;

import java.util.ArrayList;
import java.util.List;

public class CustomItem extends Item
{

    public CustomItem(Properties properties)
    {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand)
    {
        double teleportDistance = 10;
        float damage = 10;
        /*
        player.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0)); //effect, duration, power
        if(world.isClientSide)
        {
            world.addParticle(ParticleTypes.ANGRY_VILLAGER, player.getX(), player.getY(), player.getZ(), 0, 0, 1); //last 3 are color
        }

        world.addFreshEntity(new PrimedTnt(world, player.getX(), player.getY(), player.getZ(), player));
        world.addFreshEntity(new Explosion(world, player, DamageSource.GENERIC, 6, player.getX(), player.getY(), player.getZ(), false, Explosion.BlockInteraction.NONE));
        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1/20, 50));

        Explosion explosion = new Explosion(world, null, DamageSource.GENERIC, null, player.getX(), player.getY(), player.getZ(), 6f, false, Explosion.BlockInteraction.NONE);
        explosion.explode();
         */
        //List<Entity> entities = world.getEntities(null, new AABB(player.getX(),0, player.getZ(),player.getX()+1,257,player.getZ()+1).inflate(8));
        List<Entity> entities = world.getEntities(null, new AABB(player.getX(),player.getY() - 2, player.getZ(),player.getX()+1,player.getY() + 2,player.getZ()+1).inflate(8));
        List<Mob> mobs = new ArrayList<>();
        for(Entity entity : entities)
        {
            if(entity instanceof Mob)
            {
                mobs.add((Mob) entity);
            }
        }
        for(Mob mob : mobs)
        {
            mob.animateHurt();
            mob.setHealth(mob.getHealth() - damage);
            if(mob instanceof Monster)
            {
                mob.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(mob, Player.class, true));
            }
        }

        for(Entity entity : entities)
        {
            if(!(entity instanceof Player))
            {
                entity.hurt(DamageSource.GENERIC, 5);
            }
        }

        HitResult block = player.pick(teleportDistance, 0.0F, false);

        if(block.getType() == HitResult.Type.BLOCK)
        {
            BlockPos blockPos = ((BlockHitResult)block).getBlockPos();

            BlockPos blockAbovePos = new BlockPos(new Vec3(blockPos.getX(), blockPos.getY() + 1, blockPos.getZ()));
            Block blockAbove = world.getBlockState(blockAbovePos).getBlock();
            if(blockAbove instanceof AirBlock)
            {
                player.teleportTo(blockPos.getX() + 0.5, blockPos.getY() + 1, blockPos.getZ() + 0.5);
            }
            else
            {
                Vec3 posBlock = new Vec3(blockPos.getX(), blockPos.getY(), blockPos.getZ());
                Vec3 offset = new Vec3(0, 1.5, 0);

                posBlock = posBlock.add(0.5, 0, 0.5);

                Vec3 playerToBlock = player.getEyePosition().subtract(offset).vectorTo(posBlock);
                Vec3 playerToBlockXY = playerToBlock.subtract(0, playerToBlock.y, 0);
                Vec3 newPos = player.getEyePosition().subtract(offset).add(player.getLookAngle().scale(playerToBlockXY.length() - 1));

                System.out.println(newPos);

                Vec3 playerToBlockHeight = new Vec3(0, playerToBlock.y, 0);
                newPos = newPos.subtract(0, newPos.y, 0).add(playerToBlockHeight).add(0, player.getEyePosition().y, 0);
                //Vec3 newPos = player.getEyePosition().subtract(0, 1.5, 0).add(player.getLookAngle().scale(Math.sqrt(player.distanceToSqr(posBlock)) - 1.5));
                player.teleportTo(newPos.x, newPos.y, newPos.z);
            }
        }
        else
        {
            player.teleportTo(player.getX() + player.getLookAngle().x * teleportDistance, player.getY() + player.getLookAngle().y * teleportDistance, player.getZ() + player.getLookAngle().z * teleportDistance);
        }
        player.resetFallDistance();
        if(!player.hasEffect(MobEffects.ABSORPTION))
        {
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 100, 2));
            player.addEffect(new MobEffectInstance(MobEffects.SATURATION, 100, 5));
        }
        return super.use(world, player, hand);
    }

}
