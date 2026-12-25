package com.android.systemui.common.data.repository;

import android.os.UserHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class PackageChangeRepositoryImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ PackageChangeRepositoryImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f$0.monitorFactory.create(UserHandle.ALL);
    }
}
