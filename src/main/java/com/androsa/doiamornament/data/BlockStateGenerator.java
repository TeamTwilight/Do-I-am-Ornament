package com.androsa.doiamornament.data;

import com.androsa.doiamornament.DoIAmOrnamentMod;
import com.androsa.doiamornament.ModBlocks;
import com.androsa.ornamental.blocks.*;
import com.androsa.ornamental.data.provider.OrnamentalBlockStateProvider;
import com.mojang.datafixers.util.Either;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.SlabType;
import twilightforest.TwilightForestMod;
import twilightforest.init.TFBlocks;

import java.util.function.Supplier;

public class BlockStateGenerator extends OrnamentalBlockStateProvider {

	public BlockStateGenerator(BlockModelGenerators models) {
		super(models, DoIAmOrnamentMod.MODID, TwilightForestMod.ID);
	}

	@Override
	public void runBlockGen() {
		stairsBasic(ModBlocks.ironwood_stairs, "ironwood_block");
		stairsFiery(ModBlocks.fiery_stairs);
		stairsBasic(ModBlocks.steeleaf_stairs, "steeleaf_block");
		stairsBasic(ModBlocks.arctic_fur_stairs, "arctic_fur_block");
		stairsTwoLayer(ModBlocks.carminite_stairs, "carminite_block", "carminite_block_overlay", 4, 7);
		stairsColumn(ModBlocks.twilight_oak_log_stairs, "twilight_oak_log", "twilight_oak_log_top");
		stairsColumn(ModBlocks.canopy_log_stairs, "canopy_log", "canopy_log_top");
		stairsColumn(ModBlocks.mangrove_log_stairs, "mangrove_log", "mangrove_log_top");
		stairsColumn(ModBlocks.dark_oak_log_stairs, "dark_log", "dark_log_top");
		stairsColumn(ModBlocks.time_log_stairs, "time_log", "time_log_top");
		stairsColumn(ModBlocks.transformation_log_stairs, "transformation_log", "transformation_log_top");
		stairsColumn(ModBlocks.mining_log_stairs, "mining_log", "mining_log_top");
		stairsColumn(ModBlocks.sorting_log_stairs, "sorting_log", "sorting_log_top");

		slabBasic(ModBlocks.ironwood_slab, TFBlocks.IRONWOOD_BLOCK);
		slabFiery(ModBlocks.fiery_slab, TFBlocks.FIERY_BLOCK);
		slabBasic(ModBlocks.steeleaf_slab, TFBlocks.STEELEAF_BLOCK);
		slabBasic(ModBlocks.arctic_fur_slab, TFBlocks.ARCTIC_FUR_BLOCK);
		slabTwoLayer(ModBlocks.carminite_slab, TFBlocks.CARMINITE_BLOCK, "carminite_block", "carminite_block_overlay", 4, 7);
		slabColumn(ModBlocks.twilight_oak_log_slab, TFBlocks.TWILIGHT_OAK_LOG, "twilight_oak_log", "twilight_oak_log_top");
		slabColumn(ModBlocks.canopy_log_slab, TFBlocks.CANOPY_LOG, "canopy_log", "canopy_log_top");
		slabColumn(ModBlocks.mangrove_log_slab, TFBlocks.MANGROVE_LOG, "mangrove_log", "mangrove_log_top");
		slabColumn(ModBlocks.dark_oak_log_slab, TFBlocks.DARK_LOG, "dark_log", "dark_log_top");
		slabColumn(ModBlocks.time_log_slab, TFBlocks.TIME_LOG, "time_log", "time_log_top");
		slabColumn(ModBlocks.transformation_log_slab, TFBlocks.TRANSFORMATION_LOG, "transformation_log", "transformation_log_top");
		slabColumn(ModBlocks.mining_log_slab, TFBlocks.MINING_LOG, "mining_log", "mining_log_top");
		slabColumn(ModBlocks.sorting_log_slab, TFBlocks.SORTING_LOG, "sorting_log", "sorting_log_top");

		fenceBasic(ModBlocks.ironwood_fence, "ironwood_block");
		fenceFiery(ModBlocks.fiery_fence);
		fenceBasic(ModBlocks.steeleaf_fence, "steeleaf_block");
		fenceBasic(ModBlocks.arctic_fur_fence, "arctic_fur_block");
		fenceTwoLayer(ModBlocks.carminite_fence, "carminite_block", "carminite_block_overlay", 4, 7);
		fenceColumn(ModBlocks.twilight_oak_log_fence, "twilight_oak_log", "twilight_oak_log_top");
		fenceColumn(ModBlocks.canopy_log_fence, "canopy_log", "canopy_log_top");
		fenceColumn(ModBlocks.mangrove_log_fence, "mangrove_log", "mangrove_log_top");
		fenceColumn(ModBlocks.dark_oak_log_fence, "dark_log", "dark_log_top");
		fenceColumn(ModBlocks.time_log_fence, "time_log", "time_log_top");
		fenceColumn(ModBlocks.transformation_log_fence, "transformation_log", "transformation_log_top");
		fenceColumn(ModBlocks.mining_log_fence, "mining_log", "mining_log_top");
		fenceColumn(ModBlocks.sorting_log_fence, "sorting_log", "sorting_log_top");

		trapdoorBasic(ModBlocks.ironwood_trapdoor, "ironwood");
		trapdoorExist(ModBlocks.fiery_trapdoor, "fiery");
		trapdoorBasic(ModBlocks.steeleaf_trapdoor, "steeleaf");
		trapdoorBasic(ModBlocks.arctic_fur_trapdoor, "arctic_fur");
		trapdoorExist(ModBlocks.carminite_trapdoor, "carminite");
		trapdoorTF(ModBlocks.twilight_oak_log_trapdoor, "twilight_oak_log");
		trapdoorTF(ModBlocks.canopy_log_trapdoor, "canopy_log");
		trapdoorTF(ModBlocks.mangrove_log_trapdoor, "mangrove_log");
		trapdoorTF(ModBlocks.dark_oak_log_trapdoor, "dark_log");
		trapdoorTF(ModBlocks.time_log_trapdoor, "time_log");
		trapdoorTF(ModBlocks.transformation_log_trapdoor, "transformation_log");
		trapdoorTF(ModBlocks.mining_log_trapdoor, "mining_log");
		trapdoorTF(ModBlocks.sorting_log_trapdoor, "sorting_log");

		fenceGateTwoLayer(ModBlocks.ironwood_fence_gate, "ironwood_pattern", "ironwood_block", 0, 0);
		fenceGateFiery(ModBlocks.fiery_fence_gate);
		fenceGateBasic(ModBlocks.steeleaf_fence_gate, "steeleaf_block");
		fenceGateBasic(ModBlocks.arctic_fur_fence_gate, "arctic_fur_block");
		fenceGateTwoLayer(ModBlocks.carminite_fence_gate, "carminite_block", "carminite_block_overlay", 4, 7);
		fenceGateColumn(ModBlocks.twilight_oak_log_fence_gate, "twilight_oak_log", "twilight_oak_log_top");
		fenceGateColumn(ModBlocks.canopy_log_fence_gate, "canopy_log", "canopy_log_top");
		fenceGateColumn(ModBlocks.mangrove_log_fence_gate, "mangrove_log", "mangrove_log_top");
		fenceGateColumn(ModBlocks.dark_oak_log_fence_gate, "dark_log", "dark_log_top");
		fenceGateColumn(ModBlocks.time_log_fence_gate, "time_log", "time_log_top");
		fenceGateColumn(ModBlocks.transformation_log_fence_gate, "transformation_log", "transformation_log_top");
		fenceGateColumn(ModBlocks.mining_log_fence_gate, "mining_log", "mining_log_top");
		fenceGateColumn(ModBlocks.sorting_log_fence_gate, "sorting_log", "sorting_log_top");

		doorBasic(ModBlocks.ironwood_door, "ironwood");
		doorExist(ModBlocks.fiery_door, "fiery");
		doorBasic(ModBlocks.steeleaf_door, "steeleaf");
		doorExist(ModBlocks.carminite_door, "carminite");
		doorBasic(ModBlocks.arctic_fur_door, "arctic_fur");
		doorHidden(ModBlocks.twilight_oak_log_door, "twilight_oak_log");
		doorHidden(ModBlocks.canopy_log_door, "canopy_log");
		doorHidden(ModBlocks.mangrove_log_door, "mangrove_log");
		doorHidden(ModBlocks.dark_oak_log_door, "dark_log");
		doorHidden(ModBlocks.time_log_door, "time_log");
		doorHidden(ModBlocks.transformation_log_door, "transformation_log");
		doorHidden(ModBlocks.mining_log_door, "mining_log");
		doorHidden(ModBlocks.sorting_log_door, "sorting_log");

		poleBasic(ModBlocks.ironwood_pole, TFBlocks.IRONWOOD_BLOCK, "ironwood_block");
		poleFiery(ModBlocks.fiery_pole, TFBlocks.FIERY_BLOCK);
		poleBasic(ModBlocks.steeleaf_pole, TFBlocks.STEELEAF_BLOCK, "steeleaf_block");
		poleBasic(ModBlocks.arctic_fur_pole, TFBlocks.ARCTIC_FUR_BLOCK, "arctic_fur_block");
		poleTwoLayer(ModBlocks.carminite_pole, TFBlocks.CARMINITE_BLOCK, "carminite_block", "carminite_block_overlay", 4, 7);
		poleColumn(ModBlocks.twilight_oak_log_pole, Either.right(TFBlocks.TWILIGHT_OAK_LOG), "twilight_oak_log", "twilight_oak_log_top");
		poleColumn(ModBlocks.canopy_log_pole, Either.right(TFBlocks.CANOPY_LOG), "canopy_log", "canopy_log_top");
		poleColumn(ModBlocks.mangrove_log_pole, Either.right(TFBlocks.MANGROVE_LOG), "mangrove_log", "mangrove_log_top");
		poleColumn(ModBlocks.dark_oak_log_pole, Either.right(TFBlocks.DARK_LOG), "dark_log", "dark_log_top");
		poleColumn(ModBlocks.time_log_pole, Either.right(TFBlocks.TIME_LOG), "time_log", "time_log_top");
		poleColumn(ModBlocks.transformation_log_pole, Either.right(TFBlocks.TRANSFORMATION_LOG), "transformation_log", "transformation_log_top");
		poleColumn(ModBlocks.mining_log_pole, Either.right(TFBlocks.MINING_LOG), "mining_log", "mining_log_top");
		poleColumn(ModBlocks.sorting_log_pole, Either.right(TFBlocks.SORTING_LOG), "sorting_log", "sorting_log_top");
		poleBasic(ModBlocks.twilight_oak_plank_pole, TFBlocks.TWILIGHT_OAK_PLANKS, "twilight_oak_planks");
		poleBasic(ModBlocks.canopy_plank_pole, TFBlocks.CANOPY_PLANKS, "canopy_planks");
		poleBasic(ModBlocks.mangrove_plank_pole, TFBlocks.MANGROVE_PLANKS, "mangrove_planks");
		poleBasic(ModBlocks.dark_oak_plank_pole, TFBlocks.DARK_PLANKS, "dark_planks");
		poleBasic(ModBlocks.time_plank_pole, TFBlocks.TIME_PLANKS, "time_planks");
		poleBasic(ModBlocks.transformation_plank_pole, TFBlocks.TRANSFORMATION_PLANKS, "transformation_planks");
		poleBasic(ModBlocks.mining_plank_pole, TFBlocks.MINING_PLANKS, "mining_planks");
		poleBasic(ModBlocks.sorting_plank_pole, TFBlocks.SORTING_PLANKS, "sorting_planks");

		beamBasic(ModBlocks.ironwood_beam, TFBlocks.IRONWOOD_BLOCK, "ironwood_block");
		beamFiery(ModBlocks.fiery_beam, TFBlocks.FIERY_BLOCK);
		beamBasic(ModBlocks.steeleaf_beam, TFBlocks.STEELEAF_BLOCK, "steeleaf_block");
		beamBasic(ModBlocks.arctic_fur_beam, TFBlocks.ARCTIC_FUR_BLOCK, "arctic_fur_block");
		beamTwoLayer(ModBlocks.carminite_beam, TFBlocks.CARMINITE_BLOCK, "carminite_block", "carminite_block_overlay", 4, 7);
		beamColumn(ModBlocks.twilight_oak_log_beam, Either.right(TFBlocks.TWILIGHT_OAK_LOG), "twilight_oak_log_top", "twilight_oak_log");
		beamColumn(ModBlocks.canopy_log_beam, Either.right(TFBlocks.CANOPY_LOG), "canopy_log_top", "canopy_log");
		beamColumn(ModBlocks.mangrove_log_beam, Either.right(TFBlocks.MANGROVE_LOG), "mangrove_log_top", "mangrove_log");
		beamColumn(ModBlocks.dark_oak_log_beam, Either.right(TFBlocks.DARK_LOG), "dark_log_top", "dark_log");
		beamColumn(ModBlocks.time_log_beam, Either.right(TFBlocks.TIME_LOG), "time_log_top", "time_log");
		beamColumn(ModBlocks.transformation_log_beam, Either.right(TFBlocks.TRANSFORMATION_LOG), "transformation_log_top", "transformation_log");
		beamColumn(ModBlocks.mining_log_beam, Either.right(TFBlocks.MINING_LOG), "mining_log_top", "mining_log");
		beamColumn(ModBlocks.sorting_log_beam, Either.right(TFBlocks.SORTING_LOG), "sorting_log_top", "sorting_log");
		beamBasic(ModBlocks.twilight_oak_plank_beam, TFBlocks.TWILIGHT_OAK_PLANKS, "twilight_oak_planks");
		beamBasic(ModBlocks.canopy_plank_beam, TFBlocks.CANOPY_PLANKS, "canopy_planks");
		beamBasic(ModBlocks.mangrove_plank_beam, TFBlocks.MANGROVE_PLANKS, "mangrove_planks");
		beamBasic(ModBlocks.dark_oak_plank_beam, TFBlocks.DARK_PLANKS, "dark_planks");
		beamBasic(ModBlocks.time_plank_beam, TFBlocks.TIME_PLANKS, "time_planks");
		beamBasic(ModBlocks.transformation_plank_beam, TFBlocks.TRANSFORMATION_PLANKS, "transformation_planks");
		beamBasic(ModBlocks.mining_plank_beam, TFBlocks.MINING_PLANKS, "mining_planks");
		beamBasic(ModBlocks.sorting_plank_beam, TFBlocks.SORTING_PLANKS, "sorting_planks");

		wallBasic(ModBlocks.ironwood_wall, "ironwood_block");
		wallFiery(ModBlocks.fiery_wall);
		wallBasic(ModBlocks.steeleaf_wall, "steeleaf_block");
		wallBasic(ModBlocks.arctic_fur_wall, "arctic_fur_block");
		wallTwoLayer(ModBlocks.carminite_wall, "carminite_block", "carminite_block_overlay", 4, 7);
		wallColumn(ModBlocks.twilight_oak_log_wall, "twilight_oak_log", "twilight_oak_log_top");
		wallColumn(ModBlocks.canopy_log_wall, "canopy_log", "canopy_log_top");
		wallColumn(ModBlocks.mangrove_log_wall, "mangrove_log", "mangrove_log_top");
		wallColumn(ModBlocks.dark_oak_log_wall, "dark_log", "dark_log_top");
		wallColumn(ModBlocks.time_log_wall, "time_log", "time_log_top");
		wallColumn(ModBlocks.transformation_log_wall, "transformation_log", "transformation_log_top");
		wallColumn(ModBlocks.mining_log_wall, "mining_log", "mining_log_top");
		wallColumn(ModBlocks.sorting_log_wall, "sorting_log", "sorting_log_top");
		wallBasic(ModBlocks.twilight_oak_plank_wall, "twilight_oak_planks");
		wallBasic(ModBlocks.canopy_plank_wall, "canopy_planks");
		wallBasic(ModBlocks.mangrove_plank_wall, "mangrove_planks");
		wallBasic(ModBlocks.dark_oak_plank_wall, "dark_planks");
		wallBasic(ModBlocks.time_plank_wall, "time_planks");
		wallBasic(ModBlocks.transformation_plank_wall, "transformation_planks");
		wallBasic(ModBlocks.mining_plank_wall, "mining_planks");
		wallBasic(ModBlocks.sorting_plank_wall, "sorting_planks");

		saddleDoorBasic(ModBlocks.ironwood_saddle_door, "ironwood");
		saddleDoorExist(ModBlocks.fiery_saddle_door, "fiery");
		saddleDoorBasic(ModBlocks.steeleaf_saddle_door, "steeleaf");
		saddleDoorExist(ModBlocks.carminite_saddle_door, "carminite");
		saddleDoorBasic(ModBlocks.arctic_fur_saddle_door, "arctic_fur");
		saddleDoorHidden(ModBlocks.twilight_oak_log_saddle_door, "twilight_oak_log");
		saddleDoorHidden(ModBlocks.canopy_log_saddle_door, "canopy_log");
		saddleDoorHidden(ModBlocks.mangrove_log_saddle_door, "mangrove_log");
		saddleDoorHidden(ModBlocks.dark_oak_log_saddle_door, "dark_log");
		saddleDoorHidden(ModBlocks.time_log_saddle_door, "time_log");
		saddleDoorHidden(ModBlocks.transformation_log_saddle_door, "transformation_log");
		saddleDoorHidden(ModBlocks.mining_log_saddle_door, "mining_log");
		saddleDoorHidden(ModBlocks.sorting_log_saddle_door, "sorting_log");
		saddleDoorHidden(ModBlocks.twilight_oak_plank_saddle_door, "twilight_oak_trapdoor");
		saddleDoorHidden(ModBlocks.canopy_plank_saddle_door, "canopy_trapdoor");
		saddleDoorHidden(ModBlocks.mangrove_plank_saddle_door, "mangrove_trapdoor");
		saddleDoorHidden(ModBlocks.dark_oak_plank_saddle_door, "dark_trapdoor");
		saddleDoorHidden(ModBlocks.time_plank_saddle_door, "time_trapdoor");
		saddleDoorHidden(ModBlocks.transformation_plank_saddle_door, "transformation_trapdoor");
		saddleDoorHidden(ModBlocks.mining_plank_saddle_door, "mining_trapdoor");
		saddleDoorHidden(ModBlocks.sorting_plank_saddle_door, "sorting_trapdoor");

		supportBasic(ModBlocks.ironwood_support, "ironwood_block");
		supportFiery(ModBlocks.fiery_support);
		supportBasic(ModBlocks.steeleaf_support, "steeleaf_block");
		supportBasic(ModBlocks.arctic_fur_support, "arctic_fur_block");
		supportTwoLayer(ModBlocks.carminite_support, "carminite_block", "carminite_block_overlay", 4, 7);
		supportColumn(ModBlocks.twilight_oak_log_support, "twilight_oak_log", "twilight_oak_log_top");
		supportColumn(ModBlocks.canopy_log_support, "canopy_log", "canopy_log_top");
		supportColumn(ModBlocks.mangrove_log_support, "mangrove_log", "mangrove_log_top");
		supportColumn(ModBlocks.dark_oak_log_support, "dark_log", "dark_log_top");
		supportColumn(ModBlocks.time_log_support, "time_log", "time_log_top");
		supportColumn(ModBlocks.transformation_log_support, "transformation_log", "transformation_log_top");
		supportColumn(ModBlocks.mining_log_support, "mining_log", "mining_log_top");
		supportColumn(ModBlocks.sorting_log_support, "sorting_log", "sorting_log_top");
		supportBasic(ModBlocks.twilight_oak_plank_support, "twilight_oak_planks");
		supportBasic(ModBlocks.canopy_plank_support, "canopy_planks");
		supportBasic(ModBlocks.mangrove_plank_support, "mangrove_planks");
		supportBasic(ModBlocks.dark_oak_plank_support, "dark_planks");
		supportBasic(ModBlocks.time_plank_support, "time_planks");
		supportBasic(ModBlocks.transformation_plank_support, "transformation_planks");
		supportBasic(ModBlocks.mining_plank_support, "mining_planks");
		supportBasic(ModBlocks.sorting_plank_support, "sorting_planks");
	}

