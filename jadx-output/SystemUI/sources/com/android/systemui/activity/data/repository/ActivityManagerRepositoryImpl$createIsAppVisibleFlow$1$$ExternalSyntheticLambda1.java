package com.android.systemui.activity.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ ActivityManagerRepositoryImpl f$0;
    public /* synthetic */ ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ActivityManagerRepositoryImpl activityManagerRepositoryImpl = this.f$0;
        activityManagerRepositoryImpl.activityManager.removeOnUidImportanceListener(this.f$1);
        return Unit.INSTANCE;
    }
}
