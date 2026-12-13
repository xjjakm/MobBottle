package firis.mobbottle.client;

import firis.mobbottle.MobBottle;
import firis.mobbottle.client.renderer.MobBottleBlockEntityRenderer;
import firis.mobbottle.client.renderer.MobBottleBlockEntitySpecialModelRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.Identifier;

public class MobBottleClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        //ブロック描画系登録
        @SuppressWarnings("unchecked")
        WritableRegistry<BlockEntityRendererProvider<?, ?>> rendererRegistry =
                (WritableRegistry<BlockEntityRendererProvider<?, ?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER;
        BlockEntityRenderers.register(
                rendererRegistry,
                MobBottle.FirisBlockEntityType.BLOCK_ENTITY_TYPE,
                MobBottleBlockEntityRenderer::new);

        //アイテム描画イベント登録
        Registry.register(
                BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE,
                Identifier.fromNamespaceAndPath(MobBottle.MODID, "mobbottle_special"),
                MobBottleBlockEntitySpecialModelRenderer.Unbaked.MAP_CODEC);
    }
}
