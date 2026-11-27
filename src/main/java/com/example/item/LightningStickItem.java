package com.example.item;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class LightningStickItem extends Item {
	private static final double MAX_RANGE = 50.0;

	public LightningStickItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		return strike(level, player);
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		Player player = context.getPlayer();
		if (player == null) {
			return InteractionResult.PASS;
		}
		return strike(context.getLevel(), player);
	}

	private static InteractionResult strike(Level level, Player player) {
		HitResult hit = player.pick(MAX_RANGE, 0.0F, false);
		if (hit.getType() != HitResult.Type.BLOCK) {
			return InteractionResult.PASS;
		}

		BlockHitResult blockHit = (BlockHitResult) hit;

		if (level instanceof ServerLevel serverLevel) {
			LightningBolt bolt = EntityTypes.LIGHTNING_BOLT.create(serverLevel, EntitySpawnReason.TRIGGERED);
			if (bolt == null) {
				return InteractionResult.PASS;
			}

			Vec3 target = blockHit.getLocation();
			bolt.snapTo(target);
			if (player instanceof ServerPlayer serverPlayer) {
				bolt.setCause(serverPlayer);
			}
			serverLevel.addFreshEntity(bolt);
		}

		return InteractionResult.SUCCESS;
	}
}
