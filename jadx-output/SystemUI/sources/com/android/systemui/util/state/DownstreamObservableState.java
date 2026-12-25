package com.android.systemui.util.state;

import androidx.compose.material.ripple.Ripple_androidKt$$ExternalSyntheticOutline0;
import com.android.systemui.util.ListenerSet;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class DownstreamObservableState implements ObservableState {
    private SubscribedValue subscribedValue;
    private final ListenerSet subscriptions = new ListenerSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class SubscribedValue {
        private final DisposableHandle disposableHandle;
        public Object value;

        public SubscribedValue(Object obj, DisposableHandle disposableHandle) {
            this.value = obj;
            this.disposableHandle = disposableHandle;
        }

        public final DisposableHandle component2() {
            return this.disposableHandle;
        }

        public final SubscribedValue copy(Object obj, DisposableHandle disposableHandle) {
            return new SubscribedValue(obj, disposableHandle);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SubscribedValue)) {
                return false;
            }
            SubscribedValue subscribedValue = (SubscribedValue) obj;
            return Intrinsics.areEqual(this.value, subscribedValue.value) && Intrinsics.areEqual(this.disposableHandle, subscribedValue.disposableHandle);
        }

        public final DisposableHandle getDisposableHandle() {
            return this.disposableHandle;
        }

        public final Object getValue() {
            return this.value;
        }

        public final int hashCode() {
            Object obj = this.value;
            return this.disposableHandle.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
        }

        public final void setValue(Object obj) {
            this.value = obj;
        }

        public String toString() {
            return "SubscribedValue(value=" + this.value + ", disposableHandle=" + this.disposableHandle + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.state.DownstreamObservableState$observe$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass2 implements DisposableHandle {
        public /* synthetic */ Subscription $subscription;
        public /* synthetic */ DownstreamObservableState this$0;

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            DisposableHandle disposableHandle;
            DownstreamObservableState downstreamObservableState = this.this$0;
            downstreamObservableState.subscriptions.remove(this.$subscription);
            if (downstreamObservableState.subscriptions.isEmpty()) {
                SubscribedValue subscribedValue = downstreamObservableState.subscribedValue;
                if (subscribedValue != null && (disposableHandle = subscribedValue.getDisposableHandle()) != null) {
                    disposableHandle.dispose();
                }
                downstreamObservableState.subscribedValue = null;
            }
        }
    }

    public static Unit $r8$lambda$FVW9VBCLxmzGOVmHjOf9aHBhDl0(DownstreamObservableState downstreamObservableState, Object obj) {
        SubscribedValue subscribedValue = downstreamObservableState.subscribedValue;
        if (subscribedValue == null) {
            return Unit.INSTANCE;
        }
        if (!Intrinsics.areEqual(subscribedValue.getValue(), obj)) {
            subscribedValue.setValue(obj);
            Iterator<E> it = downstreamObservableState.subscriptions.iterator();
            while (it.hasNext()) {
                ((Subscription) it.next()).getObserver().invoke(downstreamObservableState.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.util.state.ObservableState
    public final Object getValue() {
        SubscribedValue subscribedValue = this.subscribedValue;
        return subscribedValue != null ? subscribedValue.getValue() : pollValue();
    }

    @Override // com.android.systemui.util.state.ObservableState
    public final DisposableHandle observe(boolean z, Function1 function1) {
        if (this.subscribedValue == null) {
            Object objPollValue = pollValue();
            DownstreamObservableState$$ExternalSyntheticLambda0 downstreamObservableState$$ExternalSyntheticLambda0 = new DownstreamObservableState$$ExternalSyntheticLambda0();
            downstreamObservableState$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.subscribedValue = new SubscribedValue(objPollValue, subscribeUpstream(downstreamObservableState$$ExternalSyntheticLambda0));
        }
        Subscription subscription = new Subscription(function1);
        this.subscriptions.addIfAbsent(subscription);
        if (z) {
            function1.invoke(getValue());
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$subscription = subscription;
        VarHandle.storeStoreFence();
        return anonymousClass2;
    }

    public abstract Object pollValue();

    public abstract DisposableHandle subscribeUpstream(Function1 function1);

    public String toString() {
        return Ripple_androidKt$$ExternalSyntheticOutline0.m(getValue(), "DownstreamObservableState(", ")");
    }
}
