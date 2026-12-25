package com.oplus.glcomponent.gl.texture.texturebinder;

import android.opengl.GLES20;
import com.oplus.glcomponent.gl.texture.GLTexture;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TextureBinder {
    public static final Companion Companion = new Companion(null);
    public static final int MAX_GLES_UNITS = 32;
    public static final int ROUNDROBIN = 0;
    public static final int WEIGHTED = 1;
    private int bindCount;
    private final int mCount;
    private int mCurrentTexture;
    private final int mMethod;
    private final int mOffset;
    private final int mReuseWeight;
    private boolean mReused;
    private final TextureDescriptor<GLTexture> mTempDesc;
    private final GLTexture[] mTextures;
    private final int[] mWeights;
    private int reuseCount;

    public TextureBinder(int i, int i2, int i3, int i4) {
        this.mTempDesc = new TextureDescriptor<>();
        int maxTextureUnits = Companion.getMaxTextureUnits();
        maxTextureUnits = maxTextureUnits > 32 ? 32 : maxTextureUnits;
        i3 = i3 < 0 ? maxTextureUnits - i2 : i3;
        if (i2 < 0 || i3 < 0 || i2 + i3 > maxTextureUnits || i4 < 1) {
            a$$ExternalSyntheticBUOutline0.m("Illegal arguments");
            throw null;
        }
        this.mMethod = i;
        this.mOffset = i2;
        this.mCount = i3;
        this.mTextures = new GLTexture[i3];
        this.mReuseWeight = i4;
        this.mWeights = i == 1 ? new int[i3] : null;
    }

    private final int bindTexture(TextureDescriptor<?> textureDescriptor) {
        int i;
        int iBindTextureRoundRobin;
        GLTexture mTexture = textureDescriptor.getMTexture();
        this.mReused = false;
        int i2 = this.mMethod;
        if (i2 == 0) {
            i = this.mOffset;
            iBindTextureRoundRobin = bindTextureRoundRobin(mTexture);
        } else {
            if (i2 != 1) {
                return -1;
            }
            i = this.mOffset;
            iBindTextureRoundRobin = bindTextureWeighted(mTexture);
        }
        int i3 = i + iBindTextureRoundRobin;
        if (this.mReused) {
            this.reuseCount++;
            GLES20.glActiveTexture(33984 + i3);
        } else {
            this.bindCount++;
        }
        if (mTexture != null) {
            mTexture.unsafeSetWrap(textureDescriptor.getUWrap(), textureDescriptor.getVWrap());
        }
        if (mTexture == null) {
            return i3;
        }
        mTexture.unsafeSetFilter(textureDescriptor.getMinFilter(), textureDescriptor.getMagFilter());
        return i3;
    }

    private final int bindTextureRoundRobin(GLTexture gLTexture) {
        int i = this.mCount;
        if (i > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                int i4 = (this.mCurrentTexture + i2) % this.mCount;
                if (this.mTextures[i4] == gLTexture) {
                    this.mReused = true;
                    return i4;
                }
                if (i3 >= i) {
                    break;
                }
                i2 = i3;
            }
        }
        int i5 = (this.mCurrentTexture + 1) % this.mCount;
        this.mCurrentTexture = i5;
        this.mTextures[i5] = gLTexture;
        if (gLTexture != null) {
            gLTexture.bind(this.mOffset + i5);
        }
        return this.mCurrentTexture;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int bindTextureWeighted(com.oplus.glcomponent.gl.texture.GLTexture r9) {
        /*
            r8 = this;
            int[] r0 = r8.mWeights
            r0.getClass()
            r1 = 0
            r0 = r0[r1]
            int r2 = r8.mCount
            r3 = -1
            if (r2 <= 0) goto L36
            r4 = r3
            r3 = r1
        Lf:
            int r5 = r1 + 1
            com.oplus.glcomponent.gl.texture.GLTexture[] r6 = r8.mTextures
            r6 = r6[r1]
            int[] r7 = r8.mWeights
            if (r6 != r9) goto L22
            r4 = r7[r1]
            int r6 = r8.mReuseWeight
            int r4 = r4 + r6
            r7[r1] = r4
            r4 = r1
            goto L2f
        L22:
            r6 = r7[r1]
            if (r6 < 0) goto L2c
            int r6 = r6 + (-1)
            r7[r1] = r6
            if (r6 >= r0) goto L2f
        L2c:
            r0 = r7[r1]
            r3 = r1
        L2f:
            if (r5 < r2) goto L34
            r1 = r3
            r3 = r4
            goto L36
        L34:
            r1 = r5
            goto Lf
        L36:
            if (r3 >= 0) goto L4c
            com.oplus.glcomponent.gl.texture.GLTexture[] r0 = r8.mTextures
            r0[r1] = r9
            int[] r0 = r8.mWeights
            r2 = 100
            r0[r1] = r2
            if (r9 != 0) goto L45
            return r1
        L45:
            int r8 = r8.mOffset
            int r8 = r8 + r1
            r9.bind(r8)
            return r1
        L4c:
            r9 = 1
            r8.mReused = r9
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.glcomponent.gl.texture.texturebinder.TextureBinder.bindTextureWeighted(com.oplus.glcomponent.gl.texture.GLTexture):int");
    }

    public final void begin() {
        int i = this.mCount;
        if (i <= 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            this.mTextures[i2] = null;
            int[] iArr = this.mWeights;
            if (iArr != null) {
                iArr[i2] = 0;
            }
            if (i3 >= i) {
                return;
            } else {
                i2 = i3;
            }
        }
    }

    public final int bind(GLTexture gLTexture) {
        if (gLTexture == null) {
            return 0;
        }
        this.mTempDesc.set(gLTexture, null, null, null, null);
        return bindTexture(this.mTempDesc);
    }

    public final void end() {
        GLES20.glActiveTexture(33984);
    }

    public final void resetCounts() {
        this.bindCount = 0;
        this.reuseCount = 0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getMaxTextureUnits() {
            IntBuffer intBufferAsIntBuffer = ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asIntBuffer();
            GLES20.glGetIntegerv(34930, intBufferAsIntBuffer);
            return intBufferAsIntBuffer.get(0);
        }

        private Companion() {
        }
    }

    public final int bind(TextureDescriptor<GLTexture> textureDescriptor) {
        return bindTexture(textureDescriptor);
    }

    public TextureBinder(int i, int i2) {
        this(i, i2, 0, 0, 12, null);
    }

    public TextureBinder(int i, int i2, int i3) {
        this(i, i2, i3, 0, 8, null);
    }

    public TextureBinder(int i) {
        this(i, 0, 0, 0, 14, null);
    }

    public /* synthetic */ TextureBinder(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? -1 : i3, (i5 & 8) != 0 ? 10 : i4);
    }
}
