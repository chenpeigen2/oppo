package com.android.systemui.util.state;

import androidx.compose.material.ripple.Ripple_androidKt$$ExternalSyntheticOutline0;
import com.android.systemui.util.kotlin.DisposableHandles;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ObservableStateKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.state.ObservableStateKt$observableStateOf$1, reason: invalid class name and case insensitive filesystem */
    public final class C17591 implements ObservableState {
        public /* synthetic */ Object $value;
        public Object value;

        @Override // com.android.systemui.util.state.ObservableState
        public Object getValue() {
            return this.value;
        }

        @Override // com.android.systemui.util.state.ObservableState
        public final DisposableHandle observe(boolean z, Function1 function1) {
            if (z) {
                function1.invoke(this.$value);
            }
            return ObservableStateKt$observableStateOf$1$observe$1.INSTANCE;
        }

        public final String toString() {
            return Ripple_androidKt$$ExternalSyntheticOutline0.m(this.$value, "observableStateOf(", ")");
        }
    }

    public static final <U1, U2, R> ObservableState combine(final ObservableState observableState, final ObservableState observableState2, final Function2 function2) {
        return new DownstreamObservableState() { // from class: com.android.systemui.util.state.ObservableStateKt.combine.1
            @Override // com.android.systemui.util.state.DownstreamObservableState
            public final Object pollValue() {
                return function2.invoke(observableState.getValue(), observableState2.getValue());
            }

            @Override // com.android.systemui.util.state.DownstreamObservableState
            public final DisposableHandle subscribeUpstream(Function1 function1) {
                DisposableHandles disposableHandles = new DisposableHandles();
                ObservableStateKt$combine$1$$ExternalSyntheticLambda0 observableStateKt$combine$1$$ExternalSyntheticLambda0 = new ObservableStateKt$combine$1$$ExternalSyntheticLambda0(0);
                observableStateKt$combine$1$$ExternalSyntheticLambda0.f$0 = function1;
                Function2 function22 = function2;
                observableStateKt$combine$1$$ExternalSyntheticLambda0.f$1 = function22;
                ObservableState observableState3 = observableState2;
                observableStateKt$combine$1$$ExternalSyntheticLambda0.f$2 = observableState3;
                VarHandle.storeStoreFence();
                ObservableState observableState4 = observableState;
                disposableHandles.add(observableState4.observe(false, observableStateKt$combine$1$$ExternalSyntheticLambda0));
                ObservableStateKt$combine$1$$ExternalSyntheticLambda0 observableStateKt$combine$1$$ExternalSyntheticLambda02 = new ObservableStateKt$combine$1$$ExternalSyntheticLambda0(1);
                observableStateKt$combine$1$$ExternalSyntheticLambda02.f$0 = function1;
                observableStateKt$combine$1$$ExternalSyntheticLambda02.f$1 = function22;
                observableStateKt$combine$1$$ExternalSyntheticLambda02.f$2 = observableState4;
                VarHandle.storeStoreFence();
                disposableHandles.add(observableState3.observe(false, observableStateKt$combine$1$$ExternalSyntheticLambda02));
                return disposableHandles;
            }
        };
    }

    public static final <T, R> ObservableState map(final ObservableState observableState, final Function1 function1) {
        return new DownstreamObservableState() { // from class: com.android.systemui.util.state.ObservableStateKt.map.1
            @Override // com.android.systemui.util.state.DownstreamObservableState
            public final Object pollValue() {
                return function1.invoke(observableState.getValue());
            }

            @Override // com.android.systemui.util.state.DownstreamObservableState
            public final DisposableHandle subscribeUpstream(Function1 function12) {
                ObservableStateKt$map$1$$ExternalSyntheticLambda0 observableStateKt$map$1$$ExternalSyntheticLambda0 = new ObservableStateKt$map$1$$ExternalSyntheticLambda0();
                observableStateKt$map$1$$ExternalSyntheticLambda0.f$0 = function12;
                observableStateKt$map$1$$ExternalSyntheticLambda0.f$1 = function1;
                VarHandle.storeStoreFence();
                return observableState.observe(false, observableStateKt$map$1$$ExternalSyntheticLambda0);
            }
        };
    }

    public static final <T> ObservableState observableStateOf(T t) {
        C17591 c17591 = new C17591();
        c17591.$value = t;
        c17591.value = t;
        VarHandle.storeStoreFence();
        return c17591;
    }

    public static final <U1, U2, U3, R> ObservableState combine(final ObservableState observableState, final ObservableState observableState2, final ObservableState observableState3, final Function3 function3) {
        return new DownstreamObservableState() { // from class: com.android.systemui.util.state.ObservableStateKt.combine.2
            @Override // com.android.systemui.util.state.DownstreamObservableState
            public final Object pollValue() {
                return function3.invoke(observableState.getValue(), observableState2.getValue(), observableState3.getValue());
            }

            @Override // com.android.systemui.util.state.DownstreamObservableState
            public final DisposableHandle subscribeUpstream(Function1 function1) {
                DisposableHandles disposableHandles = new DisposableHandles();
                ObservableStateKt$combine$2$$ExternalSyntheticLambda0 observableStateKt$combine$2$$ExternalSyntheticLambda0 = new ObservableStateKt$combine$2$$ExternalSyntheticLambda0(0);
                observableStateKt$combine$2$$ExternalSyntheticLambda0.f$0 = function1;
                Function3 function32 = function3;
                observableStateKt$combine$2$$ExternalSyntheticLambda0.f$1 = function32;
                ObservableState observableState4 = observableState2;
                observableStateKt$combine$2$$ExternalSyntheticLambda0.f$2 = observableState4;
                ObservableState observableState5 = observableState3;
                observableStateKt$combine$2$$ExternalSyntheticLambda0.f$3 = observableState5;
                VarHandle.storeStoreFence();
                ObservableState observableState6 = observableState;
                disposableHandles.add(observableState6.observe(false, observableStateKt$combine$2$$ExternalSyntheticLambda0));
                ObservableStateKt$combine$2$$ExternalSyntheticLambda0 observableStateKt$combine$2$$ExternalSyntheticLambda02 = new ObservableStateKt$combine$2$$ExternalSyntheticLambda0(1);
                observableStateKt$combine$2$$ExternalSyntheticLambda02.f$0 = function1;
                observableStateKt$combine$2$$ExternalSyntheticLambda02.f$1 = function32;
                observableStateKt$combine$2$$ExternalSyntheticLambda02.f$2 = observableState6;
                observableStateKt$combine$2$$ExternalSyntheticLambda02.f$3 = observableState5;
                VarHandle.storeStoreFence();
                disposableHandles.add(observableState4.observe(false, observableStateKt$combine$2$$ExternalSyntheticLambda02));
                ObservableStateKt$combine$2$$ExternalSyntheticLambda0 observableStateKt$combine$2$$ExternalSyntheticLambda03 = new ObservableStateKt$combine$2$$ExternalSyntheticLambda0(2);
                observableStateKt$combine$2$$ExternalSyntheticLambda03.f$0 = function1;
                observableStateKt$combine$2$$ExternalSyntheticLambda03.f$1 = function32;
                observableStateKt$combine$2$$ExternalSyntheticLambda03.f$2 = observableState6;
                observableStateKt$combine$2$$ExternalSyntheticLambda03.f$3 = observableState4;
                VarHandle.storeStoreFence();
                disposableHandles.add(observableState5.observe(false, observableStateKt$combine$2$$ExternalSyntheticLambda03));
                return disposableHandles;
            }
        };
    }
}
