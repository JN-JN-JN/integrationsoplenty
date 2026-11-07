package dev.mariany.integrationsoplenty.datagen.beehive;

import dev.mariany.integrationsoplenty.block.BOPWood;
import dev.mariany.integrationsoplenty.block.type.Beehives;
import dev.mariany.integrationsoplenty.datagen.ModuleRecipeProvider;
import dev.mariany.integrationsoplenty.module.Modules;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.RecipeProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class BeehivesRecipeProvider extends ModuleRecipeProvider {
    public BeehivesRecipeProvider(
            FabricDataOutput output,
            CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture
    ) {
        super(Modules.BEEHIVES, output, registriesFuture);
    }

    @Override
    protected void generateRecipes(RecipeExporter exporter) {
        Beehives.BLOCK_SET.forEach((block, wood) ->
                ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, block)
                        .input('P', wood.getPlank())
                        .input('H', Items.HONEYCOMB)
                        .pattern("PPP")
                        .pattern("HHH")
                        .pattern("PPP")
                        .criterion(
                                RecipeProvider.hasItem(Items.HONEYCOMB),
                                RecipeProvider.conditionsFromItem(Items.HONEYCOMB)
                        )
                        .offerTo(exporter)
        );
    }
}
