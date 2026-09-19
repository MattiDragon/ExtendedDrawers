package io.github.mattidragon.extendeddrawers.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import io.github.mattidragon.extendeddrawers.compacting.ModResourceReloaders;
import net.minecraft.server.ReloadableServerResources;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Mixin(ReloadableServerResources.class)
public class ReloadableServerResourcesMixin {
    @ModifyArg(
            method = "lambda$loadResources$2",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/server/packs/resources/SimpleReloadInstance;create(Lnet/minecraft/server/packs/resources/ResourceManager;Ljava/util/List;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Ljava/util/concurrent/CompletableFuture;Z)Lnet/minecraft/server/packs/resources/ReloadInstance;"
            )
    )
    private static List<PreparableReloadListener> onSetupDataReloaders(
            List<PreparableReloadListener> reloaders,
            @Local(name = "result") ReloadableServerResources result
    ) {
        var list = new ArrayList<>(reloaders);
        list.addFirst(
                new ResourceManagerReloadListener() {
                    @Override
                    public void prepareSharedState(SharedState currentReload) {
                        currentReload.set(ModResourceReloaders.SERVER_RESOURCES_STATE_KEY, result);
                    }

                    @Override
                    public void onResourceManagerReload(ResourceManager resourceManager) {

                    }
                }
        );
        return Collections.unmodifiableList(list);
    }
}
