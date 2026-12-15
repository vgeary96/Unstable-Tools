package tfar.unstabletools;

import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import tfar.unstabletools.init.ModBlocks;
import tfar.unstabletools.init.ModItems;

public class ModClientNeoForge {

  public static void init(IEventBus bus) {
    bus.addListener(ModClientNeoForge::setup);
    bus.addListener(ModClientNeoForge::colors);
    bus.addListener(ModClientNeoForge::registerElytraLayer);
  }

  static void colors(RegisterColorHandlersEvent.Item e) {
   ModItems.getItems().stream().filter(IItemColored.class::isInstance).forEach(item -> e.register(((IItemColored) item)::getColor, item));
  }

  static void setup(FMLClientSetupEvent event) {
    ItemBlockRenderTypes.setRenderLayer(ModBlocks.unstable_block, RenderType.cutout());
    ItemBlockRenderTypes.setRenderLayer(ModBlocks.ethereal_glass, RenderType.cutout());
    ModClient.setup();
  }

  static void registerElytraLayer(EntityRenderersEvent.AddLayers event) {
    EntityModelSet entityModels = event.getEntityModels();
    event.getSkins().forEach(skin -> {
      EntityRenderer<? extends Player> renderer = event.getSkin(skin);
      if (renderer instanceof PlayerRenderer playerRenderer) {
        playerRenderer.addLayer(new UnstableElytraLayer(playerRenderer, entityModels));
      }
    });
  }

}
