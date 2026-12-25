package com.android.systemui.keyguard;

import com.android.app.tracing.TraceUtils;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class Lifecycle$$ExternalSyntheticLambda3 implements Consumer {
    public /* synthetic */ Consumer f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Consumer consumer = this.f$0;
        Lifecycle$$ExternalSyntheticLambda1 lifecycle$$ExternalSyntheticLambda1 = new Lifecycle$$ExternalSyntheticLambda1(1);
        lifecycle$$ExternalSyntheticLambda1.f$0 = consumer;
        VarHandle.storeStoreFence();
        Lifecycle$$ExternalSyntheticLambda5 lifecycle$$ExternalSyntheticLambda5 = new Lifecycle$$ExternalSyntheticLambda5();
        lifecycle$$ExternalSyntheticLambda5.f$0 = consumer;
        lifecycle$$ExternalSyntheticLambda5.f$1 = obj;
        VarHandle.storeStoreFence();
        TraceUtils.trace(lifecycle$$ExternalSyntheticLambda1, lifecycle$$ExternalSyntheticLambda5);
    }
}
