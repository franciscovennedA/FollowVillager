package com.venned.followvillager.mixin;

import com.venned.followvillager.goal.FollowEmeraldGoal;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerType;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(Villager.class)
public abstract class VillagerMixin extends AbstractVillager {

    protected VillagerMixin(EntityType<? extends AbstractVillager> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(
            method = "<init>(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/npc/VillagerType;)V",
            at = @At("TAIL")
    )
    private void followvillager$addEmeraldTempt(EntityType<? extends Villager> entityType, Level level,
                                                VillagerType villagerType, CallbackInfo ci) {
        this.goalSelector.addGoal(2, new FollowEmeraldGoal(
                this,
                1.1,
                Ingredient.of(Items.EMERALD, Items.EMERALD_BLOCK),
                false
        ));
    }
}
