package com.oplus.systemui.notification.icdf;

import android.util.Log;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.feature.NotificationFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class IcdfHeadsUpDecisionRecorder {
    public static final Companion Companion = new Companion();
    private static final String TAG = "IcdfHeadsUpRecorder";
    private final IcdfHeadsUpDecisionCache cache;
    private final KeyguardStateController keyguardStateController;
    private final StatusBarStateController statusBarStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public IcdfHeadsUpDecisionRecorder(IcdfHeadsUpDecisionCache icdfHeadsUpDecisionCache, StatusBarStateController statusBarStateController, KeyguardStateController keyguardStateController) {
        this.cache = icdfHeadsUpDecisionCache;
        this.statusBarStateController = statusBarStateController;
        this.keyguardStateController = keyguardStateController;
    }

    public final void clearAll() {
        this.cache.clear();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "IcdfHeadsUpRecorder-->clearAll peek decision cache");
        }
    }

    public final void recordIfAwake(boolean z, NotificationEntry notificationEntry) {
        NotificationFeatureOption.INSTANCE.getClass();
        if (!NotificationFeatureOption.isPcSynergyEnable || this.statusBarStateController.isDozing() || this.statusBarStateController.getState() == 1 || ((KeyguardStateControllerImpl) this.keyguardStateController).mShowing || this.statusBarStateController.getState() != 0) {
            return;
        }
        this.cache.put(notificationEntry.getKey(), z);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0.m("record phone peek decision=", " for ", NotificationUtilsKt.getLogKeyNonNull(notificationEntry), z, "IcdfHeadsUpRecorder-->"));
        }
    }
}
