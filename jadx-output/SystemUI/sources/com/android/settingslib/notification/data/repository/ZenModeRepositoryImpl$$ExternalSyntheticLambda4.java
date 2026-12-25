package com.android.settingslib.notification.data.repository;

import android.content.Intent;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ZenModeRepositoryImpl$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZenModeRepositoryImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ZenModeRepositoryImpl zenModeRepositoryImpl = this.f$0;
        Intent intent = (Intent) obj;
        switch (i) {
            case 0:
                return Integer.valueOf(zenModeRepositoryImpl.notificationManager.getZenMode());
            default:
                return ZenModeRepositoryImpl.$r8$lambda$3ybux75BFysLDrYxirpOwiEE06E(zenModeRepositoryImpl, intent);
        }
    }
}
