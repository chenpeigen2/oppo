package com.oplus.compat.app;

import android.app.IWallpaperManagerCallback;
import android.app.IWallpaperManagerCallbackNative;
import android.app.WallpaperColors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
class IWallpaperManagerNative$1 extends IWallpaperManagerCallback.Stub {
    final /* synthetic */ IWallpaperManagerCallbackNative val$callback;

    public IWallpaperManagerNative$1(IWallpaperManagerCallbackNative iWallpaperManagerCallbackNative) {
        this.val$callback = iWallpaperManagerCallbackNative;
    }

    public void onWallpaperChanged() {
        this.val$callback.onWallpaperChanged();
    }

    public void onWallpaperColorsChanged(WallpaperColors wallpaperColors, int i, int i2) {
        this.val$callback.onWallpaperColorsChanged(wallpaperColors, i, i2);
    }
}
