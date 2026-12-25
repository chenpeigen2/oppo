package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Icon;
import android.util.Log;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Callable;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SmartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1 implements Callable {
    public /* synthetic */ Icon $icon;
    public /* synthetic */ Context $packageContext;
    public /* synthetic */ int $targetSize;

    @Override // java.util.concurrent.Callable
    public final Object call() throws IOException {
        Context context = this.$packageContext;
        Icon icon = this.$icon;
        int i = this.$targetSize;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(context.getContentResolver(), icon.getUri());
        SmartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1$durationMillis$1$1 smartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1$durationMillis$1$1 = new SmartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1$durationMillis$1$1();
        smartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1$durationMillis$1$1.$targetSize = i;
        VarHandle.storeStoreFence();
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(sourceCreateSource, smartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1$durationMillis$1$1);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 500) {
            Log.w("SmartReplyViewInflater", "Loading " + this.$icon + " took " + (jCurrentTimeMillis2 / 1000.0f) + " sec");
        }
        if (bitmapDecodeBitmap != null) {
            return bitmapDecodeBitmap;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("ImageDecoder.decodeBitmap() returned null");
        return null;
    }
}
