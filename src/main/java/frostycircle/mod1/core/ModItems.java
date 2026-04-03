package frostycircle.mod1.core;

import frostycircle.mod1.Mod1;
import frostycircle.mod1.common.items.CustomItem;
import frostycircle.mod1.common.items.Gun;
import frostycircle.mod1.common.items.Lightning;
import net.minecraft.world.item.*;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.awt.*;

public class ModItems
{
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Mod1.MOD_ID);
    public static final CreativeModeTab TAB = new CreativeModeTab(Mod1.MOD_ID)
    {
        @Override
        public ItemStack makeIcon()
        {
            return MOD_BLOCK.get().getDefaultInstance();
        }
    };

    public static final RegistryObject<Item> MOD_BLOCK = ITEMS.register("mod_block", () -> new BlockItem(ModBlocks.MOD_BLOCK.get(), new Item.Properties().tab(TAB)));
    public static final RegistryObject<Item> CUSTOM_BLOCK = ITEMS.register("custom_block", () -> new BlockItem(ModBlocks.CUSTOM_BLOCK.get(), new Item.Properties().tab(TAB)));

    public static final RegistryObject<Item> MOD_ITEM = ITEMS.register("mod_item", () -> new Item(new Item.Properties().fireResistant().tab(TAB)));
    //add texture to custom_item
    public static final RegistryObject<Item> CUSTOM_ITEM = ITEMS.register("custom_item", () -> new CustomItem(new Item.Properties().tab(TAB)));
    public static final RegistryObject<Item> GUN = ITEMS.register("gun", () -> new Gun(new Item.Properties().tab(TAB)));
    public static final RegistryObject<Item> LIGHTNING = ITEMS.register("lightning", () -> new Lightning(new Item.Properties().tab(TAB)));
    //public static final RegistryObject<Item> MOD_SPAWN_EGG = ITEMS.register("mod_spawn_egg", () -> new SpawnEggItem(ModEntities.MOD_ENTITY.get(), new Color(50, 141, 40).getRGB(), new Color(30, 84, 234).getRGB(), new Item.Properties().tab(TAB)));
}
