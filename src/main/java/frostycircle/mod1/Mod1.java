package frostycircle.mod1;

//import java.util.logging.LogManager;
import frostycircle.mod1.client.models.CrewmateModel;
import frostycircle.mod1.client.models.ModEntityModel;
import frostycircle.mod1.client.renderers.CrewmateRenderer;
import frostycircle.mod1.client.renderers.ModEntityRenderer;
import frostycircle.mod1.common.entities.Crewmate;
import frostycircle.mod1.common.entities.ModEntity;
import frostycircle.mod1.core.ModBlocks;
import frostycircle.mod1.core.ModEntities;
import frostycircle.mod1.core.ModItems;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.InterModComms;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.InterModEnqueueEvent;
import net.minecraftforge.fml.event.lifecycle.InterModProcessEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
//import org.slf4j.Logger;

import java.util.stream.Collectors;

import static frostycircle.mod1.Mod1.MOD_ID;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(MOD_ID)
public class Mod1
{
    public static final String MOD_ID = "mod1";
    // Directly reference a log4j logger
    private static final Logger LOGGER = LogManager.getLogger();


    public Mod1()
    {
        // Register the setup method for modloading
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        bus.addListener(this::setup);
        // Register the enqueueIMC method for modloading
        bus.addListener(this::enqueueIMC);
        // Register the processIMC method for modloading
        bus.addListener(this::processIMC);
        ModBlocks.BLOCKS.register(bus);
        ModItems.ITEMS.register(bus);
        ModEntities.ENTITY_TYPE.register(bus);

        bus.addListener(this::registerAttributes);
        bus.addListener(this::bakeLayers);
        bus.addListener(this::registerRenderers);
        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);
    }

    //edit this for every new entity
    private void registerAttributes(EntityAttributeCreationEvent event)
    {
        event.put(ModEntities.MOD_ENTITY.get(), ModEntity.createAttributes().build());
        event.put(ModEntities.CREWMATE.get(), Crewmate.createAttributes().build());
    }

    //edit this for every new entity
    private void bakeLayers(EntityRenderersEvent.RegisterLayerDefinitions event)
    {
        event.registerLayerDefinition(ModEntityModel.LAYER_LOCATION, ModEntityModel::createBodyLayer);
        event.registerLayerDefinition(CrewmateModel.LAYER_LOCATION, CrewmateModel::createBodyLayer);
    }

    //edit this for every new entity
    private void registerRenderers(EntityRenderersEvent.RegisterRenderers event)
    {
        event.registerEntityRenderer(ModEntities.MOD_ENTITY.get(), ModEntityRenderer::new);
        event.registerEntityRenderer(ModEntities.CREWMATE.get(), CrewmateRenderer::new);
    }

    private void setup(final FMLCommonSetupEvent event)
    {
        // Some preinit code
        LOGGER.info("HELLO FROM PREINIT");
        LOGGER.info("DIRT BLOCK >> {}", Blocks.DIRT.getRegistryName());
    }

    private void enqueueIMC(final InterModEnqueueEvent event)
    {
        // Some example code to dispatch IMC to another mod
        InterModComms.sendTo("mod1", "helloworld", () ->
        {
            LOGGER.info("Hello world from the MDK");
            return "Hello world";
        });
    }

    private void processIMC(final InterModProcessEvent event)
    {
        // Some example code to receive and process InterModComms from other mods
        LOGGER.info("Got IMC {}", event.getIMCStream().
                map(m -> m.messageSupplier().get()).
                collect(Collectors.toList()));
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }

    // You can use EventBusSubscriber to automatically subscribe events on the contained class (this is subscribing to the MOD
    // Event bus for receiving Registry Events)
//    @Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
//    public static class RegistryEvents
//    {
//        @SubscribeEvent
//        public static void onBlocksRegistry(final RegistryEvent.Register<Block> blockRegistryEvent)
//        {
//            // Register a new block here
//            LOGGER.info("HELLO from Register Block");
//        }
//    }
}
