package com.playerhead.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayerEntity.class)
public abstract class ServerPlayerEntityMixin {

    @Inject(method = "onDeath", at = @At("TAIL"))
    private void playerhead$dropHead(DamageSource source, CallbackInfo ci) {
        ServerPlayerEntity player = (ServerPlayerEntity) (Object) this;
        ServerWorld world = player.getEntityWorld();

        CreeperEntity creeper = getCreeper(source);
        if (creeper == null || !creeper.isCharged()) {
            return;
        }

        ItemStack stack = new ItemStack(Items.PLAYER_HEAD);
        stack.set(DataComponentTypes.PROFILE, ProfileComponent.ofStatic(player.getGameProfile()));

        player.dropStack(world, stack);
    }

    private static CreeperEntity getCreeper(DamageSource source) {
        Entity direct = source.getSource();
        if (direct instanceof CreeperEntity creeper) {
            return creeper;
        }

        Entity attacker = source.getAttacker();
        if (attacker instanceof CreeperEntity creeper) {
            return creeper;
        }

        return null;
    }
}
