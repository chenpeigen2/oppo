package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.colorspace.ColorSpace;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ImageBitmapKt {
    /* renamed from: ImageBitmap-x__-hDU, reason: not valid java name */
    public static final ImageBitmap m3084ImageBitmapx__hDU(int i, int i2, int i3, boolean z, ColorSpace colorSpace) {
        return AndroidImageBitmap_androidKt.m2901ActualImageBitmapx__hDU(i, i2, i3, z, colorSpace);
    }

    public static final ImageBitmap decodeToImageBitmap(byte[] bArr) {
        return AndroidImageBitmap_androidKt.createImageBitmap(bArr);
    }

    public static final PixelMap toPixelMap(ImageBitmap imageBitmap, int i, int i2, int i3, int i4, int[] iArr, int i5, int i6) {
        imageBitmap.readPixels(iArr, i, i2, i3, i4, i5, i6);
        return new PixelMap(iArr, i3, i4, i5, i6);
    }
}
