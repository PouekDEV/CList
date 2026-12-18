package one.pouekdev.coordinatelist;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.rendertype.LayeringTransform;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

import java.util.Optional;
import java.util.function.Function;

public class CListRenderLayers {
    private static final RenderPipeline POSITION_TEX_COLOR_PIPELINE = RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
                    .withLocation("pipeline/position_tex_color")
                    .withVertexShader("core/position_tex_color")
                    .withFragmentShader("core/position_tex_color")
                    .withBindGroupLayout(BindGroupLayouts.PROJECTION)
                    .withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
                    .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
                    .withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
                    .withPrimitiveTopology(PrimitiveTopology.QUADS)
                    .withCull(false)
                    .withColorTargetState(new ColorTargetState(Optional.empty(), ColorTargetState.WRITE_ALL))
                    .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, true))
                    .build();

    public static final Function<Identifier, RenderType> POSITION_TEX_COLOR = Util.memoize(
            texture -> RenderType.create(
                    "coordinatelist:pos_text_color",
                    RenderSetup.nonOitBuilder(POSITION_TEX_COLOR_PIPELINE)
                            .setLayeringTransform(LayeringTransform.NO_LAYERING)
                            .withTexture("Sampler0", texture)
                            .createRenderSetup()
            )
    );
}
