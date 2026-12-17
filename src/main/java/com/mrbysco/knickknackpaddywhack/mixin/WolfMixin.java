package com.mrbysco.knickknackpaddywhack.mixin;

import com.mrbysco.knickknackpaddywhack.goal.FetchBoneGoal;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Wolf.class)
public abstract class WolfMixin extends TamableAnimal {


	protected WolfMixin(EntityType<? extends TamableAnimal> entityType, Level level) {
		super(entityType, level);
	}

	@Inject(method = "registerGoals", at = @At("HEAD"))
	private void registerGoals(CallbackInfo callbackInfo) {
		Wolf wolf = (Wolf) (Object) this;
		this.goalSelector.addGoal(5, new FetchBoneGoal(wolf, 1.2));
	}
}
