package com.oplus.glcomponent.gl.texture.texturedata;

import android.graphics.Bitmap;
import com.oplus.glcomponent.gl.texture.texturedata.TextureData;
import com.oplus.glcomponent.utils.FileUtil;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FileTextureData implements TextureData {
    private Bitmap mBitmap;
    private final String mFilename;
    private int mHeight;
    private boolean mIsPrepared;
    private final boolean mUseMipMaps;
    private int mWidth;

    public FileTextureData(String str, boolean z) {
        this.mFilename = str;
        this.mUseMipMaps = z;
        Bitmap bitmap = this.mBitmap;
        if (bitmap != null) {
            bitmap.getClass();
            this.mWidth = bitmap.getWidth();
            Bitmap bitmap2 = this.mBitmap;
            bitmap2.getClass();
            this.mHeight = bitmap2.getHeight();
        }
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public Bitmap consumeBitmap() {
        if (!this.mIsPrepared) {
            a$$ExternalSyntheticBUOutline0.m("Call prepare() before calling getBitmap()");
            return null;
        }
        this.mIsPrepared = false;
        Bitmap bitmap = this.mBitmap;
        this.mBitmap = null;
        bitmap.getClass();
        return bitmap;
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
        return true;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public int getHeight() {
        return this.mHeight;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public TextureData.TextureDataType getType() {
        return TextureData.TextureDataType.BITMAP;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public int getWidth() {
        return this.mWidth;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public boolean isPrepared() {
        return this.mIsPrepared;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public void prepare() {
        if (this.mIsPrepared) {
            a$$ExternalSyntheticBUOutline0.m("Already prepared");
            return;
        }
        if (this.mBitmap == null) {
            Bitmap bitmapInternalBitmap$default = FileUtil.internalBitmap$default(FileUtil.INSTANCE, this.mFilename, false, 2, null);
            this.mBitmap = bitmapInternalBitmap$default;
            bitmapInternalBitmap$default.getClass();
            this.mWidth = bitmapInternalBitmap$default.getWidth();
            Bitmap bitmap = this.mBitmap;
            bitmap.getClass();
            this.mHeight = bitmap.getHeight();
        }
        this.mIsPrepared = true;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public boolean useMipMaps() {
        return this.mUseMipMaps;
    }
}
