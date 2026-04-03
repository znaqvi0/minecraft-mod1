package frostycircle.mod1.core;

import frostycircle.mod1.Mod1;
import frostycircle.mod1.common.entities.Crewmate;
import frostycircle.mod1.common.entities.ModEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities
{
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPE = DeferredRegister.create(ForgeRegistries.ENTITIES, Mod1.MOD_ID);
    public static final RegistryObject<EntityType<ModEntity>> MOD_ENTITY = ENTITY_TYPE.register("mod_entity", () -> EntityType.Builder.of(ModEntity::new, MobCategory.AMBIENT).sized(1, 1).build("mod_entity"));
    public static final RegistryObject<EntityType<Crewmate>> CREWMATE = ENTITY_TYPE.register("crewmate", () -> EntityType.Builder.of(Crewmate::new, MobCategory.AMBIENT).sized(0.75f, 0.75f).build("crewmate"));

}
