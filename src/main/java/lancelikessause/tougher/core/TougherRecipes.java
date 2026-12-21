package lancelikessause.tougher.core;

import lancelikessause.tougher.core.item.TougherItems;
import net.minecraft.core.block.Blocks;
import net.minecraft.core.item.Items;
import turniplabs.halplibe.helper.RecipeBuilder;

public class TougherRecipes {
	public static void initalizeRecipes() {
		RecipeBuilder.ModifyWorkbench("minecraft")
			.removeRecipe("torch_charcoal")
			.removeRecipe("torch_coal");

		RecipeBuilder.Shaped("minecraft")
			.setShape("A", "B")
			.addInput('A', Items.COAL)
			.addInput('B', Items.STICK)
			.create("torch_charcoal", Blocks.TORCH_COAL);

		RecipeBuilder.Shaped("minecraft")
			.setShape("A", "B")
			.addInput('A', Items.COAL)
			.addInput('B', Items.STICK)
			.create("torch_coal", Blocks.TORCH_COAL);

		/*
		RecipeBuilder.Shaped("tougher")
			.setShape(" A ", "AAA", " A ")
			.addInput('A', Blocks.PLANKS_OAK)
			.create("wood_shield_recipe", ModItems.itemWoodShield);

		RecipeBuilder.Shaped("tougher")
			.setShape(" A ", "ABA", " A ")
			.addInput('A', Blocks.COBBLE_STONE)
			.addInput('A', Blocks.PLANKS_OAK)
			.create("stone_shield_recipe", ModItems.itemStoneShield);

		RecipeBuilder.Shaped("tougher")
			.setShape("AAA", "AAA", " A ")
			.addInput('A', Items.INGOT_IRON)
			.create("iron_shield_recipe", ModItems.itemIronShield);

		RecipeBuilder.Shaped("tougher")
			.setShape("AAA", "AAA", " A ")
			.addInput('A', Items.INGOT_GOLD)
			.create("gold_shield_recipe", ModItems.itemGoldShield);

		RecipeBuilder.Shaped("tougher")
			.setShape("AAA", "AAA", " A ")
			.addInput('A', Items.DIAMOND)
			.create("diamond_shield_recipe", ModItems.itemDiamondShield);

		RecipeBuilder.Shaped("tougher")
			.setShape("AAA", "AAA", " A ")
			.addInput('A', Items.INGOT_STEEL)
			.create("steel_hield_recipe", ModItems.itemSteelShield);
			*/
		RecipeBuilder.Shaped("tougher")
			.setShape(
				"AAA",
				"B B",
				"AAA")
			.addInput('A', Items.INGOT_IRON)
			.addInput('B', Blocks.GLASS)
			.create("lantern_recipe", TougherItems.ITEM_LANTERN_UNLIT);
	}
}
