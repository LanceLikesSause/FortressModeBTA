package lancelikessause.tougher.client.renderer;

import lancelikessause.tougher.core.blocks.TougherBlocks;
//import lancelikessause.tougher.client.renderer.*;
//import lancelikessause.tougher.items.ModItems;
import lancelikessause.tougher.core.entity.projectiles.ProjectileSpiderweb;
import lancelikessause.tougher.core.item.TougherItems;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.EntityRendererDispatcher;
import net.minecraft.client.render.block.model.BlockModelCrossedSquares;
import net.minecraft.client.render.block.model.BlockModelDispatcher;
import net.minecraft.client.render.entity.EntityRendererSprite;
import net.minecraft.client.render.item.model.ItemModelDispatcher;
import net.minecraft.client.render.item.model.ItemModelStandard;
//import net.minecraft.core.item.Item;
import net.minecraft.core.block.Blocks;
//import org.useless.dragonfly.DisplayPos;

//import static lancelikessause.tougher.TougherMain.MOD_ID;

@Environment(EnvType.CLIENT)
public class ModRenderers {
	public void initItemModels(ItemModelDispatcher dispatcher) {
		/*
		dispatcher.addDispatch(createShieldModel(ModItems.itemWoodShield, "wood_shield"));
		dispatcher.addDispatch(createShieldModel(ModItems.itemStoneShield, "stone_shield"));
	    dispatcher.addDispatch(createShieldModel(ModItems.itemIronShield, "iron_shield"));
		dispatcher.addDispatch(createShieldModel(ModItems.itemGoldShield, "gold_shield"));
		dispatcher.addDispatch(createShieldModel(ModItems.itemDiamondShield, "diamond_shield"));
		dispatcher.addDispatch(createShieldModel(ModItems.itemSteelShield, "steel_shield"));
		dispatcher.addDispatch(createHammerModel(ModItems.itemHammer, "hammer"));
		dispatcher.addDispatch(new ItemModelStandard(ModItems.itemIronKey));
		dispatcher.addDispatch(new ItemModelStandard(TougherItems.ITEM_FLESH));
		 */
		dispatcher.addDispatch(new ItemModelStandard(TougherItems.ITEM_LANTERN_LIT).setFullBright());
		dispatcher.addDispatch(new ItemModelStandard(TougherItems.ITEM_LANTERN_UNLIT).setFullBright());
	}

	/*
	private ItemModelStandard createShieldModel(Item shield, String texture) {
		ItemModelStandard shieldModel = new ItemModelStandard(shield).setIcon(MOD_ID + ":item/" + texture);
		shieldModel.setDisplayPos("firstperson_righthand", new DisplayPos(0.070625F, 0.2F, 0.070625F, 0.0F, 0.0F, 0F, 0.68F, 0.68F, 0.68F));
		shieldModel.setDisplayPos("firstperson_lefthand", new DisplayPos(0.070625F, 0.2F, 0.070625F, 0.0F, 0.0F, 0F, 0.68F, 0.68F, 0.68F));
		shieldModel.setDisplayPos("thirdperson_righthand", new DisplayPos(0.12F, -0.10F, 0.1F, 0.0F, -90.0F, 0.0F, 0.85F, 0.85F, 0.8F));
		shieldModel.setDisplayPos("thirdperson_lefthand", new DisplayPos(0.12F, -0.10F, 0.1F, 0.0F, 90.0F, 0.0F, 0.85F, 0.85F, 0.8F));
		return shieldModel;
	}

	public ItemModelStandard createHammerModel(Item hammer, String texture) {
		ItemModelStandard hammerModel = new ItemModelStandard(hammer).setIcon(MOD_ID + ":item/" + texture);
		hammerModel.setDisplayPos("firstperson_righthand", new DisplayPos(0.070625F, 0.2F, 0.070625F, 0.0F, -90.0F, 25.0F, 1.36F, 1.36F, 1.36F));
		hammerModel.setDisplayPos("firstperson_lefthand", new DisplayPos(0.070625F, 0.2F, 0.070625F, 0.0F, 90.0F, -25.0F, 1.36F, 1.36F, 1.36F));
		hammerModel.setDisplayPos("thirdperson_righthand", new DisplayPos(0.0F, 0.85F, 0.03125F, 0.0F, -90.0F, 55.0F, 1.7F, 1.75F, 1.7F));
		hammerModel.setDisplayPos("thirdperson_lefthand", new DisplayPos(0.0F, 0.85F, 0.03125F, 0.0F, 90.0F, -55.0F, 1.7F, 1.7F, 1.7F));
		return hammerModel;
	}
	*/

	public void initEntityModels(EntityRendererDispatcher dispatcher) {
	/*
		dispatcher.assignRenderer(MobAutomaton.class, new MobRendererAutomaton());
		dispatcher.assignRenderer(MobTroll.class, new MobRendererTroll());
		dispatcher.assignRenderer(MobWraith.class, new MobRendererWraith());
		dispatcher.assignRenderer(MobMeaty.class, new MobRendererMeaty());
		dispatcher.assignRenderer(MobLich.class, new MobRendererLich());
		dispatcher.assignRenderer(MobGoblin.class, new MobRendererGoblin());
		dispatcher.assignRenderer(MobTreant.class, new MobRendererTreant());
	*/
		dispatcher.assignRenderer(ProjectileSpiderweb.class, new EntityRendererSprite<>(Blocks.COBWEB.asItem()).setScale(3.0f));
	}

	public void initBlockModels(BlockModelDispatcher dispatcher){
		dispatcher.addDispatch(
			new BlockModelCrossedSquares<>(TougherBlocks.SPIDERWEB)
				.setAllTextures("minecraft:block/cobweb")
		);
	}
}
