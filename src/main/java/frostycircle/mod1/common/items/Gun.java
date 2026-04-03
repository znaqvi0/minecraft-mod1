package frostycircle.mod1.common.items;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class Gun extends Item
{

    public Gun(Properties properties)
    {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand)
    {
        int damage = 100;
        /*
        System.out.println(result.getType());
        if(result.getType() == HitResult.Type.ENTITY)
        {
            EntityHitResult entityResult = (EntityHitResult) result;
            if(entityResult.getEntity() instanceof Mob mob)
            {
                mob.hurt(DamageSource.GENERIC, 100);
                mob.remove(Entity.RemovalReason.KILLED);
            }
        }

         */

        Vec3 eyePos = player.getEyePosition();
        Vec3 look = player.getLookAngle();

        double x = eyePos.x;
        double y = eyePos.y;
        double z = eyePos.z;
        for(int i = 0; i < 50; i++)
        {
            List<Entity> entities = world.getEntities(null, new AABB(x - 0.5, y - 0.5, z - 0.5, x + 0.5, y + 0.5, z + 0.5).inflate(1));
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
                mob.hurt(DamageSource.GENERIC, damage);
                if(mob instanceof EnderDragon)
                {
                    mob.animateHurt();
                    mob.setHealth(mob.getHealth() - damage);
                }
            }
            x += look.x;
            y += look.y;
            z += look.z;
            world.addParticle(ParticleTypes.FLAME, x, y, z, 0, 0, 0);
        }
        return super.use(world, player, hand);
    }
}
