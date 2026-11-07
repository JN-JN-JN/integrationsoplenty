package dev.mariany.integrationsoplenty.datagen;

import dev.mariany.integrationsoplenty.module.Module;
import dev.mariany.integrationsoplenty.resource.conditions.conditions.ModuleResourceCondition;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public abstract class MissingModuleRecipeProvider extends FabricRecipeProvider {
    private final Module module;

    public MissingModuleRecipeProvider(
            Module module,
            FabricDataOutput output,
            CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture
    ) {
        super(output, registriesFuture);
        this.module = module;
    }

    protected abstract void generateRecipes(RecipeExporter exporter);

    @Override
    public final void generate(RecipeExporter exporter) {
        this.generateRecipes(
                this.withConditions(exporter, ResourceConditions.not(new ModuleResourceCondition(this.module)))
        );
    }
}
