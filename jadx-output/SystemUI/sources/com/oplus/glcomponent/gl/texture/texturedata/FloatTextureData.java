package com.oplus.glcomponent.gl.texture.texturedata;

import android.graphics.Bitmap;
import android.opengl.GLES30;
import com.oplus.glcomponent.gl.data.PixelFormat;
import com.oplus.glcomponent.gl.texture.texturedata.TextureData;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FloatTextureData implements TextureData {
    private final int height;
    private boolean isPrepared;
    private FloatBuffer mBuffer;
    private final PixelFormat mFormat;
    private final int width;

    public FloatTextureData(PixelFormat pixelFormat, int i, int i2) {
        if (pixelFormat == null) {
            a$$ExternalSyntheticBUOutline0.m("PixelFormat cannot be null.");
            throw null;
        }
        this.mFormat = pixelFormat;
        this.width = i;
        this.height = i2;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public Bitmap consumeBitmap() {
        throw new RuntimeException("This TextureData implementation does not return a Bitmap");
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public void consumeCustomData(int i) {
        GLES30.glTexParameteri(i, 33084, 0);
        GLES30.glTexParameteri(i, 33085, 0);
        GLES30.glTexImage2D(i, 0, this.mFormat.internalFormat(), getWidth(), getHeight(), 0, this.mFormat.format(), this.mFormat.type(), this.mBuffer);
    }

    @Override // com.oplus.glcomponent.gl.utils.Disposable
    public void dispose() {
        FloatBuffer floatBuffer = this.mBuffer;
        if (floatBuffer != null) {
            floatBuffer.clear();
        }
        this.mBuffer = null;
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
            return;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((this.mFormat.bitsPerPixel() * (getHeight() * getWidth())) / 8);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        this.mBuffer = byteBufferAllocateDirect.asFloatBuffer();
        this.isPrepared = true;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public boolean useMipMaps() {
        return false;
    }
}
