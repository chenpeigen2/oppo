package com.oplus.effectengine.blur;

import android.graphics.Color;
import com.oplus.glcomponent.gl.data.PixelFormat;
import com.oplus.glcomponent.gl.framebuffer.FrameBuffer;
import com.oplus.glcomponent.gl.objects.Rect;
import com.oplus.glcomponent.gl.program.ShaderProgram;
import com.oplus.glcomponent.gl.texture.Texture;
import com.oplus.glcomponent.utils.Debugger;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OplusBlurRendererImp implements OplusBlurRenderer {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "BlurUtil";
    private int blendMode;
    private ShaderProgram blurDownProgram;
    private ShaderProgram blurUpProgram;
    private ShaderProgram displayProgram;
    private float ditherMax;
    private float ditherMin;
    private int height;
    private Texture originTexture;
    private boolean prepared;
    private float radius;
    private Rect rect;
    private int width;
    private float brightness = 1.0f;
    private float mirroredScale = 1.0f;
    private Color blendColor1 = Color.valueOf(0);
    private Color blendColor2 = Color.valueOf(0);
    private final ArrayList<FrameBuffer> blurIterationFbo = new ArrayList<>();

    @Override // com.oplus.effectengine.EffectRenderer
    public boolean isPrepared() {
        return this.prepared;
    }

    @Override // com.oplus.effectengine.EffectRenderer
    public void onSizeChange(int i, int i2) {
        this.width = i;
        this.height = i2;
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = i >> i3;
            int i5 = i2 >> i3;
            if (i4 < 2 || i5 < 2) {
                break;
            }
            this.blurIterationFbo.add(i3, new FrameBuffer(PixelFormat.Companion.getRGBA_8888(), i4, i5, false, false, 16, null));
        }
        Debugger.INSTANCE.d(TAG, "create ");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    @Override // com.oplus.effectengine.EffectRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean prepare(int r10) {
        /*
            r9 = this;
            com.oplus.glcomponent.gl.program.ShaderProgram r10 = new com.oplus.glcomponent.gl.program.ShaderProgram
            java.lang.String r0 = "blur_down_vertex_shader.glsl"
            java.lang.String r1 = "blur_down_fragment_shader.glsl"
            r10.<init>(r0, r1)
            r9.blurDownProgram = r10
            com.oplus.glcomponent.gl.program.ShaderProgram r10 = new com.oplus.glcomponent.gl.program.ShaderProgram
            java.lang.String r0 = "blur_up_vertex_shader.glsl"
            java.lang.String r1 = "blur_up_fragment_shader.glsl"
            r10.<init>(r0, r1)
            r9.blurUpProgram = r10
            com.oplus.glcomponent.gl.program.ShaderProgram r10 = new com.oplus.glcomponent.gl.program.ShaderProgram
            java.lang.String r0 = "display_vertex_shader.glsl"
            java.lang.String r1 = "display_fragment_shader.glsl"
            r10.<init>(r0, r1)
            r9.displayProgram = r10
            com.oplus.glcomponent.gl.program.ShaderProgram r10 = r9.blurDownProgram
            r0 = 0
            if (r10 != 0) goto L27
            r10 = r0
        L27:
            int r10 = r10.getProgram()
            r1 = -1
            if (r10 == r1) goto L46
            com.oplus.glcomponent.gl.program.ShaderProgram r10 = r9.displayProgram
            if (r10 != 0) goto L33
            r10 = r0
        L33:
            int r10 = r10.getProgram()
            if (r10 == r1) goto L46
            com.oplus.glcomponent.gl.program.ShaderProgram r10 = r9.blurUpProgram
            if (r10 != 0) goto L3e
            r10 = r0
        L3e:
            int r10 = r10.getProgram()
            if (r10 == r1) goto L46
            r10 = 1
            goto L47
        L46:
            r10 = 0
        L47:
            r9.prepared = r10
            if (r10 == 0) goto L76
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
            com.oplus.glcomponent.gl.program.ShaderProgram r10 = r9.blurDownProgram
            if (r10 != 0) goto L61
            r10 = r0
        L61:
            java.lang.String r2 = "a_position"
            int r10 = r10.getAttributeLocation(r2)
            com.oplus.glcomponent.gl.program.ShaderProgram r2 = r9.blurDownProgram
            if (r2 != 0) goto L6c
            goto L6d
        L6c:
            r0 = r2
        L6d:
            java.lang.String r2 = "a_texCoord"
            int r0 = r0.getAttributeLocation(r2)
            r1.bindAttribute(r10, r0)
        L76:
            com.oplus.glcomponent.utils.Debugger r10 = com.oplus.glcomponent.utils.Debugger.INSTANCE
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "init blur render: "
            r0.<init>(r1)
            boolean r1 = r9.prepared
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "BlurUtil"
            r10.d(r1, r0)
            boolean r9 = r9.prepared
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.effectengine.blur.OplusBlurRendererImp.prepare(int):boolean");
    }

    @Override // com.oplus.effectengine.EffectRenderer
    public void release() {
        Rect rect = this.rect;
        if (rect == null) {
            rect = null;
        }
        rect.dispose();
        int size = this.blurIterationFbo.size();
        for (int i = 0; i < size; i++) {
            this.blurIterationFbo.get(i).dispose();
        }
        ShaderProgram shaderProgram = this.blurDownProgram;
        if (shaderProgram == null) {
            shaderProgram = null;
        }
        shaderProgram.dispose();
        ShaderProgram shaderProgram2 = this.blurUpProgram;
        if (shaderProgram2 == null) {
            shaderProgram2 = null;
        }
        shaderProgram2.dispose();
        ShaderProgram shaderProgram3 = this.displayProgram;
        (shaderProgram3 != null ? shaderProgram3 : null).dispose();
        this.prepared = false;
    }

    @Override // com.oplus.effectengine.EffectRenderer
    public void render(boolean z) {
        if (this.prepared) {
            Debugger.INSTANCE.d(TAG, "render blur: " + this.radius);
            FrameBuffer frameBuffer = this.blurIterationFbo.get(0);
            int i = 2;
            if (this.blurIterationFbo.size() >= 2) {
                float f = this.radius;
                if (f > 0.0f) {
                    ShaderProgram shaderProgram = this.blurDownProgram;
                    if (shaderProgram == null) {
                        shaderProgram = null;
                    }
                    shaderProgram.begin();
                    ShaderProgram shaderProgram2 = this.blurDownProgram;
                    if (shaderProgram2 == null) {
                        shaderProgram2 = null;
                    }
                    shaderProgram2.setUniformi(BlurConstantsKt.UNIFORM_TEXTURE_COORDINATE, 0);
                    int i2 = 0;
                    boolean z2 = true;
                    while (i2 < 4) {
                        FrameBuffer frameBuffer2 = this.blurIterationFbo.get(i2);
                        frameBuffer2.begin();
                        if (z2) {
                            Texture texture = this.originTexture;
                            if (texture == null) {
                                texture = null;
                            }
                            texture.bind();
                            z2 = false;
                        } else {
                            frameBuffer.getColorBufferTexture().bind();
                        }
                        ShaderProgram shaderProgram3 = this.blurDownProgram;
                        if (shaderProgram3 == null) {
                            shaderProgram3 = null;
                        }
                        FrameBuffer frameBuffer3 = frameBuffer;
                        shaderProgram3.setUniformf(BlurConstantsKt.UNIFORM_TEXTURE_OFFSET, f / frameBuffer3.getWidth(), f / frameBuffer3.getHeight());
                        Rect rect = this.rect;
                        if (rect == null) {
                            rect = null;
                        }
                        rect.draw();
                        frameBuffer2.end(0, 0, frameBuffer2.getWidth(), frameBuffer2.getHeight());
                        i2++;
                        frameBuffer = frameBuffer2;
                    }
                    ShaderProgram shaderProgram4 = this.blurDownProgram;
                    if (shaderProgram4 == null) {
                        shaderProgram4 = null;
                    }
                    shaderProgram4.end();
                    ShaderProgram shaderProgram5 = this.blurUpProgram;
                    if (shaderProgram5 == null) {
                        shaderProgram5 = null;
                    }
                    shaderProgram5.begin();
                    while (-1 < i) {
                        FrameBuffer frameBuffer4 = this.blurIterationFbo.get(i);
                        frameBuffer4.begin();
                        frameBuffer.getColorBufferTexture().bind();
                        ShaderProgram shaderProgram6 = this.blurUpProgram;
                        if (shaderProgram6 == null) {
                            shaderProgram6 = null;
                        }
                        shaderProgram6.setUniformf(BlurConstantsKt.UNIFORM_TEXTURE_OFFSET, f / r1.getWidth(), f / r1.getHeight());
                        Rect rect2 = this.rect;
                        if (rect2 == null) {
                            rect2 = null;
                        }
                        rect2.draw();
                        frameBuffer4.end(0, 0, frameBuffer4.getWidth(), frameBuffer4.getHeight());
                        i--;
                        frameBuffer = frameBuffer4;
                    }
                    ShaderProgram shaderProgram7 = this.blurUpProgram;
                    if (shaderProgram7 == null) {
                        shaderProgram7 = null;
                    }
                    shaderProgram7.end();
                }
            }
            ShaderProgram shaderProgram8 = this.displayProgram;
            ShaderProgram shaderProgram9 = shaderProgram8 == null ? null : shaderProgram8;
            shaderProgram9.begin();
            shaderProgram9.setUniformi(BlurConstantsKt.UNIFORM_TEXTURE_COORDINATE, 0);
            if (this.radius <= 0.0f || z) {
                Texture texture2 = this.originTexture;
                if (texture2 == null) {
                    texture2 = null;
                }
                texture2.bind();
                shaderProgram9.setUniformi(BlurConstantsKt.UNIFORM_TEXTURE_REVERT_Y, 0);
            } else {
                FrameBuffer frameBuffer5 = frameBuffer;
                Texture colorBufferTexture = frameBuffer5.getColorBufferTexture();
                Texture.TextureWrap textureWrap = Texture.TextureWrap.MirroredRepeat;
                colorBufferTexture.setWrap(textureWrap, textureWrap);
                frameBuffer5.getColorBufferTexture().bind();
                shaderProgram9.setUniformi(BlurConstantsKt.UNIFORM_TEXTURE_REVERT_Y, 1);
            }
            shaderProgram9.setUniformf(BlurConstantsKt.UNIFORM_TEXTURE_RESOLUTION, this.width, this.height);
            shaderProgram9.setUniformf(BlurConstantsKt.UNIFORM_TEXTURE_BRIGHTNESS, this.brightness);
            shaderProgram9.setUniformf(BlurConstantsKt.UNIFORM_TEXTURE_DITHER_RANGE, this.ditherMin, this.ditherMax);
            shaderProgram9.setUniformf(BlurConstantsKt.UNIFORM_TEXTURE_MIRRORED_SCALE, this.mirroredScale);
            shaderProgram9.setUniformi(BlurConstantsKt.UNIFORM_TEXTURE_BLEND_MODE, this.blendMode);
            Color color = this.blendColor1;
            shaderProgram9.setUniformf(BlurConstantsKt.UNIFORM_TEXTURE_BLEND_COLOR_1, color.red(), color.green(), color.blue(), color.alpha());
            Color color2 = this.blendColor2;
            shaderProgram9.setUniformf(BlurConstantsKt.UNIFORM_TEXTURE_BLEND_COLOR_2, color2.red(), color2.green(), color2.blue(), color2.alpha());
            if (this.blendMode != 0) {
                Debugger.INSTANCE.d(TAG, "render: blendMode=" + this.blendMode + ", \n blendColor1=(" + this.blendColor1.alpha() + ", " + this.blendColor1.red() + ", " + this.blendColor1.green() + ", " + this.blendColor1.blue() + "),\n blendColor2=(" + this.blendColor2.alpha() + ", " + this.blendColor2.red() + ", " + this.blendColor2.green() + ", " + this.blendColor2.blue() + ')');
            }
            Rect rect3 = this.rect;
            (rect3 != null ? rect3 : null).draw();
            shaderProgram9.end();
            Debugger debugger = Debugger.INSTANCE;
            String strCheckGlError = debugger.checkGlError();
            if (strCheckGlError != null) {
                debugger.e(TAG, "blur render error: ".concat(strCheckGlError));
            }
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

    @Override // com.oplus.effectengine.blur.OplusBlurRenderer
    public void setParam(float f, float f2, float f3, float f4) {
        this.radius = f;
        this.brightness = f2;
        this.ditherMin = f3;
        this.ditherMax = f4;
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
}
