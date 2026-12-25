package com.android.wm.shell.onehanded;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OneHandedController$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OneHandedController f$0;

    public /* synthetic */ OneHandedController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        OneHandedController oneHandedController = this.f$0;
        switch (i) {
            case 0:
                oneHandedController.startOneHanded();
                break;
            case 1:
                oneHandedController.onShortcutEnabledChanged();
                break;
            case 2:
                oneHandedController.onInit();
                break;
            case 3:
                oneHandedController.lambda$updateOneHandedEnabled$3();
                break;
            case 4:
                oneHandedController.lambda$notifyExpandNotification$1();
                break;
            case 5:
                oneHandedController.onActivatedActionChanged();
                break;
            case 6:
                oneHandedController.onEnabledSettingChanged();
                break;
            default:
                oneHandedController.onSwipeToNotificationEnabledChanged();
                break;
        }
    }
}
