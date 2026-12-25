package com.oplus.glcomponent.gl.framebuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FrameBufferBuilder extends GLFrameBufferBuilder {
    public FrameBufferBuilder(int i, int i2) {
        super(i, i2);
    }

    @Override // com.oplus.glcomponent.gl.framebuffer.GLFrameBufferBuilder
    public FrameBuffer build() {
        return new FrameBuffer(this);
    }
}
