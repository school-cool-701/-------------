package com.example.effect;

import com.example.ExampleMod;

import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class MagicAppleEffect extends MobEffect {
	public static final int DURATION_TICKS = 30 * 20;

	public MagicAppleEffect() {
		super(MobEffectCategory.BENEFICIAL, 0xFF66CC);

		this.addAttributeModifier(
				Attributes.MOVEMENT_SPEED,
				Identifier.fromNamespaceAndPath(ExampleMod.MOD_ID, "magic_apple_speed"),
				0.5,
				AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
		);
		this.addAttributeModifier(
				Attributes.JUMP_STRENGTH,
				Identifier.fromNamespaceAndPath(ExampleMod.MOD_ID, "magic_apple_jump"),
				0.4,
				AttributeModifier.Operation.ADD_VALUE
		);
	}
}
