package lancelikessause.tougher.core.blocks;

import net.minecraft.core.block.Block;
import net.minecraft.core.block.Blocks;
import net.minecraft.core.block.material.Materials;
import net.minecraft.core.block.tag.BlockTags;
import net.minecraft.core.sound.BlockSounds;

import static lancelikessause.tougher.TougherMod.MOD_ID;

public class TougherBlocks {
	public static Block<?> SPIDERWEB;

	public static void initializeBlocks() {
		SPIDERWEB = Blocks.register(MOD_ID, "tougher:block/spiderweb", 2000,
				b -> new BlockSpiderweb(b, Materials.WEB))
			.withBlastResistance(1f)
			.withHardness(1.0f)
			.withSound(BlockSounds.CLOTH)
			.withTags(BlockTags.MINEABLE_BY_SWORD);

		Blocks.CROPS_WHEAT.withHardness(1F).withTags(BlockTags.MINEABLE_BY_HOE);
		Blocks.CROPS_PUMPKIN.withHardness(1F).withTags(BlockTags.MINEABLE_BY_HOE);}
}
