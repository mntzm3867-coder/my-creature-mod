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
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.LargeFireball;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.entity.animal.armadillo.Armadillo;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.server.level.ServerBossEvent;
/**
 * كلب الحمم (Magma Hound) — صنف فرعي يمدد net.minecraft.world.entity.animal.armadillo.Armadillo
 * مولّد آلياً لمود my_creatures (MC 1.21.1).
 */
public class MagmaHoundEntity extends Armadillo implements RangedAttackMob {
	private final ServerBossEvent bossBar = new ServerBossEvent(
			Component.translatable("entity.my_creatures.magma_hound"),
			BossEvent.BossBarColor.PURPLE,
			BossEvent.BossBarOverlay.PROGRESS);
	private boolean summonedHalfGen = false;
	private int currentPhaseGen = 0;

	public MagmaHoundEntity(EntityType<? extends Armadillo> entityType, Level level) {
		super(entityType, level);
		this.setPersistenceRequired();		this.setPathfindingMalus(BlockPathTypes.DANGER_FIRE, -1.0F);
		this.setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, -1.0F);
		this.xpReward = 5; /* خبرة مولّدة */
	}

	public static AttributeSupplier.Builder createMagmaHoundAttributes() {
		return net.minecraft.world.entity.animal.armadillo.Armadillo.createAttributes()
				.add(Attributes.MAX_HEALTH, 300D)
				.add(Attributes.MOVEMENT_SPEED, 0.3D)
				.add(Attributes.ATTACK_DAMAGE, 8D)
				.add(Attributes.SCALE, 1.4D);
	}

	@Override
	protected void registerGoals() {

this.goalSelector.addGoal(0, new FloatGoal(this));
this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.24D));
this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0F));
this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.20D, true));
this.goalSelector.addGoal(2, new RangedAttackGoal(this, 1.00D, 40, 10.0F));
this.goalSelector.addGoal(3, new LeapAtTargetGoal(this, 0.40F));
this.goalSelector.addGoal(2, new GenAmbushGoal(8.0F, 40, 2.80D));
this.goalSelector.addGoal(2, new GenLowHealthPanicGoal(this, 1.50D, 0.3D));
this.goalSelector.addGoal(2, new PanicGoal(this, 0.90D));
this.goalSelector.addGoal(1, new FollowPlayerGoal(this, 0.50D));

	}

	@Override
	public void tick() {
		super.tick();
		this.bossBar.setProgress(this.getHealth() / this.getMaxHealth());
	if (!this.level().isClientSide && this.tickCount % 40 == 0) {
		double r = 6.0;
		java.util.List<net.minecraft.world.entity.LivingEntity> nearby = this.level().getEntitiesOfClass(
			net.minecraft.world.entity.LivingEntity.class,
			new net.minecraft.world.phys.AABB(this.getX() - r, this.getY() - r, this.getZ() - r, this.getX() + r, this.getY() + r, this.getZ() + r),
			e -> e != this && e.isAlive() && e.getType() != this.getType());
		for (net.minecraft.world.entity.LivingEntity t : nearby) {
			t.addEffect(new MobEffectInstance(net.minecraft.world.effect.MobEffects.POISON, 100, 0), this);
		}
		if (this.level() instanceof net.minecraft.server.level.ServerLevel slevel && !nearby.isEmpty()) {
			slevel.sendParticles(net.minecraft.core.particles.ParticleTypes.POOF, this.getX(), this.getY() + 1.0D, this.getZ(), 8, r / 2, 0.5D, r / 2, 0.1D);
		}
	}
	if (!this.level().isClientSide && this.tickCount > 20) {
		boolean fire = false;
		if (!this.summonedHalfGen && this.getHealth() <= this.getMaxHealth() / 2.0D) {
			this.summonedHalfGen = true;
			fire = true;
		}
		if (fire && this.level() instanceof net.minecraft.server.level.ServerLevel slevel) {
			String minionId = "minecraft:zombie";
			long alive = slevel.getEntitiesOfClass(net.minecraft.world.entity.Mob.class,
				this.getBoundingBox().inflate(48.0D),
				e -> net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()).toString().equals(minionId)).size();
			if (alive < 6) {
				for (int i = 0; i < 2 && alive + i < 6; i++) {
					double sx = this.getX() + (this.random.nextDouble() - 0.5D) * 4.0D;
					double sz = this.getZ() + (this.random.nextDouble() - 0.5D) * 4.0D;
					slevel.getServer().getCommands().performPrefixedCommand(
						slevel.getServer().createCommandSourceStack(),
						"summon " + minionId + " " + String.format(java.util.Locale.ROOT, "%.2f %.2f %.2f", sx, this.getY(), sz));
				}
				slevel.sendParticles(net.minecraft.core.particles.ParticleTypes.POOF, this.getX(), this.getY() + 1.0D, this.getZ(), 10, 0.5D, 0.5D, 0.5D, 0.02D);
			}
		}
	}
	if (!this.level().isClientSide) {
		double frac = this.getHealth() / this.getMaxHealth();
		int newPhase = 0;
		if (frac <= 0.5D) newPhase = 1;
		if (newPhase != this.currentPhaseGen) {
			this.currentPhaseGen = newPhase;
			if (newPhase == 1) {
				this.getAttribute(Attributes.SCALE).setBaseValue(2.80D);
				this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.4000D);
				this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(10.00D);
				this.bossBar.setColor(BossEvent.BossBarColor.RED);
				if (this.level() instanceof net.minecraft.server.level.ServerLevel slevel0) {
					slevel0.getServer().getCommands().performPrefixedCommand(
						slevel0.getServer().createCommandSourceStack(),
						"say المخلوق يغضب!");
				}
			}
			if (this.level() instanceof net.minecraft.server.level.ServerLevel slevel) {
				slevel.sendParticles(net.minecraft.core.particles.ParticleTypes.EXPLOSION,
					this.getX(), this.getY() + 1.0D, this.getZ(), 4, 0.5D, 0.5D, 0.5D, 0.0D);
			}
		}
	}
	}

	@Override
	public void startSeenByPlayer(ServerPlayer player) {
		super.startSeenByPlayer(player);
		this.bossBar.addPlayer(player);
	}

	@Override
	public void stopSeenByPlayer(ServerPlayer player) {
		super.stopSeenByPlayer(player);
		this.bossBar.removePlayer(player);
	}
	@Override
	public void performRangedAttack(LivingEntity target, float distanceFactor) {
		double dx = target.getX() - this.getX();
		double dy = target.getEyeY() - 1.1D - this.getEyeY();
		double dz = target.getZ() - this.getZ();
		LargeFireball fb = new LargeFireball(this.level(), this, dx, dy, dz, 1);
		fb.setPos(this.getX(), this.getEyeY() - 0.1D, this.getZ());
		this.level().addFreshEntity(fb);
	}

	@Override
	public void die(net.minecraft.world.damagesource.DamageSource source) {
		if (!this.level().isClientSide) {
			this.level().explode(this, this.getX(), this.getY(), this.getZ(), 2.0F,
				net.minecraft.world.level.Level.ExplosionInteraction.MOB);
		}
		super.die(source);
	}

	/** تشغيل صوت أصلي بمعرّفه — مولّد آلياً */
	private void playGenSound(String id) {
		var se = BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.withDefaultNamespace(id));
		if (se != null) { this.playSound(se, 1.0F, 1.0F); }
	}
	/** كمين: تجمّد ثم انقضاض على الهدف — مولّد آلياً */
	class GenAmbushGoal extends Goal {
		private final float range;
		private final int waitTicks;
		private final double dashSpeed;
		private int waited = -1;
		GenAmbushGoal(float range, int waitTicks, double dashSpeed) {
			this.range = range;
			this.waitTicks = waitTicks;
			this.dashSpeed = dashSpeed;
			this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
		}
		@Override
		public boolean canUse() {
			net.minecraft.world.entity.LivingEntity t = MagmaHoundEntity.this.getTarget();
			if (t == null || !t.isAlive()) return false;
			return MagmaHoundEntity.this.distanceToSqr(t) < this.range * this.range
				&& MagmaHoundEntity.this.getSensing().hasLineOfSight(t);
		}
		@Override
		public void start() {
			this.waited = this.waitTicks;
			MagmaHoundEntity.this.getNavigation().stop();
		}
		@Override
		public boolean requiresUpdateEveryTick() {
			return true;
		}
		@Override
		public void tick() {
			net.minecraft.world.entity.LivingEntity t = MagmaHoundEntity.this.getTarget();
			if (t == null) return;
			MagmaHoundEntity.this.getLookControl().setLookAt(t, 30.0F, 30.0F);
			if (this.waited > 0) {
				this.waited--;
				if (this.waited == 0) {
					MagmaHoundEntity.this.getNavigation().moveTo(t, this.dashSpeed);
				}
			}
		}
		@Override
		public boolean canContinueToUse() {
			net.minecraft.world.entity.LivingEntity t = MagmaHoundEntity.this.getTarget();
			return t != null && t.isAlive() && !MagmaHoundEntity.this.getNavigation().isDone();
		}
		@Override
		public void stop() {
			this.waited = -1;
		}
	}

	/** هروب فقط تحت نسبة صحة محددة — مولّد آلياً */
	public static class GenLowHealthPanicGoal extends PanicGoal {
		private final double threshold;
		public GenLowHealthPanicGoal(PathfinderMob mob, double speed, double threshold) {
			super(mob, speed);
			this.threshold = threshold;
		}
		@Override
		public boolean shouldPanic() {
			return this.mob.getHealth() / this.mob.getMaxHealth() < this.threshold;
		}
	}

}
