package androidx.compose.animation.core;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class TransitionKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Transition f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Transition transition = this.f$0;
        switch (i) {
            case 0:
                TransitionKt$updateTransition$lambda$1$0$$inlined$onDispose$1 transitionKt$updateTransition$lambda$1$0$$inlined$onDispose$1 = new TransitionKt$updateTransition$lambda$1$0$$inlined$onDispose$1(1);
                transitionKt$updateTransition$lambda$1$0$$inlined$onDispose$1.$transition$inlined = transition;
                VarHandle.storeStoreFence();
                return transitionKt$updateTransition$lambda$1$0$$inlined$onDispose$1;
            default:
                TransitionKt$updateTransition$lambda$1$0$$inlined$onDispose$1 transitionKt$updateTransition$lambda$1$0$$inlined$onDispose$12 = new TransitionKt$updateTransition$lambda$1$0$$inlined$onDispose$1(0);
                transitionKt$updateTransition$lambda$1$0$$inlined$onDispose$12.$transition$inlined = transition;
                VarHandle.storeStoreFence();
                return transitionKt$updateTransition$lambda$1$0$$inlined$onDispose$12;
        }
    }
}
