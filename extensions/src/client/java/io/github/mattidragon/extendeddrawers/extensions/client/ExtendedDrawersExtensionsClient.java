package io.github.mattidragon.extendeddrawers.extensions.client;

import io.github.mattidragon.extendeddrawers.extensions.block.ExtensionBlocks;
import io.github.mattidragon.extendeddrawers.extensions.client.renderer.EnderConnectorBlockEntityRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.WritableRegistry;

public class ExtendedDrawersExtensionsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        var berRegistry = (WritableRegistry<BlockEntityRendererProvider<?, ?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER;
        BlockEntityRenderers.register(berRegistry,ExtensionBlocks.ENDER_CONNECTOR_ENTITY, EnderConnectorBlockEntityRenderer::new);
    }
}
