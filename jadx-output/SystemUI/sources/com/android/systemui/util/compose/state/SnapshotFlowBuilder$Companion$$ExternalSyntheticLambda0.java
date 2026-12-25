package com.android.systemui.util.compose.state;

import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SnapshotFlowBuilder$Companion$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ExecutorService f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.shutdown();
        return Unit.INSTANCE;
    }
}
