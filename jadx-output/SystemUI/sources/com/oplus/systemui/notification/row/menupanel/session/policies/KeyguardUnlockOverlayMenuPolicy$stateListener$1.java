package com.oplus.systemui.notification.row.menupanel.session.policies;

import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionController$startWatching$sink$1;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardUnlockOverlayMenuPolicy$stateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ KeyguardUnlockOverlayMenuPolicy this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        KeyguardUnlockOverlayMenuPolicy keyguardUnlockOverlayMenuPolicy = this.this$0;
        if (i != 2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "KeyguardUnlockOverlayMenuPolicy-->onStateChanged SHADE_LOCKED");
            }
            OverlayMenuInterruptSink overlayMenuInterruptSink = keyguardUnlockOverlayMenuPolicy.sink;
            if (overlayMenuInterruptSink != null) {
                ((OverlayMenuSessionController$startWatching$sink$1) overlayMenuInterruptSink).interrupt(Bundler$$ExternalSyntheticOutline0.m(keyguardUnlockOverlayMenuPolicy.getId(), ":hostLockscreen"));
            }
        }
    }
}
