package com.oplus.glcomponent.gl.framebuffer;

import com.oplus.glcomponent.gl.data.PixelFormat;
import com.oplus.glcomponent.math.MathUtils;
import com.oplus.glcomponent.utils.Debugger;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class GLFrameBufferBuilder {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "GLFrameBufferBuilder";
    private FrameBufferRenderBufferAttachmentSpec depthRenderBufferSpec;
    private boolean hasDepthRenderBuffer;
    private boolean hasPackedStencilDepthRenderBuffer;
    private boolean hasStencilRenderBuffer;
    private int height;
    private FrameBufferRenderBufferAttachmentSpec packedStencilDepthRenderBufferSpec;
    private FrameBufferRenderBufferAttachmentSpec stencilRenderBufferSpec;
    private ArrayList<FrameBufferTextureAttachmentSpec> textureAttachmentSpecs = new ArrayList<>();
    private int width;

    public GLFrameBufferBuilder(int i, int i2) {
        if (i < 1 || i > 5000) {
            Debugger.INSTANCE.e(TAG, Intrinsics.stringPlus(Integer.valueOf(i), "Width is out of range: "));
        }
        if (i2 < 1 || i2 > 5000) {
            Debugger.INSTANCE.e(TAG, Intrinsics.stringPlus(Integer.valueOf(i2), "Height is out of range: "));
        }
        MathUtils mathUtils = MathUtils.INSTANCE;
        this.width = mathUtils.clamp(i, 1, 5000);
        this.height = mathUtils.clamp(i2, 1, 5000);
    }

    private final GLFrameBufferBuilder addColorTextureAttachment(PixelFormat pixelFormat) {
        this.textureAttachmentSpecs.add(new FrameBufferTextureAttachmentSpec(pixelFormat));
        return this;
    }

    private final GLFrameBufferBuilder addDepthRenderBuffer(int i) {
        this.depthRenderBufferSpec = new FrameBufferRenderBufferAttachmentSpec(i);
        this.hasDepthRenderBuffer = true;
        return this;
    }

    private final GLFrameBufferBuilder addStencilDepthPackedRenderBuffer(int i) {
        this.packedStencilDepthRenderBufferSpec = new FrameBufferRenderBufferAttachmentSpec(i);
        this.hasPackedStencilDepthRenderBuffer = true;
        return this;
    }

    private final GLFrameBufferBuilder addStencilRenderBuffer(int i) {
        this.stencilRenderBufferSpec = new FrameBufferRenderBufferAttachmentSpec(i);
        this.hasStencilRenderBuffer = true;
        return this;
    }

    public final GLFrameBufferBuilder addBasicColorTextureAttachment(PixelFormat pixelFormat) {
        return addColorTextureAttachment(pixelFormat);
    }

    public final GLFrameBufferBuilder addBasicDepthRenderBuffer() {
        return addDepthRenderBuffer(33189);
    }

    public final GLFrameBufferBuilder addBasicStencilDepthPackedRenderBuffer() {
        return addStencilDepthPackedRenderBuffer(35056);
    }

    public final GLFrameBufferBuilder addBasicStencilRenderBuffer() {
        return addStencilRenderBuffer(36168);
    }

    public final GLFrameBufferBuilder addDepthTextureAttachment(int i, int i2) {
        FrameBufferTextureAttachmentSpec frameBufferTextureAttachmentSpec = new FrameBufferTextureAttachmentSpec(new PixelFormat(i, 6402, i2, -1));
        frameBufferTextureAttachmentSpec.setDepth(true);
        this.textureAttachmentSpecs.add(frameBufferTextureAttachmentSpec);
        return this;
    }

    public final GLFrameBufferBuilder addStencilTextureAttachment(int i, int i2) {
        FrameBufferTextureAttachmentSpec frameBufferTextureAttachmentSpec = new FrameBufferTextureAttachmentSpec(new PixelFormat(i, 36128, i2, -1));
        frameBufferTextureAttachmentSpec.setStencil(true);
        this.textureAttachmentSpecs.add(frameBufferTextureAttachmentSpec);
        return this;
    }

    public abstract FrameBuffer build();

    public final FrameBufferRenderBufferAttachmentSpec getDepthRenderBufferSpec() {
        return this.depthRenderBufferSpec;
    }

    public final boolean getHasDepthRenderBuffer() {
        return this.hasDepthRenderBuffer;
    }

    public final boolean getHasPackedStencilDepthRenderBuffer() {
        return this.hasPackedStencilDepthRenderBuffer;
    }

    public final boolean getHasStencilRenderBuffer() {
        return this.hasStencilRenderBuffer;
    }

    public final int getHeight() {
        return this.height;
    }

    public final FrameBufferRenderBufferAttachmentSpec getPackedStencilDepthRenderBufferSpec() {
        return this.packedStencilDepthRenderBufferSpec;
    }

    public final FrameBufferRenderBufferAttachmentSpec getStencilRenderBufferSpec() {
        return this.stencilRenderBufferSpec;
    }

    public final ArrayList<FrameBufferTextureAttachmentSpec> getTextureAttachmentSpecs() {
        return this.textureAttachmentSpecs;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setDepthRenderBufferSpec(FrameBufferRenderBufferAttachmentSpec frameBufferRenderBufferAttachmentSpec) {
        this.depthRenderBufferSpec = frameBufferRenderBufferAttachmentSpec;
    }

    public final void setHasDepthRenderBuffer(boolean z) {
        this.hasDepthRenderBuffer = z;
    }

    public final void setHasPackedStencilDepthRenderBuffer(boolean z) {
        this.hasPackedStencilDepthRenderBuffer = z;
    }

    public final void setHasStencilRenderBuffer(boolean z) {
        this.hasStencilRenderBuffer = z;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setPackedStencilDepthRenderBufferSpec(FrameBufferRenderBufferAttachmentSpec frameBufferRenderBufferAttachmentSpec) {
        this.packedStencilDepthRenderBufferSpec = frameBufferRenderBufferAttachmentSpec;
    }

    public final void setStencilRenderBufferSpec(FrameBufferRenderBufferAttachmentSpec frameBufferRenderBufferAttachmentSpec) {
        this.stencilRenderBufferSpec = frameBufferRenderBufferAttachmentSpec;
    }

    public final void setTextureAttachmentSpecs(ArrayList<FrameBufferTextureAttachmentSpec> arrayList) {
        this.textureAttachmentSpecs = arrayList;
    }

    public final void setWidth(int i) {
        this.width = i;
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
