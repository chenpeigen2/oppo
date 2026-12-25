package com.oplus.glcomponent.gl.texture.texturedata;

import android.graphics.Bitmap;
import com.oplus.glcomponent.gl.data.PixelFormat;
import com.oplus.glcomponent.gl.utils.Disposable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface TextureData extends Disposable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory {
        public static final Factory INSTANCE = new Factory();

        private Factory() {
        }

        public final TextureData createWithFormat(PixelFormat pixelFormat, int i, int i2) {
            int iType = pixelFormat.type();
            return iType != 5121 ? (iType == 5126 || iType == 5131) ? new FloatTextureData(pixelFormat, i, i2) : new GLOnlyTextureData(i, i2, 0, pixelFormat) : new ByteTextureData(pixelFormat, i, i2);
        }

        public final TextureData loadFromFile(String str, boolean z) {
            return new FileTextureData(str, z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum TextureDataType {
        BITMAP,
        CUSTOM
    }

    Bitmap consumeBitmap();

    void consumeCustomData(int i);

    boolean disposeBitmap();

    int getHeight();

    TextureDataType getType();

    int getWidth();

    boolean isPrepared();

    void prepare();

    boolean useMipMaps();
}
