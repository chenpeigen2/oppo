package androidx.compose.material3;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DefaultHorizontalFloatingToolbarOverride$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ HorizontalFloatingToolbarOverrideScope f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FloatingToolbarState state;
        FloatingToolbarScrollBehavior scrollBehavior = this.f$0.getScrollBehavior();
        return Boolean.valueOf(((scrollBehavior == null || (state = ((ExitAlwaysFloatingToolbarScrollBehavior) scrollBehavior).getState()) == null) ? 0.0f : ((FloatingToolbarStateImpl) state).getOffset()) == 0.0f);
    }
}
