package net.penumbra.enderscape.registry.renderer;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.*;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.RenderPassLayouts;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.penumbra.enderscape.Enderscape;


public class EnderscapeRenderPipelines {

    public static final RenderPipeline IMPROVED_LIGHTMAP = RenderPipelines.precompiled(
            RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
                    .withLocation(Enderscape.id("pipeline/improved_lightmap"))
                    .withVertexShader("core/screentriangle")
                    .withFragmentShader(Enderscape.id("enderscape/improved_lightmap"))
                    .withBindGroupLayout(BindGroupLayouts.LIGHTMAP_INFO)
                    .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
                    .withColorTargetState(ColorTargetState.DEFAULT)
                    .build(),
            RenderPassLayouts.COLOR_ONLY
    );

    public static final RenderPipeline MIDNIGHT_LIGHTMAP = RenderPipelines.precompiled(
            RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
                    .withLocation(Enderscape.id("pipeline/midnight_lightmap"))
                    .withVertexShader("core/screentriangle")
                    .withFragmentShader(Enderscape.id("enderscape/midnight_lightmap"))
                    .withBindGroupLayout(BindGroupLayouts.LIGHTMAP_INFO)
                    .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
                    .withColorTargetState(ColorTargetState.DEFAULT)
                    .build(),
            RenderPassLayouts.COLOR_ONLY
    );

    public static final GuiPipeline ALPHA_BASED_OVERLAY = GuiPipeline.of(() -> RenderPipelines.dynamicPipeline(null, "enderscape/alpha_based_overlay", _ ->
            RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
                    .withBindGroupLayout(BindGroupLayouts.PROJECTION)
                    .withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
                    .withVertexShader("core/position_tex_color")
                    .withFragmentShader("core/position_tex_color")
                    .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
                    .withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
                    .withPrimitiveTopology(PrimitiveTopology.QUADS)
                    .withLocation(Enderscape.id("pipeline/alpha_based_overlay"))
                    .withColorTargetState(new ColorTargetState(new BlendFunction(BlendFactor.SRC_ALPHA, BlendFactor.ONE_MINUS_CONSTANT_ALPHA)))
                    .build()
    ));
    public static final RenderPipeline NEBULAE_PIPELINE = RenderPipelines.precompiled(
            RenderPipeline.builder()
                    .withLocation(Enderscape.id("pipeline/nebulae"))
                    .withVertexShader("core/position_tex")
                    .withFragmentShader("core/position_tex")
                    .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
                    .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
                    .withBindGroupLayout(BindGroupLayouts.PROJECTION)
                    .withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
                    .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
                    .withVertexBinding(0, DefaultVertexFormat.POSITION_TEX)
                    .withPrimitiveTopology(PrimitiveTopology.QUADS)
                    .build(), RenderPassLayouts.COLOR_ONLY
    );
}
