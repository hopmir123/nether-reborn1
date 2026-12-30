package hopmir.netherreborn;

import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.RevengeGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * Кристальный голем: вблизи бьёт кулаками, издалека стреляет тремя осколками.
 * Один раз при здоровье ниже половины «кристаллизуется»: залп по кругу и временная броня.
 */
public class CrystalGolemEntity extends HostileEntity {
    private int attackTicks;
    private int volleyCooldown = 60;
    private int shieldTicks;
    private boolean crystallized;

    public CrystalGolemEntity(EntityType<? extends CrystalGolemEntity> type, World world) {
        super(type, world);
        this.experiencePoints = 15;
    }

    public static DefaultAttributeContainer.Builder createGolemAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0)
                .add(EntityAttributes.GENERIC_ARMOR, 8.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.22)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 7.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.6)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 24.0);
    }

    @Override
    protected void initGoals() {
        goalSelector.add(2, new MeleeAttackGoal(this, 1.0, true));
        goalSelector.add(5, new WanderAroundFarGoal(this, 0.8));
        goalSelector.add(6, new LookAtEntityGoal(this, PlayerEntity.class, 10.0F));
        goalSelector.add(7, new LookAroundGoal(this));
        targetSelector.add(1, new RevengeGoal(this));
        targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    protected void mobTick() {
        super.mobTick();
        if (shieldTicks > 0) shieldTicks--;
        if (volleyCooldown > 0) volleyCooldown--;

        if (!crystallized && getHealth() < getMaxHealth() / 2) {
            crystallized = true;
            shieldTicks = 100;
            for (int i = 0; i < 12; i++) {
                double a = i * Math.PI / 6;
                shoot(Math.cos(a), 0.15, Math.sin(a), 0.0F);
            }
            playSound(SoundEvents.BLOCK_AMETHYST_CLUSTER_BREAK, 2.0F, 0.6F);
        }

        var target = getTarget();
        if (target != null && volleyCooldown == 0 && squaredDistanceTo(target) > 25.0 && canSee(target)) {
            double dx = target.getX() - getX();
            double dz = target.getZ() - getZ();
            double dy = target.getBodyY(0.5) - getBodyY(0.7) + Math.sqrt(dx * dx + dz * dz) * 0.08;
            for (int i = 0; i < 3; i++) shoot(dx, dy, dz, 6.0F);
            playSound(SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, 2.0F, 0.8F);
            volleyCooldown = 80;
        }
    }

    private void shoot(double dx, double dy, double dz, float spread) {
        ShardEntity shard = new ShardEntity(getWorld(), this);
        shard.setPosition(getX(), getBodyY(0.7), getZ());
        shard.setVelocity(dx, dy, dz, 1.4F, spread);
        getWorld().spawnEntity(shard);
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        return super.damage(source, shieldTicks > 0 ? amount * 0.4F : amount);
    }

    @Override
    public boolean tryAttack(Entity target) {
        attackTicks = 10;
        getWorld().sendEntityStatus(this, (byte) 4);
        boolean hit = super.tryAttack(target);
        if (hit) target.addVelocity(0.0, 0.35, 0.0);
        return hit;
    }

    @Override
    public void handleStatus(byte status) {
        if (status == 4) attackTicks = 10;
        else super.handleStatus(status);
    }

    @Override
    public void tickMovement() {
        super.tickMovement();
        if (attackTicks > 0) attackTicks--;
    }

    public int getAttackTicks() {
        return attackTicks;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.BLOCK_AMETHYST_BLOCK_HIT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.BLOCK_AMETHYST_CLUSTER_BREAK;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        playSound(SoundEvents.BLOCK_BASALT_STEP, 0.6F, 0.7F);
    }
}
