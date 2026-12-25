package com.android.systemui.wallpapers;

import android.hardware.display.DisplayManager;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractorImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WallpaperPresentationManager$displayListener$1 implements DisplayManager.DisplayListener {
    public /* synthetic */ WallpaperPresentationManager this$0;

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        OplusKeyguardCtrl$$ExternalSyntheticOutline0.m("onDisplayChanged: changedDisplayId=", i, this.this$0.display.getDisplayId(), ", thisDisplayId=", DisplayWallpaperPresentationInteractorImpl.TAG);
        if (i != this.this$0.display.getDisplayId()) {
            return;
        }
        WallpaperPresentationManager.access$recreatePcCastPresentationIfMetricsChanged(this.this$0);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
