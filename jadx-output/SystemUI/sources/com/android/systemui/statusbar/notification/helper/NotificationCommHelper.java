package com.android.systemui.statusbar.notification.helper;

import android.util.Log;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationCommHelper {
    private static final String TAG = "NotificationCommHelper";
    public boolean isKeyguardShowing;
    public boolean isLastKeyguardShowing;
    public long lastGoKeyguardTime;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new NotificationCommHelper$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final NotificationCommHelper getInstance() {
            return (NotificationCommHelper) NotificationCommHelper.instance$delegate.getValue();
        }
    }

    public final long getLastGoKeyguardTime() {
        return this.lastGoKeyguardTime;
    }

    public final void setKeyguardShowing(boolean z) {
        this.isKeyguardShowing = z;
        updateLastGoKeyguardTime();
    }

    public final void setLastGoKeyguardTime(long j) {
        this.lastGoKeyguardTime = j;
    }

    public final void updateLastGoKeyguardTime() {
        boolean z = this.isKeyguardShowing;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("updateLastGoKeyguardTime showing=", ",lastKeyguardShowing=", "NotificationCommHelper-->", z, this.isLastKeyguardShowing));
        }
        if (this.isLastKeyguardShowing != z) {
            this.isLastKeyguardShowing = z;
            this.lastGoKeyguardTime = z ? System.currentTimeMillis() : Long.MAX_VALUE;
        }
    }
}
