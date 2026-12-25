package com.oplus.glcomponent.gl.texture.texturedata;

import android.graphics.Bitmap;
import com.oplus.glcomponent.gl.texture.texturedata.TextureData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BitmapTextureData implements TextureData {
    private final Bitmap mBitmap;
    private final boolean mDisposeEnable;
    private final boolean mUseMipMaps;

    public BitmapTextureData(Bitmap bitmap, boolean z, boolean z2) {
        this.mBitmap = bitmap;
        this.mUseMipMaps = z;
        this.mDisposeEnable = z2;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public Bitmap consumeBitmap() {
        return this.mBitmap;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public void consumeCustomData(int i) {
        throw new RuntimeException("This TextureData implementation does not upload data itself");
    }

    @Override // com.oplus.glcomponent.gl.utils.Disposable
    public void dispose() {
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public boolean disposeBitmap() {
        return this.mDisposeEnable;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public int getHeight() {
        return this.mBitmap.getHeight();
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public TextureData.TextureDataType getType() {
        return TextureData.TextureDataType.BITMAP;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public int getWidth() {
        return this.mBitmap.getWidth();
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public boolean isPrepared() {
        return true;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public void prepare() {
        throw new RuntimeException("prepare() must not be called on a BitmapTextureData instance as it is already prepared.");
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public boolean useMipMaps() {
        return this.mUseMipMaps;
    }
}
