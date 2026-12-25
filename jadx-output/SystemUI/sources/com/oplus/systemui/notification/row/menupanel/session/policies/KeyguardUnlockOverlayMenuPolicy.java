package com.oplus.systemui.notification.row.menupanel.session.policies;

import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuGateResult;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuHost;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuInterruptSink;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPhase;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy;
import com.oplus.systemui.notification.row.menupanel.session.OverlayMenuSessionContext;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardUnlockOverlayMenuPolicy implements OverlayMenuPolicy {
    private static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardUnlockOverlayMenuPolicy";
    private final String id = "keyguard_unlock";
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public boolean listening;
    private OverlayMenuInterruptSink sink;
    private final KeyguardUnlockOverlayMenuPolicy$stateListener$1 stateListener;
    private final StatusBarStateController statusBarStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public KeyguardUnlockOverlayMenuPolicy(StatusBarStateController statusBarStateController, KeyguardUpdateMonitor keyguardUpdateMonitor) {
        this.statusBarStateController = statusBarStateController;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        KeyguardUnlockOverlayMenuPolicy$stateListener$1 keyguardUnlockOverlayMenuPolicy$stateListener$1 = new KeyguardUnlockOverlayMenuPolicy$stateListener$1();
        keyguardUnlockOverlayMenuPolicy$stateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.stateListener = keyguardUnlockOverlayMenuPolicy$stateListener$1;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public boolean appliesTo(OverlayMenuSessionContext overlayMenuSessionContext) {
        return overlayMenuSessionContext.getHost() == OverlayMenuHost.LOCKSCREEN && !this.keyguardUpdateMonitor.mKeyguardOccluded;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public OverlayMenuGateResult canAllowShow(OverlayMenuSessionContext overlayMenuSessionContext) {
        return ((overlayMenuSessionContext.getPhase() == OverlayMenuPhase.AFTER_WAIT || overlayMenuSessionContext.getPhase() == OverlayMenuPhase.BEFORE_ADD_VIEW) && this.statusBarStateController.getState() != 2) ? new OverlayMenuGateResult.Deny(Bundler$$ExternalSyntheticOutline0.m(getId(), ":not SHADE_LOCKED")) : OverlayMenuGateResult.Allow.INSTANCE;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public String getId() {
        return this.id;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public void startWatching(OverlayMenuSessionContext overlayMenuSessionContext, OverlayMenuInterruptSink overlayMenuInterruptSink) {
        this.sink = overlayMenuInterruptSink;
        if (this.listening) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            KeyguardService$$ExternalSyntheticOutline0.m(this.statusBarStateController.getState(), "startWatching ", "KeyguardUnlockOverlayMenuPolicy-->", "SystemUi--Notification");
        }
        this.statusBarStateController.addCallback(this.stateListener);
        this.listening = true;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "KeyguardUnlockOverlayMenuPolicy-->listen panel SHADE");
        }
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPolicy
    public final void stopWatching() {
        if (this.listening) {
            this.statusBarStateController.removeCallback(this.stateListener);
            this.sink = null;
            this.listening = false;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "KeyguardUnlockOverlayMenuPolicy-->stop listen panel SHADE");
            }
        }
    }
}
