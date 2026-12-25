package com.oplus.systemui.notification.lockscreen.lightos;

import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainerControllerImpl;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class CapsuleLightOSManager$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CapsuleLightOSManager f$0;

    public /* synthetic */ CapsuleLightOSManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        CapsuleLightOSManager capsuleLightOSManager = this.f$0;
        switch (i) {
            case 0:
                return ((NotificationStackScrollLayoutController) capsuleLightOSManager.stackNSSLController.get()).getView();
            default:
                return ((NotificationCapsuleContainerControllerImpl) capsuleLightOSManager.capsuleNSSLController.get()).getView();
        }
    }
}
