package com.foxwoolkins.followeraddon.entity.ai;

import com.foxwoolkins.followeraddon.entity.FollowerEntity;
import com.mrcrayfish.guns.item.GunItem;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import java.util.EnumSet;

public class GunAttackGoal extends Goal {
    private final FollowerEntity follower;
    private int cooldown = 0;

    public GunAttackGoal(FollowerEntity follower) {
        this.follower = follower;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = this.follower.getTarget();
        return this.follower.isHired() && target != null && target.isAlive() && (this.follower.getMainHandItem().getItem() instanceof GunItem);
    }

    @Override
    public void tick() {
        LivingEntity target = this.follower.getTarget();
        if (target == null) return;
        this.follower.getLookControl().setLookAt(target, 30.0F, 30.0F);
        double distSq = this.follower.distanceToSqr(target);
        if (distSq > 225.0D) {
            this.follower.getNavigation().moveTo(target, 1.1D);
        } else {
            this.follower.getNavigation().stop();
        }
        if (--this.cooldown <= 0) {
            this.follower.shootGunAt(target);
            this.cooldown = 15;
        }
    }
}
