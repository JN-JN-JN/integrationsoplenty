package dev.mariany.integrationsoplenty.datagen.farmersdelight;

import dev.mariany.integrationsoplenty.block.BOPWood;
import dev.mariany.integrationsoplenty.block.type.farmersdelight.Cabinets;
import dev.mariany.integrationsoplenty.datagen.ModuleRecipeProvider;
import dev.mariany.integrationsoplenty.module.Modules;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.block.Block;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.RecipeProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class FarmersDelightRecipeProvider extends ModuleRecipeProvider {
    public FarmersDelightRecipeProvider(
            FabricDataOutput output,
            CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture
    ) {
        super(Modules.FARMERS_DELIGHT, output, registriesFuture);
    }

    @Override
    protected void generateRecipes(RecipeExporter exporter) {
        Cabinets.BLOCK_SET.forEach((block, wood) -> {
            Block trapdoor = wood.getTrapdoor();

            ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, block)
                    .group("fd_cabinet")
                    .input('S', wood.getSlab())
                    .input('T', trapdoor)
                    .pattern("SSS")
                    .pattern("T T")
                    .pattern("SSS")
                    .criterion(
                            RecipeProvider.hasItem(trapdoor),
                            RecipeProvider.conditionsFromItem(trapdoor)
                    )
                    .offerTo(exporter);
        });
    }
}
