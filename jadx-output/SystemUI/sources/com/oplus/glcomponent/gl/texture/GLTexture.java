package com.oplus.glcomponent.gl.texture;

import android.graphics.Bitmap;
import android.opengl.GLES30;
import android.opengl.GLUtils;
import com.oplus.glcomponent.gl.texture.Texture;
import com.oplus.glcomponent.gl.texture.texturedata.TextureData;
import com.oplus.glcomponent.gl.utils.Disposable;
import com.oplus.glcomponent.utils.GLTool;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class GLTexture implements Disposable {
    public static final Companion Companion = new Companion(null);
    private int handle;
    private Texture.TextureFilter mMagFilter;
    private Texture.TextureFilter mMinFilter;
    private final int mTarget;
    private Texture.TextureWrap mUWrap;
    private Texture.TextureWrap mVWrap;

    public GLTexture(int i, int i2) {
        this.mTarget = i;
        this.handle = i2;
        Texture.TextureFilter textureFilter = Texture.TextureFilter.Nearest;
        this.mMinFilter = textureFilter;
        this.mMagFilter = textureFilter;
        Texture.TextureWrap textureWrap = Texture.TextureWrap.ClampToEdge;
        this.mUWrap = textureWrap;
        this.mVWrap = textureWrap;
    }

    public static final void uploadImageData(int i, TextureData textureData) {
        Companion.uploadImageData(i, textureData);
    }

    public final void bind(int i) {
        GLES30.glActiveTexture(i + 33984);
        GLES30.glBindTexture(this.mTarget, this.handle);
    }

    public final void delete() {
        int i = this.handle;
        if (i != 0) {
            GLTool.INSTANCE.glDeleteTexture(i);
            this.handle = 0;
        }
    }

    @Override // com.oplus.glcomponent.gl.utils.Disposable
    public void dispose() {
        delete();
    }

    public abstract int getDepth();

    public final int getHandle() {
        return this.handle;
    }

    public abstract int getHeight();

    public final Texture.TextureFilter getMMagFilter() {
        return this.mMagFilter;
    }

    public final Texture.TextureFilter getMMinFilter() {
        return this.mMinFilter;
    }

    public final int getMTarget() {
        return this.mTarget;
    }

    public final Texture.TextureWrap getMUWrap() {
        return this.mUWrap;
    }

    public final Texture.TextureWrap getMVWrap() {
        return this.mVWrap;
    }

    public final Texture.TextureFilter getMagFilter() {
        return this.mMagFilter;
    }

    public final Texture.TextureFilter getMinFilter() {
        return this.mMinFilter;
    }

    public final Texture.TextureWrap getUWrap() {
        return this.mUWrap;
    }

    public final Texture.TextureWrap getVWrap() {
        return this.mVWrap;
    }

    public abstract int getWidth();

    public abstract void reload();

    public final void setFilter(Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2) {
        this.mMinFilter = textureFilter;
        this.mMagFilter = textureFilter2;
        bind();
        GLES30.glTexParameteri(this.mTarget, 10241, textureFilter.getGLEnum());
        GLES30.glTexParameteri(this.mTarget, 10240, textureFilter2.getGLEnum());
    }

    public final void setHandle(int i) {
        this.handle = i;
    }

    public final void setMMagFilter(Texture.TextureFilter textureFilter) {
        this.mMagFilter = textureFilter;
    }

    public final void setMMinFilter(Texture.TextureFilter textureFilter) {
        this.mMinFilter = textureFilter;
    }

    public final void setMUWrap(Texture.TextureWrap textureWrap) {
        this.mUWrap = textureWrap;
    }

    public final void setMVWrap(Texture.TextureWrap textureWrap) {
        this.mVWrap = textureWrap;
    }

    public final void setWrap(Texture.TextureWrap textureWrap, Texture.TextureWrap textureWrap2) {
        this.mUWrap = textureWrap;
        this.mVWrap = textureWrap2;
        bind();
        GLES30.glTexParameteri(this.mTarget, 10242, textureWrap.getGLEnum());
        GLES30.glTexParameteri(this.mTarget, 10243, textureWrap2.getGLEnum());
    }

    public final void unsafeSetFilter(Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2, boolean z) {
        if (textureFilter != null && (z || this.mMinFilter != textureFilter)) {
            GLES30.glTexParameteri(this.mTarget, 10241, textureFilter.getGLEnum());
            this.mMinFilter = textureFilter;
        }
        if (textureFilter2 != null) {
            if (z || this.mMagFilter != textureFilter2) {
                GLES30.glTexParameteri(this.mTarget, 10240, textureFilter2.getGLEnum());
                this.mMagFilter = textureFilter2;
            }
        }
    }

    public final void unsafeSetWrap(Texture.TextureWrap textureWrap, Texture.TextureWrap textureWrap2, boolean z) {
        if (textureWrap != null && (z || this.mUWrap != textureWrap)) {
            GLES30.glTexParameteri(this.mTarget, 10242, textureWrap.getGLEnum());
            this.mUWrap = textureWrap;
        }
        if (textureWrap2 != null) {
            if (z || this.mVWrap != textureWrap2) {
                GLES30.glTexParameteri(this.mTarget, 10243, textureWrap2.getGLEnum());
                this.mVWrap = textureWrap2;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void uploadImageData(int i, TextureData textureData, int i2) {
            if (textureData == null) {
                return;
            }
            if (!textureData.isPrepared()) {
                textureData.prepare();
            }
            if (textureData.getType() == TextureData.TextureDataType.CUSTOM) {
                textureData.consumeCustomData(i);
                return;
            }
            Bitmap bitmapConsumeBitmap = textureData.consumeBitmap();
            boolean zDisposeBitmap = textureData.disposeBitmap();
            GLES30.glPixelStorei(3317, 1);
            GLUtils.texImage2D(i, i2, bitmapConsumeBitmap, 0);
            if (textureData.useMipMaps()) {
                GLES30.glGenerateMipmap(3553);
            }
            if (!zDisposeBitmap || bitmapConsumeBitmap == null) {
                return;
            }
            bitmapConsumeBitmap.recycle();
        }

        private Companion() {
        }

        public final void uploadImageData(int i, TextureData textureData) {
            uploadImageData(i, textureData, 0);
        }
    }

    public final void bind() {
        GLES30.glBindTexture(this.mTarget, this.handle);
    }

    public GLTexture(int i) {
        this(i, GLTool.INSTANCE.glGenTexture());
    }

    public final void unsafeSetFilter(Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2) {
        unsafeSetFilter(textureFilter, textureFilter2, false);
    }

    public final void unsafeSetWrap(Texture.TextureWrap textureWrap, Texture.TextureWrap textureWrap2) {
        unsafeSetWrap(textureWrap, textureWrap2, false);
    }
}
