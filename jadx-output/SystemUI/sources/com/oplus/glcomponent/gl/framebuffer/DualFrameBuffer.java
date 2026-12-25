package com.oplus.glcomponent.gl.framebuffer;

import androidx.core.math.MathUtils;
import com.oplus.glcomponent.gl.data.PixelFormat;
import com.oplus.glcomponent.gl.texture.Texture;
import com.oplus.glcomponent.gl.utils.Disposable;
import com.oplus.glcomponent.utils.Debugger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DualFrameBuffer implements Disposable {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DualFrameBuffer";
    private final int height;
    private final PixelFormat mFormat;
    private final boolean mHasDepth;
    private final FrameBuffer[] mTargets = new FrameBuffer[2];
    private final int width;

    public DualFrameBuffer(PixelFormat pixelFormat, int i, int i2, boolean z) {
        this.mFormat = pixelFormat;
        if (i < 1 || i > 5000) {
            Debugger.INSTANCE.e(TAG, Intrinsics.stringPlus(Integer.valueOf(i), "Width is out of range: "));
        }
        if (i2 < 1 || i2 > 5000) {
            Debugger.INSTANCE.e(TAG, Intrinsics.stringPlus(Integer.valueOf(i2), "Height is out of range: "));
        }
        this.width = MathUtils.clamp(i, 1, 5000);
        this.height = MathUtils.clamp(i2, 1, 5000);
        this.mHasDepth = z;
        validateFrameBuffer();
    }

    private final void swap() {
        FrameBuffer[] frameBufferArr = this.mTargets;
        FrameBuffer frameBuffer = frameBufferArr[0];
        frameBufferArr[0] = frameBufferArr[1];
        frameBufferArr[1] = frameBuffer;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void validateFrameBuffer() {
        /*
            r11 = this;
            com.oplus.glcomponent.gl.framebuffer.FrameBuffer[] r0 = r11.mTargets
            r1 = 0
            r0 = r0[r1]
            r2 = 0
            if (r0 == 0) goto L12
            if (r0 != 0) goto Lc
            r0 = r2
            goto L10
        Lc:
            com.oplus.glcomponent.gl.texture.Texture r0 = r0.getColorBufferTexture()
        L10:
            if (r0 != 0) goto L27
        L12:
            com.oplus.glcomponent.gl.framebuffer.FrameBuffer[] r0 = r11.mTargets
            com.oplus.glcomponent.gl.framebuffer.FrameBuffer r3 = new com.oplus.glcomponent.gl.framebuffer.FrameBuffer
            com.oplus.glcomponent.gl.data.PixelFormat r4 = r11.mFormat
            int r5 = r11.width
            int r6 = r11.height
            boolean r7 = r11.mHasDepth
            r9 = 16
            r10 = 0
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r0[r1] = r3
        L27:
            com.oplus.glcomponent.gl.framebuffer.FrameBuffer[] r0 = r11.mTargets
            r1 = 1
            r0 = r0[r1]
            if (r0 == 0) goto L39
            if (r0 != 0) goto L31
            goto L35
        L31:
            com.oplus.glcomponent.gl.texture.Texture r2 = r0.getColorBufferTexture()
        L35:
            if (r2 != 0) goto L38
            goto L39
        L38:
            return
        L39:
            com.oplus.glcomponent.gl.framebuffer.FrameBuffer[] r0 = r11.mTargets
            com.oplus.glcomponent.gl.framebuffer.FrameBuffer r2 = new com.oplus.glcomponent.gl.framebuffer.FrameBuffer
            com.oplus.glcomponent.gl.data.PixelFormat r3 = r11.mFormat
            int r4 = r11.width
            int r5 = r11.height
            boolean r6 = r11.mHasDepth
            r8 = 16
            r9 = 0
            r7 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r0[r1] = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.glcomponent.gl.framebuffer.DualFrameBuffer.validateFrameBuffer():void");
    }

    public final void begin() {
        validateFrameBuffer();
        FrameBuffer frameBuffer = this.mTargets[1];
        if (frameBuffer == null) {
            return;
        }
        frameBuffer.begin();
    }

    @Override // com.oplus.glcomponent.gl.utils.Disposable
    public void dispose() {
        FrameBuffer frameBuffer = this.mTargets[0];
        if (frameBuffer != null) {
            frameBuffer.dispose();
        }
        FrameBuffer frameBuffer2 = this.mTargets[1];
        if (frameBuffer2 != null) {
            frameBuffer2.dispose();
        }
        FrameBuffer[] frameBufferArr = this.mTargets;
        frameBufferArr[0] = null;
        frameBufferArr[1] = null;
    }

    public final void end(int i, int i2, int i3, int i4) {
        FrameBuffer frameBuffer = this.mTargets[1];
        if (frameBuffer != null) {
            frameBuffer.end(i, i2, i3, i4);
        }
        swap();
    }

    public final float getAspectRatio() {
        return this.width / this.height;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public final Texture read() {
        FrameBuffer frameBuffer = this.mTargets[0];
        if (frameBuffer == null) {
            return null;
        }
        return frameBuffer.getColorBufferTexture();
    }

    public final void setFilter(Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2) {
        Texture colorBufferTexture;
        Texture colorBufferTexture2;
        FrameBuffer frameBuffer = this.mTargets[0];
        if (frameBuffer != null && (colorBufferTexture2 = frameBuffer.getColorBufferTexture()) != null) {
            colorBufferTexture2.setFilter(textureFilter, textureFilter2);
        }
        FrameBuffer frameBuffer2 = this.mTargets[1];
        if (frameBuffer2 == null || (colorBufferTexture = frameBuffer2.getColorBufferTexture()) == null) {
            return;
        }
        colorBufferTexture.setFilter(textureFilter, textureFilter2);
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
