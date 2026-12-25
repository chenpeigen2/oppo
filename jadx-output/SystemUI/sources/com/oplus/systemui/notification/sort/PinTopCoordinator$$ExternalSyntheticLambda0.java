package com.oplus.systemui.notification.sort;

import com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManage;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PinTopCoordinator$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ PinTopCoordinator f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PinTopCoordinator pinTopCoordinator = this.f$0;
        PinTopCoordinator$userPinTopNotifSectioner$2$1 pinTopCoordinator$userPinTopNotifSectioner$2$1 = new PinTopCoordinator$userPinTopNotifSectioner$2$1("Pintop(User)", 18);
        pinTopCoordinator$userPinTopNotifSectioner$2$1.notificationTopListManage = NotificationTopListManage.Companion.newInstance(pinTopCoordinator.context);
        return pinTopCoordinator$userPinTopNotifSectioner$2$1;
    }
}