	private void stairsTwoLayer(Supplier<? extends OrnamentStair> block, String base, String over, int alight, int olight) {
		TextureMapping mapping = new TextureMapping()
				.put(TextureSlot.ALL, new Material(locParent(base)))
				.put(BlockModelGenerator.OVERLAY, new Material(locParent(over)))
				.put(TextureSlot.PARTICLE, new Material(locParent(base)));
		Identifier stairs = BlockModelGenerator.stairs2Layer(alight, olight).build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier stairsInner = BlockModelGenerator.stairsInner2Layer(alight, olight).suffix("_inner").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier stairsOuter = BlockModelGenerator.stairsOuter2Layer(alight, olight).suffix("_outer").build().create(block.get(), mapping, blockModels.modelOutput);

		blockModels.blockStateOutput.accept(BlockModelGenerators.createStairs(block.get(),
				BlockModelGenerators.plainVariant(stairsInner),
				BlockModelGenerators.plainVariant(stairs),
				BlockModelGenerators.plainVariant(stairsOuter)));
		blockModels.registerSimpleItemModel(block.get().asItem(), stairs);
	}

	public void stairsFiery(Supplier<? extends StairBlock> block) {
		String name = BuiltInRegistries.BLOCK.getKey(block.get()).getPath();
		Identifier straight = locMod("fiery/" + name);
		Identifier inner = locMod("fiery/" + name + "_inner");
		Identifier outer = locMod("fiery/" + name + "_outer");

		blockModels.blockStateOutput.accept(BlockModelGenerators.createStairs(block.get(),
				BlockModelGenerators.plainVariant(inner),
				BlockModelGenerators.plainVariant(straight),
				BlockModelGenerators.plainVariant(outer)));
		blockModels.registerSimpleItemModel(block.get().asItem(), straight);
	}

