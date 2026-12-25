package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FlowRowOverflowScopeImpl implements FlowRowScope, FlowRowOverflowScope {
    public final /* synthetic */ FlowRowScopeInstance $$delegate_0 = FlowRowScopeInstance.INSTANCE;
    private final Lazy shownItemCount$delegate;
    private final FlowLayoutOverflowState state;
    private final Lazy totalItemCount$delegate;

    public FlowRowOverflowScopeImpl(FlowLayoutOverflowState flowLayoutOverflowState) {
        this.state = flowLayoutOverflowState;
        FlowRowOverflowScopeImpl$$ExternalSyntheticLambda0 flowRowOverflowScopeImpl$$ExternalSyntheticLambda0 = new FlowRowOverflowScopeImpl$$ExternalSyntheticLambda0(0);
        flowRowOverflowScopeImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.totalItemCount$delegate = FlowLayoutOverflowKt.lazyInt("Lazy item is not yet initialized", flowRowOverflowScopeImpl$$ExternalSyntheticLambda0);
        String shownItemLazyErrorMessage$foundation_layout = flowLayoutOverflowState.getShownItemLazyErrorMessage$foundation_layout();
        FlowRowOverflowScopeImpl$$ExternalSyntheticLambda0 flowRowOverflowScopeImpl$$ExternalSyntheticLambda02 = new FlowRowOverflowScopeImpl$$ExternalSyntheticLambda0(1);
        flowRowOverflowScopeImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.shownItemCount$delegate = FlowLayoutOverflowKt.lazyInt(shownItemLazyErrorMessage$foundation_layout, flowRowOverflowScopeImpl$$ExternalSyntheticLambda02);
    }

    @Override // androidx.compose.foundation.layout.FlowRowScope, androidx.compose.foundation.layout.RowScope
    public Modifier align(Modifier modifier, Alignment.Vertical vertical) {
        return this.$$delegate_0.align(modifier, vertical);
    }

    @Override // androidx.compose.foundation.layout.FlowRowScope, androidx.compose.foundation.layout.RowScope
    public Modifier alignBy(Modifier modifier, HorizontalAlignmentLine horizontalAlignmentLine) {
        return this.$$delegate_0.alignBy(modifier, horizontalAlignmentLine);
    }

    @Override // androidx.compose.foundation.layout.FlowRowScope, androidx.compose.foundation.layout.RowScope
    public Modifier alignByBaseline(Modifier modifier) {
        return this.$$delegate_0.alignByBaseline(modifier);
    }

    @Override // androidx.compose.foundation.layout.FlowRowScope
    public Modifier fillMaxRowHeight(Modifier modifier, float f) {
        return this.$$delegate_0.fillMaxRowHeight(modifier, f);
    }

    @Override // androidx.compose.foundation.layout.FlowRowOverflowScope
    public int getShownItemCount() {
        return ((Number) this.shownItemCount$delegate.getValue()).intValue();
    }

    @Override // androidx.compose.foundation.layout.FlowRowOverflowScope
    public int getTotalItemCount() {
        return ((Number) this.totalItemCount$delegate.getValue()).intValue();
    }

    @Override // androidx.compose.foundation.layout.FlowRowScope, androidx.compose.foundation.layout.RowScope
    public Modifier weight(Modifier modifier, float f, boolean z) {
        return this.$$delegate_0.weight(modifier, f, z);
    }

    @Override // androidx.compose.foundation.layout.FlowRowScope, androidx.compose.foundation.layout.RowScope
    public Modifier alignBy(Modifier modifier, Function1 function1) {
        return this.$$delegate_0.alignBy(modifier, function1);
    }
}
