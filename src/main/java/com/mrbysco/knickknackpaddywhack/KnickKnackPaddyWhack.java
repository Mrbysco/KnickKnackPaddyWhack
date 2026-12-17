package com.mrbysco.knickknackpaddywhack;

import com.mojang.logging.LogUtils;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(KnickKnackPaddyWhack.MOD_ID)
public class KnickKnackPaddyWhack {
	public static final String MOD_ID = "knick_knack_paddy_whack";
	public static final Logger LOGGER = LogUtils.getLogger();

	public KnickKnackPaddyWhack(IEventBus eventBus, Dist dist, ModContainer container) {

	}
}