	public void slabTwoLayer(Supplier<? extends SlabBlock> block, Supplier<? extends Block> doubleslab, String base, String over, int alight, int olight) {
		TextureMapping mapping = new TextureMapping()
				.put(TextureSlot.ALL, new Material(locParent(base)))
				.put(BlockModelGenerator.OVERLAY, new Material(locParent(over)))
				.put(TextureSlot.PARTICLE, new Material(locParent(base)));
		Identifier bottom = BlockModelGenerator.slab2Layer(alight, olight).build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier top = BlockModelGenerator.slabTop2Layer(alight, olight).suffix("_top").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier full = ModelLocationUtils.getModelLocation(doubleslab.get());

		BlockModelDefinitionGenerator slabgen = MultiVariantGenerator.dispatch(block.get())
				.with(PropertyDispatch.initial(BlockStateProperties.SLAB_TYPE)
						.select(SlabType.BOTTOM, BlockModelGenerators.plainVariant(bottom))
						.select(SlabType.TOP, BlockModelGenerators.plainVariant(top))
						.select(SlabType.DOUBLE, BlockModelGenerators.plainVariant(full)));
		blockModels.blockStateOutput.accept(slabgen);
		blockModels.registerSimpleItemModel(block.get(), bottom);
	}

	public void slabFiery(Supplier<? extends SlabBlock> block, Supplier<? extends Block> doubleslab) {
		String name = BuiltInRegistries.BLOCK.getKey(block.get()).getPath();
		Identifier bottom = locMod("fiery/" + name);
		Identifier top = locMod("fiery/" + name + "_top");
		Identifier full = ModelLocationUtils.getModelLocation(doubleslab.get());

		BlockModelDefinitionGenerator slabgen = MultiVariantGenerator.dispatch(block.get())
				.with(PropertyDispatch.initial(BlockStateProperties.SLAB_TYPE)
						.select(SlabType.BOTTOM, BlockModelGenerators.plainVariant(bottom))
						.select(SlabType.TOP, BlockModelGenerators.plainVariant(top))
						.select(SlabType.DOUBLE, BlockModelGenerators.plainVariant(full)));
		blockModels.blockStateOutput.accept(slabgen);
		blockModels.registerSimpleItemModel(block.get(), bottom);
	}

