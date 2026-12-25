package com.oplus.systemui.keyguard.clockstyle;

import android.util.Log;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimState;
import com.oplus.systemui.keyguard.oneshot.data.OneShotState;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OneShotWallpaperLayerCapture$idleCheck$1 implements Runnable {
    public /* synthetic */ OneShotWallpaperLayerCapture this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OneShotState oneShotState = ((OneShotAnimState) this.this$0.oneShotAnimStateLazy.get()).getOneShotState();
        if (oneShotState == OneShotState.IDLE) {
            KgdLogUtil.i("OneShotWallpaperLayerCapture", "wallpaperCaptureIdleCheck: state=IDLE, stop after presented");
            OneShotWallpaperLayerCapture.access$stopAfterPresented(this.this$0, "wallpaperCaptureIdleCheck");
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OneShotWallpaperLayerCapture-->".concat("wallpaperCaptureIdleCheck: state=" + oneShotState + ", recheck"));
        }
        this.this$0.mainHandler.postDelayed(this, 1000L);
    }
}
