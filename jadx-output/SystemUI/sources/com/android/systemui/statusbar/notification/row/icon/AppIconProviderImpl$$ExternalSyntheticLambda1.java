package com.android.systemui.statusbar.notification.row.icon;

import android.os.UserHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AppIconProviderImpl$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AppIconProviderImpl f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ UserHandle f$2;

    public /* synthetic */ AppIconProviderImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                AppIconProviderImpl appIconProviderImpl = this.f$0;
                return appIconProviderImpl.fetchAppIconBitmapInfo(appIconProviderImpl.getStandardIconFactory(), this.f$1, this.f$2);
            default:
                AppIconProviderImpl appIconProviderImpl2 = this.f$0;
                return appIconProviderImpl2.fetchAppIconBitmapInfo(appIconProviderImpl2.getSkeletonIconFactory(), this.f$1, this.f$2);
        }
    }
}