	public void fenceTwoLayer(Supplier<? extends FenceBlock> block, String base, String over, int alight, int olight) {
		TextureMapping mapping = new TextureMapping()
				.put(TextureSlot.ALL, new Material(locParent(base)))
				.put(BlockModelGenerator.OVERLAY, new Material(locParent(over)))
				.put(TextureSlot.PARTICLE, new Material(locParent(base)));
		TextureMapping invMapping = new TextureMapping()
				.put(TextureSlot.TOP, new Material(locParent(base)))
				.put(TextureSlot.BOTTOM, new Material(locParent(base)))
				.put(TextureSlot.SIDE, new Material(locParent(base)));
		Identifier post = BlockModelGenerator.fencePost2Layer(alight, olight).suffix("_post").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier north = BlockModelGenerator.fenceNorth2Layer(alight, olight).suffix("_side_north").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier east = BlockModelGenerator.fenceEast2Layer(alight, olight).suffix("_side_east").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier south = BlockModelGenerator.fenceSouth2Layer(alight, olight).suffix("_side_south").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier west = BlockModelGenerator.fenceWest2Layer(alight, olight).suffix("_side_west").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier i = FENCE_INVENTORY.create(block.get(), invMapping, blockModels.modelOutput);

		blockModels.blockStateOutput.accept(BlockModelGenerators.createCustomFence(block.get(), BlockModelGenerators.plainVariant(post), BlockModelGenerators.plainVariant(north), BlockModelGenerators.plainVariant(east), BlockModelGenerators.plainVariant(south), BlockModelGenerators.plainVariant(west)));
		blockModels.registerSimpleItemModel(block.get(), i);
	}

