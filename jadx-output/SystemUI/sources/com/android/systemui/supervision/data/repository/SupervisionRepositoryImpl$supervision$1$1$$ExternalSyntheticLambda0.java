package com.android.systemui.supervision.data.repository;

import android.app.supervision.SupervisionManager;
import com.android.systemui.supervision.data.repository.SupervisionRepositoryImpl$supervision$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SupervisionRepositoryImpl$supervision$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SupervisionManager f$0;
    public /* synthetic */ SupervisionRepositoryImpl$supervision$1.AnonymousClass1.SupervisionStateListener f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.unregisterSupervisionListener(this.f$1);
        return Unit.INSTANCE;
    }
}
