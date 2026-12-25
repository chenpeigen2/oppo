package androidx.lifecycle.compose;

import androidx.compose.runtime.State;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LifecycleEffectKt$$ExternalSyntheticLambda9 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LifecycleOwner f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ LifecycleEffectKt$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                LifecycleOwner lifecycleOwner = this.f$0;
                Lifecycle.Event event = (Lifecycle.Event) this.f$1;
                State state = (State) this.f$2;
                LifecycleEffectKt$$ExternalSyntheticLambda14 lifecycleEffectKt$$ExternalSyntheticLambda14 = new LifecycleEffectKt$$ExternalSyntheticLambda14();
                lifecycleEffectKt$$ExternalSyntheticLambda14.f$0 = event;
                lifecycleEffectKt$$ExternalSyntheticLambda14.f$1 = state;
                VarHandle.storeStoreFence();
                lifecycleOwner.getLifecycle().addObserver(lifecycleEffectKt$$ExternalSyntheticLambda14);
                LifecycleEffectKt$LifecycleEventEffect$lambda$1$0$$inlined$onDispose$1 lifecycleEffectKt$LifecycleEventEffect$lambda$1$0$$inlined$onDispose$1 = new LifecycleEffectKt$LifecycleEventEffect$lambda$1$0$$inlined$onDispose$1();
                lifecycleEffectKt$LifecycleEventEffect$lambda$1$0$$inlined$onDispose$1.$lifecycleOwner$inlined = lifecycleOwner;
                lifecycleEffectKt$LifecycleEventEffect$lambda$1$0$$inlined$onDispose$1.$observer$inlined = lifecycleEffectKt$$ExternalSyntheticLambda14;
                VarHandle.storeStoreFence();
                return lifecycleEffectKt$LifecycleEventEffect$lambda$1$0$$inlined$onDispose$1;
            case 1:
                LifecycleOwner lifecycleOwner2 = this.f$0;
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = (LifecycleResumePauseEffectScope) this.f$1;
                Function1 function1 = (Function1) this.f$2;
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                LifecycleEffectKt$$ExternalSyntheticLambda17 lifecycleEffectKt$$ExternalSyntheticLambda17 = new LifecycleEffectKt$$ExternalSyntheticLambda17(1);
                lifecycleEffectKt$$ExternalSyntheticLambda17.f$0 = lifecycleResumePauseEffectScope;
                lifecycleEffectKt$$ExternalSyntheticLambda17.f$1 = ref$ObjectRef;
                lifecycleEffectKt$$ExternalSyntheticLambda17.f$2 = function1;
                VarHandle.storeStoreFence();
                lifecycleOwner2.getLifecycle().addObserver(lifecycleEffectKt$$ExternalSyntheticLambda17);
                LifecycleEffectKt$LifecycleStartEffectImpl$lambda$0$0$$inlined$onDispose$1 lifecycleEffectKt$LifecycleStartEffectImpl$lambda$0$0$$inlined$onDispose$1 = new LifecycleEffectKt$LifecycleStartEffectImpl$lambda$0$0$$inlined$onDispose$1(1);
                lifecycleEffectKt$LifecycleStartEffectImpl$lambda$0$0$$inlined$onDispose$1.$lifecycleOwner$inlined = lifecycleOwner2;
                lifecycleEffectKt$LifecycleStartEffectImpl$lambda$0$0$$inlined$onDispose$1.$observer$inlined = lifecycleEffectKt$$ExternalSyntheticLambda17;
                lifecycleEffectKt$LifecycleStartEffectImpl$lambda$0$0$$inlined$onDispose$1.$effectResult$inlined = ref$ObjectRef;
                VarHandle.storeStoreFence();
                return lifecycleEffectKt$LifecycleStartEffectImpl$lambda$0$0$$inlined$onDispose$1;
            default:
                LifecycleOwner lifecycleOwner3 = this.f$0;
                LifecycleStartStopEffectScope lifecycleStartStopEffectScope = (LifecycleStartStopEffectScope) this.f$1;
                Function1 function12 = (Function1) this.f$2;
                Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                LifecycleEffectKt$$ExternalSyntheticLambda17 lifecycleEffectKt$$ExternalSyntheticLambda172 = new LifecycleEffectKt$$ExternalSyntheticLambda17(0);
                lifecycleEffectKt$$ExternalSyntheticLambda172.f$0 = lifecycleStartStopEffectScope;
                lifecycleEffectKt$$ExternalSyntheticLambda172.f$1 = ref$ObjectRef2;
                lifecycleEffectKt$$ExternalSyntheticLambda172.f$2 = function12;
                VarHandle.storeStoreFence();
                lifecycleOwner3.getLifecycle().addObserver(lifecycleEffectKt$$ExternalSyntheticLambda172);
                LifecycleEffectKt$LifecycleStartEffectImpl$lambda$0$0$$inlined$onDispose$1 lifecycleEffectKt$LifecycleStartEffectImpl$lambda$0$0$$inlined$onDispose$12 = new LifecycleEffectKt$LifecycleStartEffectImpl$lambda$0$0$$inlined$onDispose$1(0);
                lifecycleEffectKt$LifecycleStartEffectImpl$lambda$0$0$$inlined$onDispose$12.$lifecycleOwner$inlined = lifecycleOwner3;
                lifecycleEffectKt$LifecycleStartEffectImpl$lambda$0$0$$inlined$onDispose$12.$observer$inlined = lifecycleEffectKt$$ExternalSyntheticLambda172;
                lifecycleEffectKt$LifecycleStartEffectImpl$lambda$0$0$$inlined$onDispose$12.$effectResult$inlined = ref$ObjectRef2;
                VarHandle.storeStoreFence();
                return lifecycleEffectKt$LifecycleStartEffectImpl$lambda$0$0$$inlined$onDispose$12;
        }
    }
}
