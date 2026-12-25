package com.oplus.systemui.keyguard.domain.interactor;

import android.os.Build;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.domain.interactor.OplusKeyguardKeyEventInteractorEx;
import com.android.systemui.statusbar.notification.collection.NotifCollectionEx;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardKeyEventInteractorExImpl extends OplusKeyguardKeyEventInteractorEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyguardKeyEventInteractorExImpl";
    private final KeyguardStateController keyguardStateController;
    private final NotifCollectionEx notifCollectionEx;
    private final SystemClock systemClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public OplusKeyguardKeyEventInteractorExImpl(NotifCollectionEx notifCollectionEx, KeyguardStateController keyguardStateController, SystemClock systemClock) {
        this.notifCollectionEx = notifCollectionEx;
        this.keyguardStateController = keyguardStateController;
        this.systemClock = systemClock;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.OplusKeyguardKeyEventInteractorEx
    public final void onMenuKeyUnlock() {
        boolean z = Build.IS_DEBUGGABLE;
        boolean z2 = ((KeyguardStateControllerImpl) this.keyguardStateController).mSecure;
        ((SystemClockImpl) this.systemClock).getClass();
        boolean z3 = android.os.SystemClock.elapsedRealtime() <= 900000;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusKeyguardKeyEventInteractorExImpl-->", "SystemUi--Keyguard", TextFieldImplKt$$ExternalSyntheticOutline0.m("shouldClearNotificationsForMemoryGtest isDebuggable=", " isMethodSecure=", " withinBootWindow=", z, z2), z3);
        }
        if (z && !z2 && z3) {
            this.notifCollectionEx.clearAllNotifications();
        }
    }
}
