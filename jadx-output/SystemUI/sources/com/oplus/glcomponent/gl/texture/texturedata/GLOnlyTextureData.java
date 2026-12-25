package com.oplus.glcomponent.gl.texture.texturedata;

import android.graphics.Bitmap;
import android.opengl.GLES30;
import com.oplus.glcomponent.gl.data.PixelFormat;
import com.oplus.glcomponent.gl.texture.texturedata.TextureData;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class GLOnlyTextureData implements TextureData {
    private final int height;
    private boolean isPrepared;
    private final int mFormat;
    private final int mInternalFormat;
    private final int mMipLevel;
    private final int mType;
    private final int width;

    public GLOnlyTextureData(int i, int i2, int i3, PixelFormat pixelFormat) {
        this(i, i2, i3, pixelFormat.internalFormat(), pixelFormat.format(), pixelFormat.type());
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public Bitmap consumeBitmap() {
        throw new RuntimeException("This TextureData implementation does not return a Bitmap");
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public void consumeCustomData(int i) {
        GLES30.glTexImage2D(i, this.mMipLevel, this.mInternalFormat, getWidth(), getHeight(), 0, this.mFormat, this.mType, null);
    }

    @Override // com.oplus.glcomponent.gl.utils.Disposable
    public void dispose() {
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public boolean disposeBitmap() {
        throw new RuntimeException("This TextureData implementation does not return a Bitmap");
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public int getHeight() {
        return this.height;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public TextureData.TextureDataType getType() {
        return TextureData.TextureDataType.CUSTOM;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public int getWidth() {
        return this.width;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public boolean isPrepared() {
        return this.isPrepared;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public void prepare() {
        if (isPrepared()) {
            a$$ExternalSyntheticBUOutline0.m("Already prepared");
        } else {
            this.isPrepared = true;
        }
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public boolean useMipMaps() {
        return false;
    }

    public GLOnlyTextureData(int i, int i2, int i3, int i4, int i5, int i6) {
        this.width = i;
        this.height = i2;
        this.mMipLevel = i3;
        this.mInternalFormat = i4;
        this.mFormat = i5;
        this.mType = i6;
    }
}
