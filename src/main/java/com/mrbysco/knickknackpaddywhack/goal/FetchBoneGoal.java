package com.mrbysco.knickknackpaddywhack.goal;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.List;

public class FetchBoneGoal extends Goal {
	private final Wolf wolf;
	private final double speed;
	@Nullable
	private ItemEntity target;
	private int pathDelay;

	public FetchBoneGoal(Wolf wolf, double fetchSpeed) {
		this.wolf = wolf;
		this.speed = fetchSpeed;
		this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
	}

	private boolean isCarrying() {
		return this.wolf.getMainHandItem().is(Items.BONE);
	}

	@Override
	public boolean canUse() {
		LivingEntity owner = this.wolf.getOwner();
		if (owner == null || !this.wolf.isTame() || this.wolf.isInSittingPose() || this.wolf.isBaby() || this.wolf.getTarget() != null) {
			return false;
		}
		if (this.isCarrying()) {
			return true;
		}
		List<ItemEntity> bones = this.wolf.level().getEntitiesOfClass(
				ItemEntity.class,
				this.wolf.getBoundingBox().inflate(16.0, 4.0, 16.0),
				e -> e.getItem().is(Items.BONE) && e.getOwner() == owner && e.tickCount < 600
		);
		this.target = bones.isEmpty() ? null : bones.getFirst();
		return this.target != null;
	}

	@Override
	public boolean canContinueToUse() {
		return this.wolf.getOwner() != null && !this.wolf.isInSittingPose() && this.wolf.getTarget() == null
				&& (this.isCarrying() || (this.target != null && this.target.isAlive()));
	}

	@Override
	public void stop() {
		this.target = null;
		this.pathDelay = 0;
		this.wolf.getNavigation().stop();
	}

	@Override
	public void tick() {
		Entity destination = this.isCarrying() ? this.wolf.getOwner() : this.target;
		this.wolf.getLookControl().setLookAt(destination, 10.0F, this.wolf.getMaxHeadXRot());
		if (--this.pathDelay <= 0) {
			this.pathDelay = this.adjustedTickDelay(10);
			this.wolf.getNavigation().moveTo(destination, this.speed);
		}
		if (this.wolf.distanceToSqr(destination) > 4.0) {
			return;
		}

		if (this.isCarrying()) {
			this.wolf.spawnAtLocation(this.wolf.getMainHandItem());
			this.wolf.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
		} else {
			ItemStack stack = this.target.getItem();
			this.wolf.setItemSlot(EquipmentSlot.MAINHAND, stack.split(1));
			this.wolf.setDropChance(EquipmentSlot.MAINHAND, 1.0F);
			if (stack.isEmpty()) {
				this.target.discard();
			}
			this.target = null;
			this.wolf.playSound(SoundEvents.ITEM_PICKUP, 0.5F, 1.0F);
		}
	}
}
