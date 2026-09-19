package io.github.mattidragon.extendeddrawers.compacting;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import net.fabricmc.fabric.api.resource.v1.reloader.SimpleReloadListener;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CompressionOverrideLoader extends SimpleReloadListener<Map<Identifier, CompressionLadder>> {
    public static final StateKey<List<CompressionLadder>> STATE_KEY = new StateKey<>();
    private static final FileToIdConverter FILE_TO_ID_CONVERTER = FileToIdConverter.json("extended_drawers/compression_overrides");

    private final DynamicOps<JsonElement> ops;

    public CompressionOverrideLoader(HolderLookup.Provider provider) {
        ops = provider.createSerializationContext(JsonOps.INSTANCE);
    }

    @Override
    protected Map<Identifier, CompressionLadder> prepare(SharedState state) {
        Map<Identifier, CompressionLadder> result = new HashMap<>();
        FILE_TO_ID_CONVERTER.listMatchingResources(state.resourceManager()).forEach((file, resource) -> {
            try {
                var decoded = CompressionLadder.CODEC.decode(this.ops, JsonParser.parseString(resource.readAllAsString()));
                result.put(FILE_TO_ID_CONVERTER.fileToId(file), decoded.getOrThrow().getFirst());
            } catch (Exception exception) {
                throw new IllegalStateException("Failed to load compression override " + file, exception);
            }
        });
        return result;
    }

    @Override
    protected void apply(Map<Identifier, CompressionLadder> prepared, SharedState state) {
        state.set(STATE_KEY, List.copyOf(prepared.values()));
    }
}
