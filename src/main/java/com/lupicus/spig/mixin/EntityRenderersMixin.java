package com.lupicus.spig.mixin;

import com.lupicus.spig.renderer.entity.CaveSpiderPigRenderer;
import com.lupicus.spig.renderer.entity.SpiderPigRenderer;

import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.HashMap;
import java.util.Map;

@Mixin(EntityRenderers.class)
public class EntityRenderersMixin {

    @Inject(
            method = "createEntityRenderers",
            at = @At("RETURN"),
            cancellable = true
    )
    private static void replaceSpiderRenderers(
            EntityRendererProvider.Context context,
            CallbackInfoReturnable<
                    Map<EntityType<?>, EntityRenderer<?, ?>>
                    > cir
    ) {
        Map<EntityType<?>, EntityRenderer<?, ?>> renderers =
                new HashMap<>(cir.getReturnValue());

        renderers.put(
                EntityTypes.SPIDER,
                new SpiderPigRenderer(context)
        );

        renderers.put(
                EntityTypes.CAVE_SPIDER,
                new CaveSpiderPigRenderer(context)
        );

        cir.setReturnValue(Map.copyOf(renderers));
    }
}