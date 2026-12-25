package com.oplus.glcomponent.gl.framebuffer;

import com.oplus.glcomponent.gl.data.PixelFormat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FrameBufferTextureAttachmentSpec {
    public PixelFormat format;
    private boolean isDepth;
    private boolean isStencil;

    public FrameBufferTextureAttachmentSpec(PixelFormat pixelFormat) {
        this.format = pixelFormat;
    }

    public final boolean isColorTexture() {
        return (this.isDepth || this.isStencil) ? false : true;
    }

    public final boolean isDepth() {
        return this.isDepth;
    }

    public final boolean isStencil() {
        return this.isStencil;
    }

    public final void setDepth(boolean z) {
        this.isDepth = z;
    }

    public final void setStencil(boolean z) {
        this.isStencil = z;
    }
}
