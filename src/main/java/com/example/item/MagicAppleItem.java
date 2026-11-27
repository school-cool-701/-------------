package com.example.item;

import com.example.ExampleMod;
import com.example.effect.MagicAppleEffect;

import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public final class MagicAppleItem {
	private MagicAppleItem() {
	}

	public static Item create(ResourceKey<Item> itemId) {
		Consumable consumable = Consumable.builder()
				.consumeSeconds(1.6F)
				.animation(ItemUseAnimation.EAT)
				.sound(SoundEvents.GENERIC_EAT)
				.hasConsumeParticles(true)
				.onConsume(new ApplyStatusEffectsConsumeEffect(
						new MobEffectInstance(ExampleMod.MAGIC_APPLE_EFFECT, MagicAppleEffect.DURATION_TICKS, 0)
				))
				.build();

		FoodProperties food = new FoodProperties.Builder()
				.nutrition(4)
				.saturationModifier(0.3F)
				.alwaysEdible()
				.build();

		return new Item(new Item.Properties().setId(itemId).food(food, consumable));
	}
}
