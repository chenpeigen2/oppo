package com.oplus.systemui.biometrics.finger.udfps;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OnScreenFingerprintUiMech$wallpaperColorManagerCallback$1 implements OplusWallpaperColorManagerCallback {
    public /* synthetic */ OnScreenFingerprintUiMech this$0;

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public Rect getColorRect() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        return OnScreenFingerprintUiMech.access$shouldUseFpIconRect(onScreenFingerprintUiMech) ? onScreenFingerprintUiMech.getFpIconRect() : onScreenFingerprintUiMech.getBottomAreaRect();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public int getWallpaperColorScene() {
        return 1;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public /* bridge */ /* synthetic */ void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        super.onColorBitmapChanged(z, bitmap);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public final void onColorChanged(int i, boolean z) {
        KeyguardVFXController$$ExternalSyntheticOutline0.m("onColorChanged color = ", Integer.toHexString(i), "OnScreenFingerprintUiMech");
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        onScreenFingerprintUiMech.fpIconColor = i;
        onScreenFingerprintUiMech.updateFpIconColor();
    }
}
