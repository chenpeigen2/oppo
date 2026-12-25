package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class SharedNotificationContainerBinder$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SharedNotificationContainerBinder$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((SharedNotificationContainerViewModel) obj2).notificationStackChanged();
                return Unit.INSTANCE;
            default:
                SharedNotificationContainerBinder sharedNotificationContainerBinder = (SharedNotificationContainerBinder) obj2;
                return Float.valueOf(sharedNotificationContainerBinder.notificationStackSizeCalculator.computeHeight(sharedNotificationContainerBinder.controller.getView(), ((Integer) obj).intValue(), sharedNotificationContainerBinder.controller.getShelfHeight(), "getStackAbsoluteBottomOnLockscreen"));
        }
    }
}
