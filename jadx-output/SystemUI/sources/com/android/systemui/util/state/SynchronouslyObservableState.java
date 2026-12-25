package com.android.systemui.util.state;

import androidx.compose.material.ripple.Ripple_androidKt$$ExternalSyntheticOutline0;
import com.android.systemui.util.ListenerSet;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SynchronouslyObservableState implements ObservableState {
    private final ListenerSet subscriptions = new ListenerSet();
    public Object value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.state.SynchronouslyObservableState$observe$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements DisposableHandle {
        public /* synthetic */ Subscription $subscription;
        public /* synthetic */ SynchronouslyObservableState this$0;

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            this.this$0.subscriptions.remove(this.$subscription);
        }
    }

    public SynchronouslyObservableState(Object obj) {
        this.value = obj;
    }

    @Override // com.android.systemui.util.state.ObservableState
    public Object getValue() {
        return this.value;
    }

    @Override // com.android.systemui.util.state.ObservableState
    public DisposableHandle observe(boolean z, Function1 function1) {
        Subscription subscription = new Subscription(function1);
        this.subscriptions.addIfAbsent(subscription);
        if (z) {
            function1.invoke(getValue());
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$subscription = subscription;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public void setValue(Object obj) {
        if (Intrinsics.areEqual(this.value, obj)) {
            return;
        }
        this.value = obj;
        Iterator<E> it = this.subscriptions.iterator();
        while (it.hasNext()) {
            ((Subscription) it.next()).getObserver().invoke(obj);
        }
    }

    public String toString() {
        return Ripple_androidKt$$ExternalSyntheticOutline0.m(getValue(), "SynchronouslyObservableState(", ")");
    }
}
