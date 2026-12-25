package com.oplus.effectengine.blur;

import android.graphics.Color;
import android.util.Log;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.oplus.glcomponent.gl.data.PixelFormat;
import com.oplus.glcomponent.gl.framebuffer.FrameBuffer;
import com.oplus.glcomponent.gl.objects.Rect;
import com.oplus.glcomponent.gl.program.ShaderProgram;
import com.oplus.glcomponent.gl.texture.Texture;
import com.oplus.glcomponent.utils.Debugger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusGaussianBlurRendererImpl implements OplusGaussianBlurRenderer {
    public static final Companion Companion = new Companion(null);
    private static final float NUMBER_3 = 3.0f;
    private static final String TAG = "OplusGaussianBlur";
    private FrameBuffer bigFbo;
    private int blendMode;
    private ShaderProgram blurProgram;
    private ShaderProgram displayProgram;
    private float ditherMax;
    private float ditherMin;
    private boolean enableZoomOptimization;
    private int height;
    private int offsetX;
    private int offsetY;
    private Texture originTexture;
    private boolean prepared;
    private int radius;
    private Rect rect;
    private FrameBuffer smallFbo;
    private float sumWeight;
    private int width;
    private float mirroredScale = 1.0f;
    private Color blendColor1 = Color.valueOf(0);
    private Color blendColor2 = Color.valueOf(0);
    private float brightness = 1.0f;

    private final float calculateBlurSumWeight() {
        int i = this.radius;
        float f = 0.0f;
        if (i < 1) {
            return 0.0f;
        }
        float f2 = i / 3.0f;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                double d = f2;
                float fExp = (float) (Math.exp((-(i2 * i2)) / ((2.0d * d) * d)) * (1.0d / Math.sqrt((6.283185307179586d * d) * d)));
                f += fExp;
                if (i2 != 0) {
                    f += fExp;
                }
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        return f;
    }

    private final void drawTexture(ShaderProgram shaderProgram, Texture texture, FrameBuffer frameBuffer, Boolean bool) {
        FrameBuffer frameBuffer2;
        shaderProgram.begin();
        shaderProgram.setUniformi(BlurConstantsKt.UNIFORM_TEXTURE_COORDINATE, 0);
        shaderProgram.setUniformi(BlurConstantsKt.UNIFORM_TEXTURE_BLUR_RADIUS, this.radius);
        shaderProgram.setUniformf(BlurConstantsKt.UNIFORM_TEXTURE_BLUR_SUM_WEIGHT, this.sumWeight);
        shaderProgram.setUniformi(BlurConstantsKt.UNIFORM_TEXTURE_REVERT_Y, 0);
        shaderProgram.setUniformf(BlurConstantsKt.UNIFORM_TEXTURE_RESOLUTION, this.width, this.height);
        shaderProgram.setUniformf(BlurConstantsKt.UNIFORM_TEXTURE_BRIGHTNESS, this.brightness);
        shaderProgram.setUniformf(BlurConstantsKt.UNIFORM_TEXTURE_DITHER_RANGE, this.ditherMin, this.ditherMax);
        shaderProgram.setUniformf(BlurConstantsKt.UNIFORM_TEXTURE_MIRRORED_SCALE, this.mirroredScale);
        shaderProgram.setUniformi(BlurConstantsKt.UNIFORM_TEXTURE_BLEND_MODE, this.blendMode);
        Color color = this.blendColor1;
        shaderProgram.setUniformf(BlurConstantsKt.UNIFORM_TEXTURE_BLEND_COLOR_1, color.red(), color.green(), color.blue(), color.alpha());
        Color color2 = this.blendColor2;
        shaderProgram.setUniformf(BlurConstantsKt.UNIFORM_TEXTURE_BLEND_COLOR_2, color2.red(), color2.green(), color2.blue(), color2.alpha());
        if (this.blendMode != 0) {
            Debugger.INSTANCE.d(TAG, "render: blendMode=" + this.blendMode + ", \n blendColor1=(" + this.blendColor1.alpha() + ", " + this.blendColor1.red() + ", " + this.blendColor1.green() + ", " + this.blendColor1.blue() + "),\n blendColor2=(" + this.blendColor2.alpha() + ", " + this.blendColor2.red() + ", " + this.blendColor2.green() + ", " + this.blendColor2.blue() + ')');
        }
        if (frameBuffer != null) {
            frameBuffer.begin();
            texture.bind();
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                if (this.smallFbo != null) {
                    shaderProgram.setUniformf(BlurConstantsKt.UNIFORM_TEXTURE_BLUR_OFFSET, 0.0f, this.offsetY / r3.getHeight());
                }
            } else if (Intrinsics.areEqual(bool, Boolean.FALSE) && (frameBuffer2 = this.smallFbo) != null) {
                shaderProgram.setUniformf(BlurConstantsKt.UNIFORM_TEXTURE_BLUR_OFFSET, this.offsetX / frameBuffer2.getWidth(), 0.0f);
            }
            Rect rect = this.rect;
            (rect != null ? rect : null).draw();
            frameBuffer.end(0, 0, frameBuffer.getWidth(), frameBuffer.getHeight());
        } else {
            texture.bind();
            Rect rect2 = this.rect;
            (rect2 != null ? rect2 : null).draw();
        }
        shaderProgram.end();
    }

    @Override // com.oplus.effectengine.EffectRenderer
    public boolean isPrepared() {
        return this.prepared;
    }

    @Override // com.oplus.effectengine.EffectRenderer
    public void onSizeChange(int i, int i2) {
        this.width = i;
        this.height = i2;
        FrameBuffer frameBuffer = this.smallFbo;
        if (frameBuffer != null) {
            frameBuffer.dispose();
        }
        PixelFormat.Companion companion = PixelFormat.Companion;
        PixelFormat rgba_8888 = companion.getRGBA_8888();
        boolean z = this.enableZoomOptimization;
        this.smallFbo = new FrameBuffer(rgba_8888, z ? i >> 1 : i, z ? i2 >> 1 : i2, false, false, 16, null);
        FrameBuffer frameBuffer2 = this.bigFbo;
        if (frameBuffer2 != null) {
            frameBuffer2.dispose();
        }
        this.bigFbo = new FrameBuffer(companion.getRGBA_8888(), i, i2, false, false, 16, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    @Override // com.oplus.effectengine.EffectRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean prepare(int r10) {
        /*
            r9 = this;
            com.oplus.glcomponent.gl.program.ShaderProgram r10 = new com.oplus.glcomponent.gl.program.ShaderProgram
            java.lang.String r0 = "gaussian_blur_vertex_shader.glsl"
            java.lang.String r1 = "gaussian_blur_fragment_shader.glsl"
            r10.<init>(r0, r1)
            r9.blurProgram = r10
            com.oplus.glcomponent.gl.program.ShaderProgram r10 = new com.oplus.glcomponent.gl.program.ShaderProgram
            java.lang.String r0 = "display_vertex_shader.glsl"
            java.lang.String r1 = "display_fragment_shader.glsl"
            r10.<init>(r0, r1)
            r9.displayProgram = r10
            com.oplus.glcomponent.gl.program.ShaderProgram r10 = r9.blurProgram
            r0 = 0
            if (r10 != 0) goto L1c
            r10 = r0
        L1c:
            int r10 = r10.getProgram()
            r1 = -1
            if (r10 == r1) goto L30
            com.oplus.glcomponent.gl.program.ShaderProgram r10 = r9.displayProgram
            if (r10 != 0) goto L28
            r10 = r0
        L28:
            int r10 = r10.getProgram()
            if (r10 == r1) goto L30
            r10 = 1
            goto L31
        L30:
            r10 = 0
        L31:
            r9.prepared = r10
            if (r10 == 0) goto L60
            com.oplus.glcomponent.gl.objects.Rect r1 = new com.oplus.glcomponent.gl.objects.Rect
            r7 = 25
            r8 = 0
            r2 = 0
            r3 = 1073741824(0x40000000, float:2.0)
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 0
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r9.rect = r1
            com.oplus.glcomponent.gl.program.ShaderProgram r10 = r9.blurProgram
            if (r10 != 0) goto L4b
            r10 = r0
        L4b:
            java.lang.String r2 = "a_position"
            int r10 = r10.getAttributeLocation(r2)
            com.oplus.glcomponent.gl.program.ShaderProgram r2 = r9.blurProgram
            if (r2 != 0) goto L56
            goto L57
        L56:
            r0 = r2
        L57:
            java.lang.String r2 = "a_texCoord"
            int r0 = r0.getAttributeLocation(r2)
            r1.bindAttribute(r10, r0)
        L60:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "init blur render: "
            r10.<init>(r0)
            boolean r0 = r9.prepared
            java.lang.String r1 = "OplusGaussianBlur"
            androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0.m(r1, r10, r0)
            boolean r9 = r9.prepared
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.effectengine.blur.OplusGaussianBlurRendererImpl.prepare(int):boolean");
    }

    @Override // com.oplus.effectengine.EffectRenderer
    public void release() {
        Rect rect = this.rect;
        if (rect == null) {
            rect = null;
        }
        rect.dispose();
        FrameBuffer frameBuffer = this.smallFbo;
        if (frameBuffer != null) {
            frameBuffer.dispose();
        }
        FrameBuffer frameBuffer2 = this.bigFbo;
        if (frameBuffer2 != null) {
            frameBuffer2.dispose();
        }
        ShaderProgram shaderProgram = this.blurProgram;
        if (shaderProgram == null) {
            shaderProgram = null;
        }
        shaderProgram.dispose();
        ShaderProgram shaderProgram2 = this.displayProgram;
        (shaderProgram2 != null ? shaderProgram2 : null).dispose();
        this.prepared = false;
    }

    @Override // com.oplus.effectengine.EffectRenderer
    public void render(boolean z) {
        Texture colorBufferTexture;
        FrameBuffer frameBuffer;
        if (this.prepared) {
            boolean z2 = this.radius > 0 && this.width > 0 && this.height > 0;
            ShaderProgram shaderProgram = this.blurProgram;
            if (shaderProgram == null) {
                shaderProgram = null;
            }
            if (!z2 || this.smallFbo == null || this.bigFbo == null) {
                shaderProgram = null;
            }
            if (shaderProgram != null) {
                Texture texture = this.originTexture;
                if (texture == null) {
                    texture = null;
                }
                drawTexture(shaderProgram, texture, this.smallFbo, Boolean.TRUE);
                FrameBuffer frameBuffer2 = this.smallFbo;
                frameBuffer2.getClass();
                drawTexture(shaderProgram, frameBuffer2.getColorBufferTexture(), this.bigFbo, Boolean.FALSE);
            }
            if (!z2 || (frameBuffer = this.bigFbo) == null) {
                colorBufferTexture = this.originTexture;
                if (colorBufferTexture == null) {
                    colorBufferTexture = null;
                }
            } else {
                frameBuffer.getClass();
                colorBufferTexture = frameBuffer.getColorBufferTexture();
            }
            Texture.TextureWrap textureWrap = Texture.TextureWrap.MirroredRepeat;
            colorBufferTexture.setWrap(textureWrap, textureWrap);
            ShaderProgram shaderProgram2 = this.displayProgram;
            if (shaderProgram2 == null) {
                shaderProgram2 = null;
            }
            drawTexture(shaderProgram2, colorBufferTexture, null, Boolean.FALSE);
        }
    }

    @Override // com.oplus.effectengine.EffectRenderer
    public void setBlendMode(int i, Color color, Color color2) {
        this.blendMode = i;
        this.blendColor1 = color;
        this.blendColor2 = color2;
    }

    @Override // com.oplus.effectengine.EffectRenderer
    public void setMirroredScale(float f) {
        this.mirroredScale = f;
    }

    @Override // com.oplus.effectengine.blur.OplusGaussianBlurRenderer
    public void setParam(int i, int i2, int i3, boolean z, float f, float f2, float f3) {
        this.radius = i;
        this.offsetX = i2;
        this.offsetY = i3;
        this.enableZoomOptimization = z;
        this.brightness = f;
        this.ditherMin = f2;
        this.ditherMax = f3;
        this.sumWeight = calculateBlurSumWeight();
        StringBuilder sb = new StringBuilder("setParam: radius=");
        sb.append(i);
        sb.append(", offset=(");
        sb.append(i2);
        sb.append('*');
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i3, "), enableZoomOptimization=", ", sumWeight = ", sb, z);
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb, this.sumWeight, ", brightness=", f, ", dither=(");
        sb.append(f2);
        sb.append('-');
        sb.append(f3);
        sb.append(')');
        Log.d(TAG, sb.toString());
    }

    @Override // com.oplus.effectengine.EffectRenderer
    public void setRenderTarget(Texture texture) {
        this.originTexture = texture;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.oplus.effectengine.blur.OplusGaussianBlurRenderer
    public void setParam(int i, int i2, int i3, boolean z) {
        setParam(i, i2, i3, z, 1.0f, 0.0f, 0.0f);
    }
}
