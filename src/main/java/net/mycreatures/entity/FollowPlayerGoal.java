package net.mycreatures.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;

import java.util.EnumSet;

/**
 * هدف يتبع أقرب لاعب — مولّد آلياً.
 */
public class FollowPlayerGoal extends Goal {
	private final PathfinderMob mob;
	private final double speed;
	private Player target;

	public FollowPlayerGoal(PathfinderMob mob, double speed) {
		this.mob = mob;
		this.speed = speed;
		this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
	}

	@Override
	public boolean canUse() {
		this.target = this.mob.level().getNearestPlayer(this.mob, 24.0D);
		return this.target != null && this.mob.distanceToSqr(this.target) > 16.0D;
	}

	@Override
	public boolean canContinueToUse() {
		return this.target != null && this.target.isAlive() && this.mob.distanceToSqr(this.target) > 9.0D;
	}

	@Override
	public void start() {
		this.mob.getNavigation().moveTo(this.target, this.speed);
	}

	@Override
	public void stop() {
		this.target = null;
		this.mob.getNavigation().stop();
	}

	@Override
	public void tick() {
		if (this.target == null || !this.target.isAlive()) {
			return;
		}
		this.mob.getLookControl().setLookAt(this.target, 30.0F, 30.0F);
		if (this.mob.distanceToSqr(this.target) > 9.0D) {
			this.mob.getNavigation().moveTo(this.target, this.speed);
		}
	}
}
