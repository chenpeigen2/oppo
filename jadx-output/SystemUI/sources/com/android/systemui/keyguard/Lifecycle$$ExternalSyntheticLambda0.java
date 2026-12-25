package com.android.systemui.keyguard;

import com.android.app.tracing.TraceUtils;
import java.lang.invoke.VarHandle;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class Lifecycle$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ BiConsumer f$0;
    public /* synthetic */ Object f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        BiConsumer biConsumer = this.f$0;
        Object obj2 = this.f$1;
        Lifecycle$$ExternalSyntheticLambda1 lifecycle$$ExternalSyntheticLambda1 = new Lifecycle$$ExternalSyntheticLambda1(0);
        lifecycle$$ExternalSyntheticLambda1.f$0 = biConsumer;
        VarHandle.storeStoreFence();
        Lifecycle$$ExternalSyntheticLambda2 lifecycle$$ExternalSyntheticLambda2 = new Lifecycle$$ExternalSyntheticLambda2();
        lifecycle$$ExternalSyntheticLambda2.f$0 = biConsumer;
        lifecycle$$ExternalSyntheticLambda2.f$1 = obj;
        lifecycle$$ExternalSyntheticLambda2.f$2 = obj2;
        VarHandle.storeStoreFence();
        TraceUtils.trace(lifecycle$$ExternalSyntheticLambda1, lifecycle$$ExternalSyntheticLambda2);
    }
}
