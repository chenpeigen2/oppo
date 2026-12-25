package com.android.systemui.graphics;

import android.graphics.ImageDecoder;
import com.android.systemui.graphics.ImageLoader;
import com.android.systemui.graphics.ImageLoaderImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ImageLoaderImpl$loadBitmapSync$1$1 implements ImageDecoder.OnHeaderDecodedListener {
    public /* synthetic */ int $allocator;
    public /* synthetic */ int $maxHeight;
    public /* synthetic */ int $maxWidth;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ImageLoaderImpl$loadBitmapSync$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) throws ImageLoader.OversizedImageException {
        switch (this.$r8$classId) {
            case 0:
                ImageLoaderImpl.Companion.access$configureDecoderForMaximumSize(ImageLoaderImpl.Companion, imageDecoder, imageInfo.getSize(), this.$maxWidth, this.$maxHeight);
                imageDecoder.setAllocator(this.$allocator);
                break;
            case 1:
                ImageLoaderImpl.Companion.access$configureDecoderForMaximumSize(ImageLoaderImpl.Companion, imageDecoder, imageInfo.getSize(), this.$maxWidth, this.$maxHeight);
                imageDecoder.setAllocator(this.$allocator);
                break;
            default:
                ImageLoaderImpl.Companion.access$configureDecoderForMaximumSize(ImageLoaderImpl.Companion, imageDecoder, imageInfo.getSize(), this.$maxWidth, this.$maxHeight);
                imageDecoder.setAllocator(this.$allocator);
                break;
        }
    }
}