	public void fenceFiery(Supplier<? extends FenceBlock> block) {
		String name = BuiltInRegistries.BLOCK.getKey(block.get()).getPath();
		Identifier post = locMod("fiery/" + name + "_post");
		Identifier north = locMod("fiery/" + name + "_side_north");
		Identifier east = locMod("fiery/" + name + "_side_east");
		Identifier south = locMod("fiery/" + name + "_side_south");
		Identifier west = locMod("fiery/" + name + "_side_west");
		Identifier inventory = Identifier.fromNamespaceAndPath(DoIAmOrnamentMod.MODID, "item/" + name);

		blockModels.blockStateOutput.accept(BlockModelGenerators.createCustomFence(block.get(), BlockModelGenerators.plainVariant(post), BlockModelGenerators.plainVariant(north), BlockModelGenerators.plainVariant(east), BlockModelGenerators.plainVariant(south), BlockModelGenerators.plainVariant(west)));
		blockModels.registerSimpleItemModel(block.get(), inventory);
	}

	public void trapdoorTF(Supplier<? extends TrapDoorBlock> block, String name) {
		this.trapdoor(block, this.locParent(name), true);
	}

	public void trapdoorExist(Supplier<? extends TrapDoorBlock> block, String dir) {
		String name = BuiltInRegistries.BLOCK.getKey(block.get()).getPath();
		Identifier bottom = locMod(String.format("%s/%s_bottom", dir, name));
		Identifier top = locMod(String.format("%s/%s_top", dir, name));
		Identifier open = locMod(String.format("%s/%s_open", dir, name));

		this.blockModels.blockStateOutput.accept(BlockModelGenerators.createTrapdoor(block.get(),
				BlockModelGenerators.plainVariant(top),
				BlockModelGenerators.plainVariant(bottom),
				BlockModelGenerators.plainVariant(open)));
		this.blockModels.registerSimpleItemModel(block.get(), bottom);
	}

