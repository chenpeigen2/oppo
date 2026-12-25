package com.oplus.glcomponent.gl.texture.texturebinder;

import com.oplus.glcomponent.gl.texture.GLTexture;
import com.oplus.glcomponent.gl.texture.Texture;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TextureDescriptor<T extends GLTexture> implements Comparable<TextureDescriptor<T>> {
    private T mTexture;
    private Texture.TextureFilter magFilter;
    private Texture.TextureFilter minFilter;
    private Texture.TextureWrap uWrap;
    private Texture.TextureWrap vWrap;

    public /* synthetic */ TextureDescriptor(GLTexture gLTexture, Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2, Texture.TextureWrap textureWrap, Texture.TextureWrap textureWrap2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(gLTexture, (i & 2) != 0 ? null : textureFilter, (i & 4) != 0 ? null : textureFilter2, (i & 8) != 0 ? null : textureWrap, (i & 16) != 0 ? null : textureWrap2);
    }

    @Override // java.lang.Comparable
    public int compareTo(TextureDescriptor<T> textureDescriptor) {
        if (textureDescriptor == this) {
            return 0;
        }
        T t = this.mTexture;
        int mTarget = t == null ? 0 : t.getMTarget();
        T t2 = textureDescriptor.mTexture;
        int mTarget2 = t2 == null ? 0 : t2.getMTarget();
        if (mTarget != mTarget2) {
            return mTarget - mTarget2;
        }
        T t3 = this.mTexture;
        int handle = t3 == null ? 0 : t3.getHandle();
        T t4 = textureDescriptor.mTexture;
        int handle2 = t4 == null ? 0 : t4.getHandle();
        if (handle != handle2) {
            return handle - handle2;
        }
        Texture.TextureFilter textureFilter = this.minFilter;
        if (textureFilter != textureDescriptor.minFilter) {
            int gLEnum = textureFilter == null ? 0 : textureFilter.getGLEnum();
            Texture.TextureFilter textureFilter2 = textureDescriptor.minFilter;
            return gLEnum - (textureFilter2 != null ? textureFilter2.getGLEnum() : 0);
        }
        Texture.TextureFilter textureFilter3 = this.magFilter;
        if (textureFilter3 != textureDescriptor.magFilter) {
            int gLEnum2 = textureFilter3 == null ? 0 : textureFilter3.getGLEnum();
            Texture.TextureFilter textureFilter4 = textureDescriptor.magFilter;
            return gLEnum2 - (textureFilter4 != null ? textureFilter4.getGLEnum() : 0);
        }
        Texture.TextureWrap textureWrap = this.uWrap;
        if (textureWrap != textureDescriptor.uWrap) {
            int gLEnum3 = textureWrap == null ? 0 : textureWrap.getGLEnum();
            Texture.TextureWrap textureWrap2 = textureDescriptor.uWrap;
            return gLEnum3 - (textureWrap2 != null ? textureWrap2.getGLEnum() : 0);
        }
        Texture.TextureWrap textureWrap3 = this.vWrap;
        if (textureWrap3 == textureDescriptor.vWrap) {
            return 0;
        }
        int gLEnum4 = textureWrap3 == null ? 0 : textureWrap3.getGLEnum();
        Texture.TextureWrap textureWrap4 = textureDescriptor.vWrap;
        return gLEnum4 - (textureWrap4 != null ? textureWrap4.getGLEnum() : 0);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextureDescriptor)) {
            return false;
        }
        TextureDescriptor textureDescriptor = (TextureDescriptor) obj;
        return textureDescriptor.mTexture == this.mTexture && textureDescriptor.minFilter == this.minFilter && textureDescriptor.magFilter == this.magFilter && textureDescriptor.uWrap == this.uWrap && textureDescriptor.vWrap == this.vWrap;
    }

    public final T getMTexture() {
        return this.mTexture;
    }

    public final Texture.TextureFilter getMagFilter() {
        return this.magFilter;
    }

    public final Texture.TextureFilter getMinFilter() {
        return this.minFilter;
    }

    public final Texture.TextureWrap getUWrap() {
        return this.uWrap;
    }

    public final Texture.TextureWrap getVWrap() {
        return this.vWrap;
    }

    public int hashCode() {
        long mTarget = ((((((((((this.mTexture == null ? 0 : r0.getMTarget()) * 811) + (this.mTexture == null ? 0 : r0.getHandle())) * 811) + (this.minFilter == null ? 0 : r0.getGLEnum())) * 811) + (this.magFilter == null ? 0 : r0.getGLEnum())) * 811) + (this.uWrap == null ? 0 : r0.getGLEnum())) * 811) + (this.vWrap != null ? r8.getGLEnum() : 0);
        return (int) ((mTarget >> 32) ^ mTarget);
    }

    public final <V extends T> void set(TextureDescriptor<V> textureDescriptor) {
        this.mTexture = textureDescriptor.mTexture;
        this.minFilter = textureDescriptor.minFilter;
        this.magFilter = textureDescriptor.magFilter;
        this.uWrap = textureDescriptor.uWrap;
        this.vWrap = textureDescriptor.vWrap;
    }

    public final void setMTexture(T t) {
        this.mTexture = t;
    }

    public final void setMagFilter(Texture.TextureFilter textureFilter) {
        this.magFilter = textureFilter;
    }

    public final void setMinFilter(Texture.TextureFilter textureFilter) {
        this.minFilter = textureFilter;
    }

    public final void setUWrap(Texture.TextureWrap textureWrap) {
        this.uWrap = textureWrap;
    }

    public final void setVWrap(Texture.TextureWrap textureWrap) {
        this.vWrap = textureWrap;
    }

    public final void set(T t, Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2, Texture.TextureWrap textureWrap, Texture.TextureWrap textureWrap2) {
        this.mTexture = t;
        this.minFilter = textureFilter;
        this.magFilter = textureFilter2;
        this.uWrap = textureWrap;
        this.vWrap = textureWrap2;
    }

    public TextureDescriptor(T t, Texture.TextureFilter textureFilter) {
        this(t, textureFilter, null, null, null, 28, null);
    }

    public TextureDescriptor(T t, Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2) {
        this(t, textureFilter, textureFilter2, null, null, 24, null);
    }

    public TextureDescriptor(T t, Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2, Texture.TextureWrap textureWrap) {
        this(t, textureFilter, textureFilter2, textureWrap, null, 16, null);
    }

    public TextureDescriptor(T t) {
        this(t, null, null, null, null, 30, null);
    }

    public TextureDescriptor(T t, Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2, Texture.TextureWrap textureWrap, Texture.TextureWrap textureWrap2) {
        set(t, textureFilter, textureFilter2, textureWrap, textureWrap2);
    }

    public TextureDescriptor() {
    }
}
