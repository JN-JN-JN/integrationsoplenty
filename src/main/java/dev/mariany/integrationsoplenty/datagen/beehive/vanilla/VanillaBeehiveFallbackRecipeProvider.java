package dev.mariany.integrationsoplenty.datagen.beehive.vanilla;

import dev.mariany.integrationsoplenty.datagen.MissingModuleRecipeProvider;
import dev.mariany.integrationsoplenty.module.Modules;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.block.Blocks;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.RecipeProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Identifier;

import java.util.concurrent.CompletableFuture;

public class VanillaBeehiveFallbackRecipeProvider extends MissingModuleRecipeProvider {
    public VanillaBeehiveFallbackRecipeProvider(
            FabricDataOutput output,
            CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture
    ) {
        super(Modules.BEEHIVES, output, registriesFuture);
    }

    @Override
    protected void generateRecipes(RecipeExporter exporter) {
        Item honeyComb = Items.HONEYCOMB;

        ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, Blocks.BEEHIVE)
                .input('P', ItemTags.PLANKS)
                .input('H', honeyComb)
                .pattern("PPP")
                .pattern("HHH")
                .pattern("PPP")
                .criterion(
                        RecipeProvider.hasItem(honeyComb),
                        RecipeProvider.conditionsFromItem(honeyComb)
                )
                .offerTo(exporter, "beehive_fallback");
    }

    @Override
    protected Identifier getRecipeIdentifier(Identifier identifier) {
        return Identifier.ofVanilla(identifier.getPath());
    }

    @Override
    public String getName() {
        return "Integrations O' Plenty Beehive Recipe Fallback";
    }
}
