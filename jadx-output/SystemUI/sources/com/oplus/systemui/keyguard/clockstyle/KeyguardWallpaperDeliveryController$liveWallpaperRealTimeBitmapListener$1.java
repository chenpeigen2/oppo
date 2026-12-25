package com.oplus.systemui.keyguard.clockstyle;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.preventmode.OplusPreventModeEx;
import com.oplus.posteffect.BlurBitmapFactory;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimState;
import com.oplus.systemui.keyguard.oneshot.data.OneShotState;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardWallpaperDeliveryController$liveWallpaperRealTimeBitmapListener$1 implements BlurBitmapFactory.BlurBitmapListener {
    public /* synthetic */ KeyguardWallpaperDeliveryController this$0;

    @Override // com.oplus.posteffect.BlurBitmapFactory.BlurBitmapListener
    public final void onBlurComplete(Bitmap bitmap, int i, float f, Rect rect) {
        KeyguardWallpaperDeliveryController keyguardWallpaperDeliveryController = this.this$0;
        if (((OplusPreventModeEx) keyguardWallpaperDeliveryController.oplusPreventMode.get()).isPreventModeViewShown()) {
            return;
        }
        if (((KeyguardUpdateMonitor) keyguardWallpaperDeliveryController.keyguardUpdateMonitor.get()).isKeyguardVisible$1() || keyguardWallpaperDeliveryController.isShadeLockScreenVisible()) {
            KeyguardWallpaperDeliveryController.sendBlurBitmapToClock$default(keyguardWallpaperDeliveryController, bitmap, false, null, keyguardWallpaperDeliveryController.liveWallpaperBitmapFactory, 12);
            Function0 function0 = keyguardWallpaperDeliveryController.onBlurCompleteListener;
            if (function0 != null) {
                function0.invoke();
            }
            if (bitmap != null) {
                OneShotState oneShotState = ((OneShotAnimState) keyguardWallpaperDeliveryController.oneShotAnimState.get()).getOneShotState();
                oneShotState.getClass();
                if (oneShotState == OneShotState.UNLOCK_ANIM_LAUNCHER || oneShotState == OneShotState.LOCK_ANIM_LAUNCHER) {
                    keyguardWallpaperDeliveryController.sendLiveWallpaperToSystemUiIfNeeded.invoke(bitmap);
                }
            }
        }
    }
}
