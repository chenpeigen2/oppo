package com.oplus.systemui.statusbar.phone;

import android.content.Intent;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.phone.OplusStatusBarNotificationActivityStarterEx;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCentralSurfacesExImpl$loopStartActivity$postKeyguardAction$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ Intent $intent;
    public /* synthetic */ Iterator $iterator;
    public /* synthetic */ boolean $showOverLockscreen;
    public /* synthetic */ OplusCentralSurfacesExImpl this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        NotificationActivityStarter notificationActivityStarter = this.this$0.notificationActivityStarter;
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = notificationActivityStarter instanceof StatusBarNotificationActivityStarter ? (StatusBarNotificationActivityStarter) notificationActivityStarter : null;
        if (statusBarNotificationActivityStarter == null) {
            return false;
        }
        Intent intent = this.$intent;
        Iterator<? extends Intent> it = this.$iterator;
        boolean z = this.$showOverLockscreen;
        OplusStatusBarNotificationActivityStarterEx activityStarterEx = statusBarNotificationActivityStarter.getActivityStarterEx();
        return Intrinsics.areEqual(activityStarterEx != null ? Boolean.valueOf(activityStarterEx.handleUbiquitousClickAfterKeyguardDismissed(intent, it, z, statusBarNotificationActivityStarter)) : null, Boolean.TRUE);
    }

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean willRunAnimationOnKeyguard() {
        return false;
    }
}