	public void fenceGateTwoLayer(Supplier<? extends FenceGateBlock> block, String base, String over, int alight, int olight) {
		TextureMapping mapping = new TextureMapping()
				.put(TextureSlot.ALL, new Material(locParent(base)))
				.put(BlockModelGenerator.OVERLAY, new Material(locParent(over)))
				.put(TextureSlot.PARTICLE, new Material(locParent(base)));
		Identifier gate = BlockModelGenerator.fenceGate2Layer(alight, olight, true, 5.0F, 16.0F, 6.0F, 15.0F, 6.0F, 9.0F, 12.0F, 15.0F).build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier gateOpen = BlockModelGenerator.fenceGateOpen2Layer(alight, olight, true, 5.0F, 16.0F, 6.0F, 15.0F, 6.0F, 9.0F, 12.0F, 15.0F).suffix("_open").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier gateWall = BlockModelGenerator.fenceGate2Layer(alight, olight, false, 2.0F, 13.0F, 3.0F, 12.0F, 3.0F, 6.0F, 9.0F, 12.0F).suffix("_wall").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier gateWallOpen = BlockModelGenerator.fenceGateOpen2Layer(alight, olight, true, 2.0F, 13.0F, 3.0F, 12.0F, 3.0F, 6.0F, 9.0F, 12.0F).suffix("_wall_open").build().create(block.get(), mapping, blockModels.modelOutput);

		this.blockModels.blockStateOutput.accept(BlockModelGenerators.createFenceGate(block.get(),
				BlockModelGenerators.plainVariant(gateOpen),
				BlockModelGenerators.plainVariant(gate),
				BlockModelGenerators.plainVariant(gateWallOpen),
				BlockModelGenerators.plainVariant(gateWall),
				true));
		this.blockModels.registerSimpleItemModel(block.get(), gate);
	}

	public void fenceGateFiery(Supplier<? extends FenceGateBlock> block) {
		String name = BuiltInRegistries.BLOCK.getKey(block.get()).getPath();
		Identifier gate = locMod("fiery/" + name);
		Identifier gateOpen = locMod("fiery/" + name + "_open");
		Identifier gateWall = locMod("fiery/" + name + "_wall");
		Identifier gateWallOpen = locMod("fiery/" + name + "_wall_open");

		this.blockModels.blockStateOutput.accept(BlockModelGenerators.createFenceGate(block.get(),
				BlockModelGenerators.plainVariant(gateOpen),
				BlockModelGenerators.plainVariant(gate),
				BlockModelGenerators.plainVariant(gateWallOpen),
				BlockModelGenerators.plainVariant(gateWall),
				true));
		this.blockModels.registerSimpleItemModel(block.get(), gate);
	}

	public void doorExist(Supplier<? extends DoorBlock> block, String dir) {
		String name = BuiltInRegistries.BLOCK.getKey(block.get()).getPath();
		Identifier bl = locMod(String.format("%s/%s_bottom_left", dir, name));
		Identifier blo = locMod(String.format("%s/%s_bottom_left_open", dir, name));
		Identifier br = locMod(String.format("%s/%s_bottom_right", dir, name));
		Identifier bro = locMod(String.format("%s/%s_bottom_right_open", dir, name));
		Identifier tl = locMod(String.format("%s/%s_top_left", dir, name));
		Identifier tlo = locMod(String.format("%s/%s_top_left_open", dir, name));
		Identifier tr = locMod(String.format("%s/%s_top_right", dir, name));
		Identifier tro = locMod(String.format("%s/%s_top_right_open", dir, name));

		this.blockModels.blockStateOutput.accept(BlockModelGenerators.createDoor(block.get(), BlockModelGenerators.plainVariant(bl), BlockModelGenerators.plainVariant(blo), BlockModelGenerators.plainVariant(br), BlockModelGenerators.plainVariant(bro), BlockModelGenerators.plainVariant(tl), BlockModelGenerators.plainVariant(tlo), BlockModelGenerators.plainVariant(tr), BlockModelGenerators.plainVariant(tro)));
		this.blockModels.registerSimpleFlatItemModel(block.get().asItem());
	}

