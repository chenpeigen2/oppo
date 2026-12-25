package com.oplus.systemui.keyguard.wallpaper;

import android.graphics.Bitmap;
import android.graphics.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface OplusWallpaperColorManagerCallback {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    default Rect getColorRect() {
        return null;
    }

    default int getWallpaperColorScene() {
        return 0;
    }

    default void onColorBitmapChanged(boolean z, Bitmap bitmap) {
    }

    default void onColorChanged(int i, boolean z) {
    }

    default void onStartDealingWithWallpaper() {
    }

    default boolean preferEarlyBitmapDelivery() {
        return false;
    }
}
