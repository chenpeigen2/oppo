package com.oplus.systemui.colorextraction;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusSysuiColorExtractorExImpl$mWallpaperColorObserver$1 implements OplusWallpaperColorManagerCallback {
    public /* synthetic */ OplusSysuiColorExtractorExImpl this$0;

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public /* bridge */ /* synthetic */ Rect getColorRect() {
        return super.getColorRect();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public /* bridge */ /* synthetic */ int getWallpaperColorScene() {
        return super.getWallpaperColorScene();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public /* bridge */ /* synthetic */ void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        super.onColorBitmapChanged(z, bitmap);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public final void onColorChanged(int i, boolean z) {
        OplusSysuiColorExtractorExImpl.access$applyColors(this.this$0, z);
    }
}
