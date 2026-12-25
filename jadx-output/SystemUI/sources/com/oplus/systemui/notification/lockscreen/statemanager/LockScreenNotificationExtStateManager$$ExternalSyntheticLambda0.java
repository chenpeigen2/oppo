package com.oplus.systemui.notification.lockscreen.statemanager;

import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class LockScreenNotificationExtStateManager$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockScreenNotificationExtStateManager f$0;

    public /* synthetic */ LockScreenNotificationExtStateManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        LockScreenNotificationExtStateManager lockScreenNotificationExtStateManager = this.f$0;
        switch (i) {
            case 0:
                LockScreenNotificationExtStateManager.Companion companion = LockScreenNotificationExtStateManager.Companion;
                LockScreenNotificationExtStateManager$$ExternalSyntheticLambda0 lockScreenNotificationExtStateManager$$ExternalSyntheticLambda0 = new LockScreenNotificationExtStateManager$$ExternalSyntheticLambda0(1);
                lockScreenNotificationExtStateManager$$ExternalSyntheticLambda0.f$0 = lockScreenNotificationExtStateManager;
                VarHandle.storeStoreFence();
                return new NotificationDisplayRectCallbackWrapper(lockScreenNotificationExtStateManager$$ExternalSyntheticLambda0);
            default:
                return ((NotificationStackScrollLayoutController) lockScreenNotificationExtStateManager.nsslController.get()).getView();
        }
    }
}
