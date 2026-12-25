package com.android.systemui.shade;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationShadeWindowControllerImpl f$0;

    public /* synthetic */ NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = this.f$0;
        Boolean bool = (Boolean) obj;
        switch (i) {
            case 0:
                notificationShadeWindowControllerImpl.onShadeOrQsExpanded(bool);
                break;
            case 1:
                OplusNotificationShadeWindowControllerEx oplusNotificationShadeWindowControllerEx = (OplusNotificationShadeWindowControllerEx) notificationShadeWindowControllerImpl.mExt.get();
                NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
                oplusNotificationShadeWindowControllerEx.restrainNavigationBarInvertColor(notificationShadeWindowState.qsExpanded, bool.booleanValue());
                notificationShadeWindowState.qsExpanded = bool.booleanValue();
                notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
                break;
            case 2:
                notificationShadeWindowControllerImpl.onCommunalVisibleChanged(bool);
                break;
            case 3:
                NotificationShadeWindowState notificationShadeWindowState2 = notificationShadeWindowControllerImpl.mCurrentState;
                notificationShadeWindowState2.launchingActivityFromWidget = bool.booleanValue();
                notificationShadeWindowControllerImpl.apply(notificationShadeWindowState2);
                break;
            case 4:
                notificationShadeWindowControllerImpl.setIsAnimatingGoneToAod(bool.booleanValue());
                break;
            case 5:
                notificationShadeWindowControllerImpl.onIsOnOrGoingToDreamChanged(bool);
                break;
            default:
                notificationShadeWindowControllerImpl.setKeyguardOccluded(bool.booleanValue());
                break;
        }
    }
}
