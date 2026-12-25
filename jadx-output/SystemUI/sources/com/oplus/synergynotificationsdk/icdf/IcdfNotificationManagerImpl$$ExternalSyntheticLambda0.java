package com.oplus.synergynotificationsdk.icdf;

import com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class IcdfNotificationManagerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ IcdfNotificationManagerImpl.CallBack f$0;
    public /* synthetic */ IcdfNotificationManagerImpl.Invoker f$1;

    public /* synthetic */ IcdfNotificationManagerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                IcdfNotificationManagerImpl.icdfDeleteNotification$lambda$4$lambda$3(this.f$0, (IcdfNotificationManagerImpl$icdfDeleteNotification$1$iv$1) this.f$1);
                break;
            case 1:
                IcdfNotificationManagerImpl.icdfUpdateRankingMap$lambda$2$lambda$1(this.f$0, (IcdfNotificationManagerImpl$icdfUpdateRankingMap$1$iv$1) this.f$1);
                break;
            case 2:
                IcdfNotificationManagerImpl.icdfAddNotification$lambda$6$lambda$5(this.f$0, (IcdfNotificationManagerImpl$icdfAddNotification$1$iv$1) this.f$1);
                break;
            default:
                IcdfNotificationManagerImpl.icdfError$lambda$8$lambda$7(this.f$0, (IcdfNotificationManagerImpl$icdfError$1$iv$1) this.f$1);
                break;
        }
    }
}
