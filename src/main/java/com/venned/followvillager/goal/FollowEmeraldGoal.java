package com.venned.followvillager.goal;

import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.item.crafting.Ingredient;


public class FollowEmeraldGoal extends TemptGoal {

    public FollowEmeraldGoal(PathfinderMob mob, double speedModifier, Ingredient items, boolean canScare) {
        super(mob, speedModifier, items, canScare);
    }

    @Override
    public void start() {
        clearBrainMovement();
        super.start();
    }

    @Override
    public void tick() {
        clearBrainMovement();
        super.tick();
    }

    private void clearBrainMovement() {
        mob.getBrain().eraseMemory(MemoryModuleType.WALK_TARGET);
        mob.getBrain().eraseMemory(MemoryModuleType.PATH);
    }
}
