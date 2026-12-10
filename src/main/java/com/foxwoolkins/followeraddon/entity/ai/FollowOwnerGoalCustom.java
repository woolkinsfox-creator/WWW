package com.foxwoolkins.followeraddon.entity.ai;

import com.foxwoolkins.followeraddon.entity.FollowerEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.player.PlayerEntity;
import java.util.EnumSet;

public class FollowOwnerGoalCustom extends Goal {
    private final FollowerEntity follower;
    private final double speed;
    private final float maxDist;
    private final float minDist;
    private PlayerEntity owner;

    public FollowOwnerGoalCustom(FollowerEntity follower, double speed, float maxDist, float minDist) {
        this.follower = follower;
        this.speed = speed;
        this.maxDist = maxDist;
        this.minDist = minDist;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        if (!this.follower.isHired()) return false;
        PlayerEntity player = this.follower.getOwnerPlayer();
        if (player == null || player.isSpectator()) return false;
        if (this.follower.distanceToSqr(player) < (double) (this.minDist * this.minDist)) return false;
        this.owner = player;
        return true;
    }

    @Override
    public void tick() {
        this.follower.getLookControl().setLookAt(this.owner, 10.0F, (float) this.follower.getMaxHeadXRot());
        if (this.follower.distanceToSqr(this.owner) >= 256.0D) {
            this.follower.teleportTo(this.owner.getX(), this.owner.getY(), this.owner.getZ());
        } else {
            this.follower.getNavigation().moveTo(this.owner, this.speed);
        }
    }
}