	public void poleTwoLayer(Supplier<? extends OrnamentPole> block, Supplier<? extends Block> fullblock, String base, String over, int alight, int olight) {
		TextureMapping mapping = new TextureMapping()
				.put(TextureSlot.ALL, new Material(locParent(base)))
				.put(BlockModelGenerator.OVERLAY, new Material(locParent(over)))
				.put(TextureSlot.PARTICLE, new Material(locParent(base)));
		Identifier whole = BlockModelGenerator.poleWhole2Layer(alight, olight).suffix("_whole").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier horizon = BlockModelGenerator.poleHorizontal2Layer(alight, olight).suffix("_horizontal").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier vertical = BlockModelGenerator.poleVertical2Layer(alight, olight).suffix("_vertical").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier corner = BlockModelGenerator.poleCorner2Layer(alight, olight).suffix("_corner").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier full = ModelLocationUtils.getModelLocation(fullblock.get());
		Identifier inventory = POLE_INVENTORY.create(block.get(), mapping, blockModels.modelOutput);

		this.blockModels.blockStateOutput.accept(poleBlock(block, BlockModelGenerators.plainVariant(whole), BlockModelGenerators.plainVariant(horizon), BlockModelGenerators.plainVariant(vertical), BlockModelGenerators.plainVariant(corner), BlockModelGenerators.plainVariant(full)));
		this.blockModels.registerSimpleItemModel(block.get(), inventory);
	}

	public void poleFiery(Supplier<? extends OrnamentPole> block, Supplier<? extends Block> fullblock) {
		String name = BuiltInRegistries.BLOCK.getKey(block.get()).getPath();
		Identifier whole = locMod("fiery/" + name + "_whole");
		Identifier horizon = locMod("fiery/" + name + "_horizontal");
		Identifier vertical = locMod("fiery/" + name + "_vertical");
		Identifier corner = locMod("fiery/" + name + "_corner");
		Identifier full = ModelLocationUtils.getModelLocation(fullblock.get());
		Identifier inventory = Identifier.fromNamespaceAndPath(DoIAmOrnamentMod.MODID, "item/" + name);

		this.blockModels.blockStateOutput.accept(this.poleBlock(block, BlockModelGenerators.plainVariant(whole), BlockModelGenerators.plainVariant(horizon), BlockModelGenerators.plainVariant(vertical), BlockModelGenerators.plainVariant(corner), BlockModelGenerators.plainVariant(full)));
		this.blockModels.registerSimpleItemModel(block.get(), inventory);
	}

	public void beamTwoLayer(Supplier<? extends OrnamentBeam> block, Supplier<? extends Block> fullblock, String base, String over, int alight, int olight) {
		TextureMapping mapping = new TextureMapping()
				.put(TextureSlot.ALL, new Material(locParent(base)))
				.put(BlockModelGenerator.OVERLAY, new Material(locParent(over)))
				.put(TextureSlot.PARTICLE, new Material(locParent(base)));
		Identifier whole = BlockModelGenerator.beamWhole2Layer(alight, olight).suffix("_whole").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier horizon = BlockModelGenerator.beamHorizontal2Layer(alight, olight).suffix("_horizontal").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier vertical = BlockModelGenerator.beamVertical2Layer(alight, olight).suffix("_vertical").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier corner = BlockModelGenerator.beamCorner2Layer(alight, olight).suffix("_corner").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier full = ModelLocationUtils.getModelLocation(fullblock.get());
		Identifier inventory = BEAM_INVENTORY.create(block.get(), mapping, blockModels.modelOutput);

		this.blockModels.blockStateOutput.accept(beamBlock(block, BlockModelGenerators.plainVariant(whole), BlockModelGenerators.plainVariant(horizon), BlockModelGenerators.plainVariant(vertical), BlockModelGenerators.plainVariant(corner), BlockModelGenerators.plainVariant(full)));
		this.blockModels.registerSimpleItemModel(block.get(), inventory);
	}

	public void beamFiery(Supplier<? extends OrnamentBeam> block, Supplier<? extends Block> fullblock) {
		String name = BuiltInRegistries.BLOCK.getKey(block.get()).getPath();
		Identifier whole = locMod("fiery/" + name + "_whole");
		Identifier horizon = locMod("fiery/" + name + "_horizontal");
		Identifier vertical = locMod("fiery/" + name + "_vertical");
		Identifier corner = locMod("fiery/" + name + "_corner");
		Identifier full = ModelLocationUtils.getModelLocation(fullblock.get());
		Identifier inventory = ModelLocationUtils.getModelLocation(block.get().asItem());

		this.blockModels.blockStateOutput.accept(beamBlock(block, BlockModelGenerators.plainVariant(whole), BlockModelGenerators.plainVariant(horizon), BlockModelGenerators.plainVariant(vertical), BlockModelGenerators.plainVariant(corner), BlockModelGenerators.plainVariant(full)));
		this.blockModels.registerSimpleItemModel(block.get(), inventory);
	}

	public void wallTwoLayer(Supplier<? extends WallBlock> block, String base, String over, int alight, int olight) {
		TextureMapping mapping = new TextureMapping()
				.put(TextureSlot.ALL, new Material(locParent(base)))
				.put(BlockModelGenerator.OVERLAY, new Material(locParent(over)))
				.put(TextureSlot.PARTICLE, new Material(locParent(base)));
		Identifier post = BlockModelGenerator.wallPost2Layer(alight, olight).suffix("_post").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier side = BlockModelGenerator.wallSide2Layer(alight, olight).suffix("_side").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier sideTall = BlockModelGenerator.wallSideTall2Layer(alight, olight).suffix("_side_tall").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier inventory = WALL_INVENTORY.create(block.get(), mapping, blockModels.modelOutput);

		this.blockModels.blockStateOutput.accept(BlockModelGenerators.createWall(block.get(), BlockModelGenerators.plainVariant(post), BlockModelGenerators.plainVariant(side), BlockModelGenerators.plainVariant(sideTall)));
		this.blockModels.registerSimpleItemModel(block.get(), inventory);
	}

