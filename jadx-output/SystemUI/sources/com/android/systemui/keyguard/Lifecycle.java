package com.android.systemui.keyguard;

import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class Lifecycle {
    public final CopyOnWriteArrayList mObservers = new CopyOnWriteArrayList();

    public final void addObserver(Object obj) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.mObservers;
        Objects.requireNonNull(obj);
        copyOnWriteArrayList.add(obj);
    }

    public final void dispatch(BiConsumer biConsumer, Object obj) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.mObservers;
        Lifecycle$$ExternalSyntheticLambda0 lifecycle$$ExternalSyntheticLambda0 = new Lifecycle$$ExternalSyntheticLambda0();
        lifecycle$$ExternalSyntheticLambda0.f$0 = biConsumer;
        lifecycle$$ExternalSyntheticLambda0.f$1 = obj;
        VarHandle.storeStoreFence();
        copyOnWriteArrayList.forEach(lifecycle$$ExternalSyntheticLambda0);
    }

    public final void removeObserver(Object obj) {
        this.mObservers.remove(obj);
    }

    public final void dispatch(Consumer consumer) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.mObservers;
        Lifecycle$$ExternalSyntheticLambda3 lifecycle$$ExternalSyntheticLambda3 = new Lifecycle$$ExternalSyntheticLambda3();
        lifecycle$$ExternalSyntheticLambda3.f$0 = consumer;
        VarHandle.storeStoreFence();
        copyOnWriteArrayList.forEach(lifecycle$$ExternalSyntheticLambda3);
    }
}
