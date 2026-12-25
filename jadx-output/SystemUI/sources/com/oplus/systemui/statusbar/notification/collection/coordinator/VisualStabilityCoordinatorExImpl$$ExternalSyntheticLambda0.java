package com.oplus.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class VisualStabilityCoordinatorExImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NotifStabilityManager f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            this.f$1.invalidateList("after heads up animating away invalidate");
            Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
