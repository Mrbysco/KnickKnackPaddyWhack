package com.mrbysco.knickknackpaddywhack.client;

import com.mrbysco.knickknackpaddywhack.client.layer.WolfHeldItemLayer;
import net.minecraft.client.renderer.entity.WolfRenderer;
import net.minecraft.world.entity.EntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(Dist.CLIENT)
public class ClientHandler {
	@SubscribeEvent
	public static void onlayer(EntityRenderersEvent.AddLayers event) {
		var renderer = event.getRenderer(EntityType.WOLF);
		if (renderer instanceof WolfRenderer wolfRenderer) {
			wolfRenderer.addLayer(new WolfHeldItemLayer(wolfRenderer, event.getContext().getItemInHandRenderer()));
		}
	}
}
