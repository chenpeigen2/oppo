package com.oplus.systemui.statusbar.phone;

import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.phone.OplusStatusBarNotificationActivityStarterEx;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import com.android.systemui.statusbar.phone.UbiquitousClickAfterDismissedParams;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusCentralSurfacesExImpl$startTypeAction$postKeyguardAction$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ boolean $animate;
    public /* synthetic */ UbiquitousClickAfterDismissedParams $params;
    public /* synthetic */ boolean $showOverLockscreen;
    public /* synthetic */ OplusCentralSurfacesExImpl this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        NotificationActivityStarter notificationActivityStarter = this.this$0.notificationActivityStarter;
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = notificationActivityStarter instanceof StatusBarNotificationActivityStarter ? (StatusBarNotificationActivityStarter) notificationActivityStarter : null;
        if (statusBarNotificationActivityStarter == null) {
            return false;
        }
        UbiquitousClickAfterDismissedParams ubiquitousClickAfterDismissedParams = this.$params;
        boolean z = this.$animate;
        boolean z2 = this.$showOverLockscreen;
        OplusStatusBarNotificationActivityStarterEx activityStarterEx = statusBarNotificationActivityStarter.getActivityStarterEx();
        return Intrinsics.areEqual(activityStarterEx != null ? Boolean.valueOf(activityStarterEx.handleUbiquitousClickAfterKeyguardDismissed(ubiquitousClickAfterDismissedParams, z, z2)) : null, Boolean.TRUE);
    }

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean willRunAnimationOnKeyguard() {
        return this.$animate;
    }
}
