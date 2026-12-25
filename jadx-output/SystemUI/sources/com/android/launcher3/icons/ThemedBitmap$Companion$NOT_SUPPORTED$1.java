package com.android.launcher3.icons;

import android.content.Context;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ThemedBitmap$Companion$NOT_SUPPORTED$1 implements ThemedBitmap {
    @Override // com.android.launcher3.icons.ThemedBitmap
    public final FastBitmapDrawableDelegate.DelegateFactory newDelegateFactory(BitmapInfo bitmapInfo, Context context) {
        return bitmapInfo.getDelegateFactory();
    }

    @Override // com.android.launcher3.icons.ThemedBitmap
    public final byte[] serialize() {
        return new byte[0];
    }
}
