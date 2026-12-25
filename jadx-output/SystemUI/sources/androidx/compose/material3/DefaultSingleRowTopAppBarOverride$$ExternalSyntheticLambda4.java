package androidx.compose.material3;

import androidx.compose.material3.internal.FloatProducer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda4 implements FloatProducer {
    public /* synthetic */ SingleRowTopAppBarOverrideScope f$0;

    @Override // androidx.compose.material3.internal.FloatProducer
    public final float invoke() {
        TopAppBarState state;
        TopAppBarScrollBehavior scrollBehavior = this.f$0.getScrollBehavior();
        if (scrollBehavior == null || (state = scrollBehavior.getState()) == null) {
            return 0.0f;
        }
        return state.getHeightOffset();
    }
}
