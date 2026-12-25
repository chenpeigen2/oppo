package com.android.systemui.statusbar.policy;

import android.graphics.ImageDecoder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SmartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1$durationMillis$1$1 implements ImageDecoder.OnHeaderDecodedListener {
    public /* synthetic */ int $targetSize;

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        int i = this.$targetSize;
        imageDecoder.setTargetSize(i, i);
        imageDecoder.setAllocator(0);
    }
}
