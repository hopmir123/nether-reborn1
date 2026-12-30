package hopmir.netherreborn;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class ShardEntity extends ThrownItemEntity {
    public ShardEntity(EntityType<? extends ShardEntity> type, World world) {
        super(type, world);
    }

    public ShardEntity(World world, LivingEntity owner) {
        super(NetherRebornMobs.SHARD, owner, world);
    }

    @Override
    protected Item getDefaultItem() {
        return Items.AMETHYST_SHARD;
    }

    @Override
    protected void onEntityHit(EntityHitResult hit) {
        super.onEntityHit(hit);
        if (!(hit.getEntity() instanceof CrystalGolemEntity)) {
            hit.getEntity().damage(getDamageSources().thrown(this, getOwner()), 4.0F);
        }
    }

    @Override
    protected void onCollision(HitResult hit) {
        super.onCollision(hit);
        if (!getWorld().isClient) {
            playSound(SoundEvents.BLOCK_AMETHYST_BLOCK_BREAK, 0.8F, 1.4F);
            discard();
        }
    }
}
