package com.android.launcher3.icons;

import android.content.Context;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface ThemedBitmap {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final ThemedBitmap NOT_SUPPORTED = new ThemedBitmap$Companion$NOT_SUPPORTED$1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    FastBitmapDrawableDelegate.DelegateFactory newDelegateFactory(BitmapInfo bitmapInfo, Context context);

    byte[] serialize();
}
