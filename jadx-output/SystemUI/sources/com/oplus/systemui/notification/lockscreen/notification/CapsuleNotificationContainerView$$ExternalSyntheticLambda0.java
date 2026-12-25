package com.oplus.systemui.notification.lockscreen.notification;

import com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationContainerView;
import com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class CapsuleNotificationContainerView$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ CapsuleNotificationContainerView f$0;
    public /* synthetic */ CapsuleNotificationDataController.CapsuleNotificationInnerData f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CapsuleNotificationContainerView capsuleNotificationContainerView = this.f$0;
        CapsuleNotificationDataController.CapsuleNotificationInnerData capsuleNotificationInnerData = this.f$1;
        boolean z = this.f$2;
        CapsuleNotificationContainerView.Companion companion = CapsuleNotificationContainerView.Companion;
        capsuleNotificationContainerView.showCapsule(capsuleNotificationInnerData, z);
        return Unit.INSTANCE;
    }
}
