package com.oplus.systemui.notification.lockscreen.capsule;

import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainer;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationCapsuleContainer$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationCapsuleContainer f$0;

    public /* synthetic */ NotificationCapsuleContainer$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        NotificationCapsuleContainer notificationCapsuleContainer = this.f$0;
        switch (i) {
            case 0:
                return NotificationCapsuleContainer.m10310$r8$lambda$45_gOOb31NfaY9oZEaBxIAZ3b8(notificationCapsuleContainer);
            case 1:
                NotificationCapsuleContainer.Companion companion = NotificationCapsuleContainer.Companion;
                return notificationCapsuleContainer.getAnimatorHelper().getChildCountFlow();
            default:
                NotificationCapsuleContainer.Companion companion2 = NotificationCapsuleContainer.Companion;
                return notificationCapsuleContainer.getAnimatorHelper().getPreChildCountFlow();
        }
    }
}
