package androidx.lifecycle.compose;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LifecycleStartStopEffectScope implements LifecycleOwner {
    private final Lifecycle lifecycle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.lifecycle.compose.LifecycleStartStopEffectScope$onStopOrDispose$1, reason: invalid class name */
    public final class AnonymousClass1 implements LifecycleStopOrDisposeEffectResult {
        public /* synthetic */ Function1 $onStopOrDisposeEffect;
        public /* synthetic */ LifecycleStartStopEffectScope this$0;

        @Override // androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult
        public final void runStopOrDisposeEffect() {
            this.$onStopOrDisposeEffect.invoke(this.this$0);
        }
    }

    public LifecycleStartStopEffectScope(Lifecycle lifecycle) {
        this.lifecycle = lifecycle;
    }

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        return this.lifecycle;
    }

    public final LifecycleStopOrDisposeEffectResult onStopOrDispose(Function1 function1) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$onStopOrDisposeEffect = function1;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
