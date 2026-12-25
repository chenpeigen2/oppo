package com.android.systemui.keyguard.helper;

import android.graphics.Bitmap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface ColorChangeCallback {
    default void onColorBitmapChanged(boolean z, Bitmap bitmap) {
    }

    void onColorChanged(int i, boolean z);
}
