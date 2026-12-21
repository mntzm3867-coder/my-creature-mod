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
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.LargeFireball;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.entity.animal.armadillo.Armadillo;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/**
 * كائني الجديد (My Creature) — صنف فرعي يمدد net.minecraft.world.entity.animal.armadillo.Armadillo
 * مولّد آلياً لمود my_creatures (MC 1.21.1).
 */
public class MyCreatureEntity extends Armadillo implements RangedAttackMob {

	private boolean tamedGen = false;
	private boolean summonedHalfGen = false;
	private int currentPhaseGen = 0;

	public MyCreatureEntity(EntityType<? extends Armadillo> entityType, Level level) {
		super(entityType, level);
		this.setPersistenceRequired();
		this.xpReward = 5; /* خبرة مولّدة */
	}

	public static AttributeSupplier.Builder createMyCreatureAttributes() {
		return net.minecraft.world.entity.animal.armadillo.Armadillo.createAttributes()
				.add(Attributes.MAX_HEALTH, 285D)
				.add(Attributes.MOVEMENT_SPEED, 0.16D)
				.add(Attributes.ATTACK_DAMAGE, 12.5D)
				.add(Attributes.SCALE, 2D);
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();
this.goalSelector.addGoal(0, new FloatGoal(this));
this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.13D));
this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0F));
this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.20D, true));
this.goalSelector.addGoal(2, new RangedAttackGoal(this, 1.00D, 40, 10.0F));
this.goalSelector.addGoal(2, new GenAmbushGoal(8.0F, 40, 2.80D));
this.goalSelector.addGoal(1, new FollowPlayerGoal(this, 0.36D));
this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
this.targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
	}

	@Override
	public void tick() {
		super.tick();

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
			slevel.sendParticles(net.minecraft.core.particles.ParticleTypes.EFFECT, this.getX(), this.getY() + 1.0D, this.getZ(), 8, r / 2, 0.5D, r / 2, 0.1D);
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
	if (!this.level().isClientSide && this.tickCount % 20 == 0) {
		if (this.random.nextInt(100) == 0 && this.level() instanceof net.minecraft.server.level.ServerLevel slevel) {
			net.minecraft.world.entity.LightningBolt bolt = new net.minecraft.world.entity.LightningBolt(
				net.minecraft.world.entity.EntityType.LIGHTNING_BOLT, this.level());
			bolt.setPos(this.getX(), this.getY(), this.getZ());
			slevel.addFreshEntity(bolt);
		}
		if (this.random.nextInt(10) == 0) {
			for (net.minecraft.world.entity.LivingEntity t : this.level().getEntitiesOfClass(
					net.minecraft.world.entity.LivingEntity.class, this.getBoundingBox().inflate(4.0D),
					e -> e != this && e.isAlive())) {
				t.knockback(1.00,
					this.getX() - t.getX(), this.getZ() - t.getZ());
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
				this.getAttribute(Attributes.SCALE).setBaseValue(4.00D);
				this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.2600D);
				this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(14.50D);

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
	public void performRangedAttack(LivingEntity target, float distanceFactor) {
		double dx = target.getX() - this.getX();
		double dy = target.getEyeY() - 1.1D - this.getEyeY();
		double dz = target.getZ() - this.getZ();
		LargeFireball fb = new LargeFireball(this.level(), this, dx, dy, dz, 8);
		fb.setPos(this.getX(), this.getEyeY() - 0.1D, this.getZ());
		this.level().addFreshEntity(fb);
	}

	@Override
	public net.minecraft.world.entity.SpawnGroupData finalizeSpawn(net.minecraft.server.level.ServerLevelAccessor level,
			net.minecraft.world.DifficultyInstance difficulty, net.minecraft.world.entity.MobSpawnType spawnReason,
			net.minecraft.world.entity.SpawnGroupData groupData) {
		net.minecraft.world.entity.SpawnGroupData data = super.finalizeSpawn(level, difficulty, spawnReason, groupData);
		if (level instanceof net.minecraft.server.level.ServerLevel slevel) {
			slevel.sendParticles(ParticleTypes.CLOUD,
				this.getX(), this.getY() + 1.0D, this.getZ(), 12, 0.4D, 0.5D, 0.4D, 0.02D);
		}
		return data;
	}

	@Override
	public void die(net.minecraft.world.damagesource.DamageSource source) {
		if (!this.level().isClientSide) {
			this.level().explode(this, this.getX(), this.getY(), this.getZ(), 2.0F,
				net.minecraft.world.level.Level.ExplosionInteraction.MOB);
		}
		super.die(source);
	}

	@Override
	public net.minecraft.world.InteractionResult mobInteract(net.minecraft.world.entity.player.Player player, net.minecraft.world.InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		if (!this.tamedGen && stack.is(Items.DIAMOND)) {
			if (!player.getAbilities().instabuild) {
				stack.shrink(1);
			}
			if (this.random.nextInt(100) < 33) {
				this.tamedGen = true;
				this.setPersistenceRequired();
				this.level().broadcastEntityEvent(this, (byte) 7);
			} else {
				this.level().broadcastEntityEvent(this, (byte) 6);
			}
			return net.minecraft.world.InteractionResult.sidedSuccess(this.level().isClientSide);
		}
		return super.mobInteract(player, hand);
	}

	@Override
	public void addAdditionalSaveData(net.minecraft.nbt.CompoundTag tag) {
		super.addAdditionalSaveData(tag);
		tag.putBoolean("GenTamed", this.tamedGen);
	}

	@Override
	public void readAdditionalSaveData(net.minecraft.nbt.CompoundTag tag) {
		super.readAdditionalSaveData(tag);
		this.tamedGen = tag.getBoolean("GenTamed");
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
			net.minecraft.world.entity.LivingEntity t = MyCreatureEntity.this.getTarget();
			if (t == null || !t.isAlive()) return false;
			return MyCreatureEntity.this.distanceToSqr(t) < this.range * this.range
				&& MyCreatureEntity.this.getSensing().hasLineOfSight(t);
		}
		@Override
		public void start() {
			this.waited = this.waitTicks;
			MyCreatureEntity.this.getNavigation().stop();
		}
		@Override
		public boolean requiresUpdateEveryTick() {
			return true;
		}
		@Override
		public void tick() {
			net.minecraft.world.entity.LivingEntity t = MyCreatureEntity.this.getTarget();
			if (t == null) return;
			MyCreatureEntity.this.getLookControl().setLookAt(t, 30.0F, 30.0F);
			if (this.waited > 0) {
				this.waited--;
				if (this.waited == 0) {
					MyCreatureEntity.this.getNavigation().moveTo(t, this.dashSpeed);
				}
			}
		}
		@Override
		public boolean canContinueToUse() {
			net.minecraft.world.entity.LivingEntity t = MyCreatureEntity.this.getTarget();
			return t != null && t.isAlive() && !MyCreatureEntity.this.getNavigation().isDone();
		}
		@Override
		public void stop() {
			this.waited = -1;
		}
	}

}
