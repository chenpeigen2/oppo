package com.oplus.systemui.keyguard.clockstyle;

import android.view.SurfaceControl;
import android.view.ViewTreeObserver;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.posteffect.BlurBitmapFactory;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimState;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardWallpaperDeliveryController$liveWallpaperBitmapFactoryObserver$1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ KeyguardWallpaperDeliveryController this$0;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        SurfaceControl surfaceControl = (SurfaceControl) this.this$0.getBlurSurface.invoke();
        if (surfaceControl == null || !surfaceControl.isValid()) {
            surfaceControl = null;
        }
        KeyguardWallpaperDeliveryController keyguardWallpaperDeliveryController = this.this$0;
        if (surfaceControl == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("liveWallpaperBitmapFactoryObserver: shade surfaceControl invalid, inOneShotAnimScene=", "KeyguardWallpaperDeliveryController-->", "SystemUi--Keyguard", ((OneShotAnimState) keyguardWallpaperDeliveryController.oneShotAnimState.get()).isInOneShotAnimScene());
            }
            this.this$0.releaseOrRetainLiveWallpaperBitmapFactory();
            this.this$0.currentSurfaceControlLayerID = 0;
            return;
        }
        if (!keyguardWallpaperDeliveryController.shouldEnableLiveWallpaperMixColor(null).getEnabled()) {
            this.this$0.releaseOrRetainLiveWallpaperBitmapFactory();
            return;
        }
        int layerId = surfaceControl.getLayerId();
        BlurBitmapFactory blurBitmapFactory = this.this$0.liveWallpaperBitmapFactory;
        SurfaceControl surfaceControl2 = blurBitmapFactory != null ? blurBitmapFactory.getSurfaceControl() : null;
        if (this.this$0.liveWallpaperBitmapFactory != null && this.this$0.currentSurfaceControlLayerID == layerId && surfaceControl2 != null) {
            if (surfaceControl2 == surfaceControl) {
                return;
            }
            if (surfaceControl2.isValid() && surfaceControl.isValid() && surfaceControl2.isSameSurface(surfaceControl)) {
                return;
            }
        }
        KeyguardWallpaperDeliveryController.access$createLiveWallpaperBitmapFactory(this.this$0, surfaceControl);
        this.this$0.currentSurfaceControlLayerID = layerId;
    }
}
