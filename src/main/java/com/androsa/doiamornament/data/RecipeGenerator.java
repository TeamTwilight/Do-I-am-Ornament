package com.androsa.doiamornament.data;

import com.androsa.doiamornament.DoIAmOrnamentMod;
import com.androsa.doiamornament.ModBlocks;
import com.androsa.ornamental.data.OrnamentalRecipes;
import com.androsa.ornamental.data.provider.OrnamentalRecipeProvider;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Item;
import twilightforest.init.TFBlocks;
import twilightforest.init.TFItems;

import java.util.concurrent.CompletableFuture;

public class RecipeGenerator extends OrnamentalRecipeProvider {

    public RecipeGenerator(HolderLookup.Provider provider, RecipeOutput output) {
        super(provider, output, DoIAmOrnamentMod.MODID);
    }

    @Override
    protected void buildRecipes() {
        HolderGetter<Item> registry = this.registries.lookupOrThrow(Registries.ITEM);

        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.IRONWOOD_BLOCK.get(), TFItems.IRONWOOD_INGOT.get(), true)
                .stairs(add(ModBlocks.ironwood_stairs, false))
                .slab(add(ModBlocks.ironwood_slab, false))
                .fence(add(ModBlocks.ironwood_fence, false))
                .trapdoor(add(ModBlocks.ironwood_trapdoor, false), false)
                .fencegate(add(ModBlocks.ironwood_fence_gate, false))
                .door(add(ModBlocks.ironwood_door, false))
                .pole(add(ModBlocks.ironwood_pole, false))
                .beam(add(ModBlocks.ironwood_beam, false))
                .wall(add(ModBlocks.ironwood_wall, false))
                .saddledoor(add(ModBlocks.ironwood_saddle_door, false))
                .support(add(ModBlocks.ironwood_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.FIERY_BLOCK.get(), TFItems.FIERY_INGOT.get(), true)
                .stairs(add(ModBlocks.fiery_stairs, false))
                .slab(add(ModBlocks.fiery_slab, false))
                .fence(add(ModBlocks.fiery_fence, false))
                .trapdoor(add(ModBlocks.fiery_trapdoor, false), false)
                .fencegate(add(ModBlocks.fiery_fence_gate, false))
                .door(add(ModBlocks.fiery_door, false))
                .pole(add(ModBlocks.fiery_pole, false))
                .beam(add(ModBlocks.fiery_beam, false))
                .wall(add(ModBlocks.fiery_wall, false))
                .saddledoor(add(ModBlocks.fiery_saddle_door, false))
                .support(add(ModBlocks.fiery_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.STEELEAF_BLOCK.get(), TFItems.STEELEAF_INGOT.get(), false)
                .stairs(add(ModBlocks.steeleaf_stairs, false))
                .slab(add(ModBlocks.steeleaf_slab, false))
                .fence(add(ModBlocks.steeleaf_fence, false))
                .trapdoor(add(ModBlocks.steeleaf_trapdoor, false), false)
                .fencegate(add(ModBlocks.steeleaf_fence_gate, false))
                .door(add(ModBlocks.steeleaf_door, false))
                .pole(add(ModBlocks.steeleaf_pole, false))
                .beam(add(ModBlocks.steeleaf_beam, false))
                .wall(add(ModBlocks.steeleaf_wall, false))
                .saddledoor(add(ModBlocks.steeleaf_saddle_door, false))
                .support(add(ModBlocks.steeleaf_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.ARCTIC_FUR_BLOCK.get(), TFItems.ARCTIC_FUR.get(), false)
                .stairs(add(ModBlocks.arctic_fur_stairs, false))
                .slab(add(ModBlocks.arctic_fur_slab, false))
                .fence(add(ModBlocks.arctic_fur_fence, false))
                .trapdoor(add(ModBlocks.arctic_fur_trapdoor, false), false)
                .fencegate(add(ModBlocks.arctic_fur_fence_gate, false))
                .door(add(ModBlocks.arctic_fur_door, false))
                .pole(add(ModBlocks.arctic_fur_pole, false))
                .beam(add(ModBlocks.arctic_fur_beam, false))
                .wall(add(ModBlocks.arctic_fur_wall, false))
                .saddledoor(add(ModBlocks.arctic_fur_saddle_door, false))
                .support(add(ModBlocks.arctic_fur_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.CARMINITE_BLOCK.get(), TFItems.CARMINITE.get(), false)
                .stairs(add(ModBlocks.carminite_stairs, false))
                .slab(add(ModBlocks.carminite_slab, false))
                .fence(add(ModBlocks.carminite_fence, false))
                .trapdoor(add(ModBlocks.carminite_trapdoor, false), false)
                .fencegate(add(ModBlocks.carminite_fence_gate, false))
                .door(add(ModBlocks.carminite_door, false))
                .pole(add(ModBlocks.carminite_pole, false))
                .beam(add(ModBlocks.carminite_beam, false))
                .wall(add(ModBlocks.carminite_wall, false))
                .saddledoor(add(ModBlocks.carminite_saddle_door, false))
                .support(add(ModBlocks.carminite_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.TWILIGHT_OAK_LOG.get(), ModBlocks.twilight_oak_log_slab.get(), false)
                .stairs(add(ModBlocks.twilight_oak_log_stairs, false))
                .slab(add(ModBlocks.twilight_oak_log_slab, false))
                .fence(add(ModBlocks.twilight_oak_log_fence, false))
                .trapdoor(add(ModBlocks.twilight_oak_log_trapdoor, false), false)
                .fencegate(add(ModBlocks.twilight_oak_log_fence_gate, false))
                .door(add(ModBlocks.twilight_oak_log_door, false))
                .pole(add(ModBlocks.twilight_oak_log_pole, false))
                .beam(add(ModBlocks.twilight_oak_log_beam, false))
                .wall(add(ModBlocks.twilight_oak_log_wall, false))
                .saddledoor(add(ModBlocks.twilight_oak_log_saddle_door, false))
                .support(add(ModBlocks.twilight_oak_log_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.CANOPY_LOG.get(), ModBlocks.canopy_log_slab.get(), false)
                .stairs(add(ModBlocks.canopy_log_stairs, false))
                .slab(add(ModBlocks.canopy_log_slab, false))
                .fence(add(ModBlocks.canopy_log_fence, false))
                .trapdoor(add(ModBlocks.canopy_log_trapdoor, false), false)
                .fencegate(add(ModBlocks.canopy_log_fence_gate, false))
                .door(add(ModBlocks.canopy_log_door, false))
                .pole(add(ModBlocks.canopy_log_pole, false))
                .beam(add(ModBlocks.canopy_log_beam, false))
                .wall(add(ModBlocks.canopy_log_wall, false))
                .saddledoor(add(ModBlocks.canopy_log_saddle_door, false))
                .support(add(ModBlocks.canopy_log_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.MANGROVE_LOG.get(), ModBlocks.mangrove_log_slab.get(), false)
                .stairs(add(ModBlocks.mangrove_log_stairs, false))
                .slab(add(ModBlocks.mangrove_log_slab, false))
                .fence(add(ModBlocks.mangrove_log_fence, false))
                .trapdoor(add(ModBlocks.mangrove_log_trapdoor, false), false)
                .fencegate(add(ModBlocks.mangrove_log_fence_gate, false))
                .door(add(ModBlocks.mangrove_log_door, false))
                .pole(add(ModBlocks.mangrove_log_pole, false))
                .beam(add(ModBlocks.mangrove_log_beam, false))
                .wall(add(ModBlocks.mangrove_log_wall, false))
                .saddledoor(add(ModBlocks.mangrove_log_saddle_door, false))
                .support(add(ModBlocks.mangrove_log_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.DARK_LOG.get(), ModBlocks.dark_oak_log_slab.get(), false)
                .stairs(add(ModBlocks.dark_oak_log_stairs, false))
                .slab(add(ModBlocks.dark_oak_log_slab, false))
                .fence(add(ModBlocks.dark_oak_log_fence, false))
                .trapdoor(add(ModBlocks.dark_oak_log_trapdoor, false), false)
                .fencegate(add(ModBlocks.dark_oak_log_fence_gate, false))
                .door(add(ModBlocks.dark_oak_log_door, false))
                .pole(add(ModBlocks.dark_oak_log_pole, false))
                .beam(add(ModBlocks.dark_oak_log_beam, false))
                .wall(add(ModBlocks.dark_oak_log_wall, false))
                .saddledoor(add(ModBlocks.dark_oak_log_saddle_door, false))
                .support(add(ModBlocks.dark_oak_log_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.TIME_LOG.get(), ModBlocks.time_log_slab.get(), false)
                .stairs(add(ModBlocks.time_log_stairs, false))
                .slab(add(ModBlocks.time_log_slab, false))
                .fence(add(ModBlocks.time_log_fence, false))
                .trapdoor(add(ModBlocks.time_log_trapdoor, false), false)
                .fencegate(add(ModBlocks.time_log_fence_gate, false))
                .door(add(ModBlocks.time_log_door, false))
                .pole(add(ModBlocks.time_log_pole, false))
                .beam(add(ModBlocks.time_log_beam, false))
                .wall(add(ModBlocks.time_log_wall, false))
                .saddledoor(add(ModBlocks.time_log_saddle_door, false))
                .support(add(ModBlocks.time_log_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.TRANSFORMATION_LOG.get(), ModBlocks.transformation_log_slab.get(), false)
                .stairs(add(ModBlocks.transformation_log_stairs, false))
                .slab(add(ModBlocks.transformation_log_slab, false))
                .fence(add(ModBlocks.transformation_log_fence, false))
                .trapdoor(add(ModBlocks.transformation_log_trapdoor, false), false)
                .fencegate(add(ModBlocks.transformation_log_fence_gate, false))
                .door(add(ModBlocks.transformation_log_door, false))
                .pole(add(ModBlocks.transformation_log_pole, false))
                .beam(add(ModBlocks.transformation_log_beam, false))
                .wall(add(ModBlocks.transformation_log_wall, false))
                .saddledoor(add(ModBlocks.transformation_log_saddle_door, false))
                .support(add(ModBlocks.transformation_log_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.MINING_LOG.get(), ModBlocks.mining_log_slab.get(), false)
                .stairs(add(ModBlocks.mining_log_stairs, false))
                .slab(add(ModBlocks.mining_log_slab, false))
                .fence(add(ModBlocks.mining_log_fence, false))
                .trapdoor(add(ModBlocks.mining_log_trapdoor, false), false)
                .fencegate(add(ModBlocks.mining_log_fence_gate, false))
                .door(add(ModBlocks.mining_log_door, false))
                .pole(add(ModBlocks.mining_log_pole, false))
                .beam(add(ModBlocks.mining_log_beam, false))
                .wall(add(ModBlocks.mining_log_wall, false))
                .saddledoor(add(ModBlocks.mining_log_saddle_door, false))
                .support(add(ModBlocks.mining_log_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.SORTING_LOG.get(), ModBlocks.sorting_log_slab.get(), false)
                .stairs(add(ModBlocks.sorting_log_stairs, false))
                .slab(add(ModBlocks.sorting_log_slab, false))
                .fence(add(ModBlocks.sorting_log_fence, false))
                .trapdoor(add(ModBlocks.sorting_log_trapdoor, false), false)
                .fencegate(add(ModBlocks.sorting_log_fence_gate, false))
                .door(add(ModBlocks.sorting_log_door, false))
                .pole(add(ModBlocks.sorting_log_pole, false))
                .beam(add(ModBlocks.sorting_log_beam, false))
                .wall(add(ModBlocks.sorting_log_wall, false))
                .saddledoor(add(ModBlocks.sorting_log_saddle_door, false))
                .support(add(ModBlocks.sorting_log_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.TWILIGHT_OAK_PLANKS.get(), TFBlocks.TWILIGHT_OAK_SLAB.get(), false)
                .slab(add(TFBlocks.TWILIGHT_OAK_SLAB, false))
                .trapdoor(add(TFBlocks.TWILIGHT_OAK_TRAPDOOR, false), false)
                .door(add(TFBlocks.TWILIGHT_OAK_DOOR, false))
                .pole(add(ModBlocks.twilight_oak_plank_pole, false))
                .beam(add(ModBlocks.twilight_oak_plank_beam, false))
                .wall(add(ModBlocks.twilight_oak_plank_wall, false))
                .saddledoor(add(ModBlocks.twilight_oak_plank_saddle_door, false))
                .support(add(ModBlocks.twilight_oak_plank_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.CANOPY_PLANKS.get(), TFBlocks.CANOPY_SLAB.get(), false)
                .slab(add(TFBlocks.CANOPY_SLAB, false))
                .trapdoor(add(TFBlocks.CANOPY_TRAPDOOR, false), false)
                .door(add(TFBlocks.CANOPY_DOOR, false))
                .pole(add(ModBlocks.canopy_plank_pole, false))
                .beam(add(ModBlocks.canopy_plank_beam, false))
                .wall(add(ModBlocks.canopy_plank_wall, false))
                .saddledoor(add(ModBlocks.canopy_plank_saddle_door, false))
                .support(add(ModBlocks.canopy_plank_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.MANGROVE_PLANKS.get(), TFBlocks.MANGROVE_SLAB.get(), false)
                .slab(add(TFBlocks.MANGROVE_SLAB, false))
                .trapdoor(add(TFBlocks.MANGROVE_TRAPDOOR, false), false)
                .door(add(TFBlocks.MANGROVE_DOOR, false))
                .pole(add(ModBlocks.mangrove_plank_pole, false))
                .beam(add(ModBlocks.mangrove_plank_beam, false))
                .wall(add(ModBlocks.mangrove_plank_wall, false))
                .saddledoor(add(ModBlocks.mangrove_plank_saddle_door, false))
                .support(add(ModBlocks.mangrove_plank_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.DARK_PLANKS.get(), TFBlocks.DARK_SLAB.get(), false)
                .slab(add(TFBlocks.DARK_SLAB, false))
                .trapdoor(add(TFBlocks.DARK_TRAPDOOR, false), false)
                .door(add(TFBlocks.DARK_DOOR, false))
                .pole(add(ModBlocks.dark_oak_plank_pole, false))
                .beam(add(ModBlocks.dark_oak_plank_beam, false))
                .wall(add(ModBlocks.dark_oak_plank_wall, false))
                .saddledoor(add(ModBlocks.dark_oak_plank_saddle_door, false))
                .support(add(ModBlocks.dark_oak_plank_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.TIME_PLANKS.get(), TFBlocks.TIME_SLAB.get(), false)
                .slab(add(TFBlocks.TIME_SLAB, false))
                .trapdoor(add(TFBlocks.TIME_TRAPDOOR, false), false)
                .door(add(TFBlocks.TIME_DOOR, false))
                .pole(add(ModBlocks.time_plank_pole, false))
                .beam(add(ModBlocks.time_plank_beam, false))
                .wall(add(ModBlocks.time_plank_wall, false))
                .saddledoor(add(ModBlocks.time_plank_saddle_door, false))
                .support(add(ModBlocks.time_plank_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.TRANSFORMATION_PLANKS.get(), TFBlocks.TRANSFORMATION_SLAB.get(), false)
                .slab(add(TFBlocks.TRANSFORMATION_SLAB, false))
                .trapdoor(add(TFBlocks.TRANSFORMATION_TRAPDOOR, false), false)
                .door(add(TFBlocks.TRANSFORMATION_DOOR, false))
                .pole(add(ModBlocks.transformation_plank_pole, false))
                .beam(add(ModBlocks.transformation_plank_beam, false))
                .wall(add(ModBlocks.transformation_plank_wall, false))
                .saddledoor(add(ModBlocks.transformation_plank_saddle_door, false))
                .support(add(ModBlocks.transformation_plank_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.MINING_PLANKS.get(), TFBlocks.MINING_SLAB.get(), false)
                .slab(add(TFBlocks.MINING_SLAB, false))
                .trapdoor(add(TFBlocks.MINING_TRAPDOOR, false), false)
                .door(add(TFBlocks.MINING_DOOR, false))
                .pole(add(ModBlocks.mining_plank_pole, false))
                .beam(add(ModBlocks.mining_plank_beam, false))
                .wall(add(ModBlocks.mining_plank_wall, false))
                .saddledoor(add(ModBlocks.mining_plank_saddle_door, false))
                .support(add(ModBlocks.mining_plank_support, false))
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(TFBlocks.SORTING_PLANKS.get(), TFBlocks.SORTING_SLAB.get(), false)
                .slab(add(TFBlocks.SORTING_SLAB, false))
                .trapdoor(add(TFBlocks.SORTING_TRAPDOOR, false), false)
                .door(add(TFBlocks.SORTING_DOOR, false))
                .pole(add(ModBlocks.sorting_plank_pole, false))
                .beam(add(ModBlocks.sorting_plank_beam, false))
                .wall(add(ModBlocks.sorting_plank_wall, false))
                .saddledoor(add(ModBlocks.sorting_plank_saddle_door, false))
                .support(add(ModBlocks.sorting_plank_support, false))
                .build());
    }

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
            super(output, provider);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput output) {
            return new RecipeGenerator(provider, output);
        }

        @Override
        public String getName() {
            return "Do I am Ornament Recipes";
        }
    }
}
