package net.mycreatures.entity;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import java.util.EnumSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.animal.armadillo.Armadillo;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/**
 * طائر السريع الملكي (SwiftBirdRoyal) — صنف فرعي يمدد net.minecraft.world.entity.animal.armadillo.Armadillo
 * مولّد آلياً لمود my_creatures (MC 1.21.1).
 */
public class C5Bird9Entity extends Armadillo {

	private static final java.util.List<net.minecraft.resources.ResourceLocation> GEN_TARGET_IDS = java.util.List.of(ResourceLocation.fromNamespaceAndPath("minecraft", "pig"), ResourceLocation.fromNamespaceAndPath("minecraft", "cow"), ResourceLocation.fromNamespaceAndPath("minecraft", "sheep"));

	public C5Bird9Entity(EntityType<? extends Armadillo> entityType, Level level) {
		super(entityType, level);
		this.moveControl = new FlyingMoveControl(this, 20, true);
		this.xpReward = 5; /* خبرة مولّدة */
	}

	public static AttributeSupplier.Builder createC5Bird9Attributes() {
		return net.minecraft.world.entity.animal.armadillo.Armadillo.createAttributes()
				.add(Attributes.MAX_HEALTH, 17D)
				.add(Attributes.MOVEMENT_SPEED, 0.45D)
				.add(Attributes.ATTACK_DAMAGE, 4D)
				.add(Attributes.SCALE, 1D);
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();
this.goalSelector.addGoal(0, new FloatGoal(this));
this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.36D));
this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0F));
this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.20D, true));
this.goalSelector.addGoal(11, new WaterAvoidingRandomFlyingGoal(this, 0.27D));
this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
this.targetSelector.addGoal(1, new GenTargetByIdGoal(8.0D));
	}


	@Override
	public net.minecraft.world.entity.ai.navigation.PathNavigation createNavigation(Level level) {
		return new FlyingPathNavigation(this, level);
	}

	@Override
	public boolean hurt(net.minecraft.world.damagesource.DamageSource source, float amount) {
		/* F506: حصانات الضرر */
		if (source.is(net.minecraft.world.damagesource.DamageTypes.IN_FIRE)) return false;
		if (source.is(net.minecraft.world.damagesource.DamageTypes.ON_FIRE)) return false;
		if (source.is(net.minecraft.world.damagesource.DamageTypes.LAVA)) return false;
		if (source.is(net.minecraft.world.damagesource.DamageTypes.MOB_ATTACK)) return false;
		if (source.is(net.minecraft.world.damagesource.DamageTypes.MOB_PROJECTILE)) return false;
		boolean ok = super.hurt(source, amount);
		return ok;
	}
	/** استهداف كائنات بمعرّف محدد — مولّد آلياً */
	class GenTargetByIdGoal extends TargetGoal {
		private LivingEntity chosen;
		private final double range;
		GenTargetByIdGoal(double range) {
			super(C5Bird9Entity.this, false);
			this.range = range;
			this.setFlags(EnumSet.of(Goal.Flag.TARGET));
		}
		private boolean matches(net.minecraft.world.entity.Entity e) {
			return GEN_TARGET_IDS.stream().anyMatch(id ->
				BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()).equals(id));
		}
		@Override
		public boolean canUse() {
			if (C5Bird9Entity.this.getTarget() != null) return false;
			java.util.List<LivingEntity> near = C5Bird9Entity.this.level().getEntitiesOfClass(LivingEntity.class,
				C5Bird9Entity.this.getBoundingBox().inflate(this.range),
				e -> e != C5Bird9Entity.this && e.isAlive() && this.matches(e));
			if (near.isEmpty()) return false;
			near.sort(java.util.Comparator.comparingDouble(C5Bird9Entity.this::distanceToSqr));
			this.chosen = near.get(0);
			C5Bird9Entity.this.setTarget(this.chosen);
			return true;
		}
		@Override
		public boolean canContinueToUse() {
			return this.chosen != null && this.chosen.isAlive()
				&& C5Bird9Entity.this.distanceToSqr(this.chosen) < this.range * this.range * 4.0D;
		}
		@Override
		public void stop() {
			this.chosen = null;
			C5Bird9Entity.this.setTarget(null);
		}
	}

}
