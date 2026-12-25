package com.oplus.systemui.statusbar.notification.collection;

import android.content.pm.PackageManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationResolverExImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NotificationResolverExImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws PackageManager.NameNotFoundException {
        NotificationResolverExImpl notificationResolverExImpl = this.f$0;
        int i = this.f$1;
        String str = this.f$2;
        int i2 = this.f$3;
        NotificationPackage notificationPackageLoadOrMergePackageFromPm$default = NotificationResolverExImpl.loadOrMergePackageFromPm$default(notificationResolverExImpl, i, str);
        if (notificationPackageLoadOrMergePackageFromPm$default != null) {
            notificationPackageLoadOrMergePackageFromPm$default.setTargetSdk(i2);
        }
        return Unit.INSTANCE;
    }
}
