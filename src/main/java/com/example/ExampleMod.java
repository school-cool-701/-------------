package com.example;

import com.example.effect.MagicAppleEffect;
import com.example.item.LightningStickItem;
import com.example.item.MagicAppleItem;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExampleMod implements ModInitializer {
	public static final String MOD_ID = "modid";

	private static final ResourceKey<Item> LIGHTNING_STICK_ID = ResourceKey.create(Registries.ITEM, id("lightning_stick"));
	private static final ResourceKey<Item> MAGIC_APPLE_ID = ResourceKey.create(Registries.ITEM, id("magic_apple"));

	public static final Holder<MobEffect> MAGIC_APPLE_EFFECT = Registry.registerForHolder(
			BuiltInRegistries.MOB_EFFECT,
			id("magic_apple"),
			new MagicAppleEffect()
	);

	public static final Item LIGHTNING_STICK = Registry.register(
			BuiltInRegistries.ITEM,
			LIGHTNING_STICK_ID,
			new LightningStickItem(new Item.Properties().setId(LIGHTNING_STICK_ID))
	);

	public static final Item MAGIC_APPLE = Registry.register(
			BuiltInRegistries.ITEM,
			MAGIC_APPLE_ID,
			MagicAppleItem.create(MAGIC_APPLE_ID)
	);

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
				.register(output -> output.accept(LIGHTNING_STICK));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
				.register(output -> output.accept(MAGIC_APPLE));
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
