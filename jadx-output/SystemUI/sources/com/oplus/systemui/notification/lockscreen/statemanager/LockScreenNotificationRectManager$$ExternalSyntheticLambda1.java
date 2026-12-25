package com.oplus.systemui.notification.lockscreen.statemanager;

import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class LockScreenNotificationRectManager$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ LockScreenNotificationRectManager f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LockScreenNotificationRectManager lockScreenNotificationRectManager = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        ILockScreenExtStateController.Companion.getClass();
        if (iIntValue == 0 || iIntValue == 3) {
            LockScreenNotificationRectManager.tryRequestNewHeight$default(lockScreenNotificationRectManager, null, 3);
        }
        return Unit.INSTANCE;
    }
}
