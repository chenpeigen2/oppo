package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.ui.layout.BeyondBoundsLayout;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazyLayoutBeyondBoundsProviderModifierNode$layout$2 implements BeyondBoundsLayout.BeyondBoundsScope {
    public /* synthetic */ int $direction;
    public /* synthetic */ Ref$ObjectRef $interval;
    public /* synthetic */ LazyLayoutBeyondBoundsProviderModifierNode this$0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.layout.BeyondBoundsLayout.BeyondBoundsScope
    public boolean getHasMoreContent() {
        return this.this$0.m571hasMoreContentFR3nfPY((LazyLayoutBeyondBoundsInfo.Interval) this.$interval.element, this.$direction);
    }
}
