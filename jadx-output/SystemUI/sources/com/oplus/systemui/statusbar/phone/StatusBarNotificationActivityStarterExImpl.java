package com.oplus.systemui.statusbar.phone;

import android.content.Context;
import android.os.Handler;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarterEx;
import com.oplusos.systemui.common.utils.Util;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarNotificationActivityStarterExImpl extends StatusBarNotificationActivityStarterEx {
    public static final Companion Companion = new Companion();
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public StatusBarNotificationActivityStarterExImpl(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarterEx
    public void collapseOnMainThread(boolean z, Handler handler, Runnable runnable) {
        if (!z || (Util.isLandscape(this.context) && !DeviceStateController.getInstance().isOpenOrHalfOpen())) {
            handler.postDelayed(runnable, 50L);
        }
    }
}