	public void wallFiery(Supplier<? extends WallBlock> block) {
		String name = BuiltInRegistries.BLOCK.getKey(block.get()).getPath();
		Identifier post = locMod("fiery/" + name + "_post");
		Identifier side = locMod("fiery/" + name + "_side");
		Identifier sideTall = locMod("fiery/" + name + "_side_tall");
		Identifier inventory = ModelLocationUtils.getModelLocation(block.get().asItem());

		this.blockModels.blockStateOutput.accept(BlockModelGenerators.createWall(block.get(), BlockModelGenerators.plainVariant(post), BlockModelGenerators.plainVariant(side), BlockModelGenerators.plainVariant(sideTall)));
		this.blockModels.registerSimpleItemModel(block.get(), inventory);
	}

	public void saddleDoorExist(Supplier<? extends OrnamentSaddleDoor> block, String dir) {
		String name = BuiltInRegistries.BLOCK.getKey(block.get()).getPath();
		Identifier left = locMod(String.format("%s/%s_left", dir, name));
		Identifier leftOpen = locMod(String.format("%s/%s_left_open", dir, name));
		Identifier right = locMod(String.format("%s/%s_right", dir, name));
		Identifier rightOpen = locMod(String.format("%s/%s_right_open", dir, name));
		Identifier inventory = Identifier.fromNamespaceAndPath(DoIAmOrnamentMod.MODID, String.format("item/%s", name));

		this.blockModels.blockStateOutput.accept(saddleDoorBlock(block, BlockModelGenerators.plainVariant(left), BlockModelGenerators.plainVariant(leftOpen), BlockModelGenerators.plainVariant(right), BlockModelGenerators.plainVariant(rightOpen)));
		this.blockModels.registerSimpleItemModel(block.get(), inventory);
	}

	public void supportTwoLayer(Supplier<? extends OrnamentSupport> block, String all, String over, int alight, int olight) {
		TextureMapping mapping = new TextureMapping()
				.put(TextureSlot.ALL, new Material(locParent(all)))
				.put(BlockModelGenerator.OVERLAY, new Material(locParent(over)))
				.put(TextureSlot.PARTICLE, new Material(locParent(all)));
		Identifier base = BlockModelGenerator.supportBase2Layer(alight, olight).suffix("_base").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier baseTop = BlockModelGenerator.supportBaseTop2Layer(alight, olight).suffix("_base_top").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier vertical = BlockModelGenerator.supportV2Layer(alight, olight).suffix("_vertical").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier verticalTop = BlockModelGenerator.supportV2TopLayer(alight, olight).suffix("_vertical_top").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier horizonX = BlockModelGenerator.supportHX2Layer(alight, olight).suffix("_horizontal_x").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier horizonXTop = BlockModelGenerator.supportHXTop2Layer(alight, olight).suffix("_horizontal_x_top").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier horizonZ = BlockModelGenerator.supportHZ2Layer(alight, olight).suffix("_horizontal_z").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier horizonZTop = BlockModelGenerator.supportHZTop2Layer(alight, olight).suffix("_horizontal_z_top").build().create(block.get(), mapping, blockModels.modelOutput);
		Identifier inventory = SUPPORT_INVENTORY.create(block.get(), mapping, blockModels.modelOutput);

		this.blockModels.blockStateOutput.accept(supportBlock(block, BlockModelGenerators.plainVariant(base), BlockModelGenerators.plainVariant(baseTop), BlockModelGenerators.plainVariant(vertical), BlockModelGenerators.plainVariant(verticalTop), BlockModelGenerators.plainVariant(horizonX), BlockModelGenerators.plainVariant(horizonXTop), BlockModelGenerators.plainVariant(horizonZ), BlockModelGenerators.plainVariant(horizonZTop)));
		this.blockModels.registerSimpleItemModel(block.get(), inventory);
	}

	public void supportFiery(Supplier<? extends OrnamentSupport> block) {
		String baseName = BuiltInRegistries.BLOCK.getKey(block.get()).getPath();
		Identifier base = locMod("fiery/" + baseName + "_base");
		Identifier baseTop = locMod("fiery/" + baseName + "_base_top");
		Identifier vertical = locMod("fiery/" + baseName + "_vertical");
		Identifier verticalTop = locMod("fiery/" + baseName + "_vertical_top");
		Identifier horizonX = locMod("fiery/" + baseName + "_horizontal_x");
		Identifier horizonXTop = locMod("fiery/" + baseName + "_horizontal_x_top");
		Identifier horizonZ = locMod("fiery/" + baseName + "_horizontal_z");
		Identifier horizonZTop = locMod("fiery/" + baseName + "_horizontal_z_top");
		Identifier inventory = Identifier.fromNamespaceAndPath(DoIAmOrnamentMod.MODID, "item/" + baseName);

		this.blockModels.blockStateOutput.accept(supportBlock(block, BlockModelGenerators.plainVariant(base), BlockModelGenerators.plainVariant(baseTop), BlockModelGenerators.plainVariant(vertical), BlockModelGenerators.plainVariant(verticalTop), BlockModelGenerators.plainVariant(horizonX), BlockModelGenerators.plainVariant(horizonXTop), BlockModelGenerators.plainVariant(horizonZ), BlockModelGenerators.plainVariant(horizonZTop)));
		this.blockModels.registerSimpleItemModel(block.get(), inventory);
	}
}
