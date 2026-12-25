package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.VerticalAlignmentLine;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FlowColumnOverflowScopeImpl implements FlowColumnScope, FlowColumnOverflowScope {
    public final /* synthetic */ FlowColumnScopeInstance $$delegate_0 = FlowColumnScopeInstance.INSTANCE;
    private final Lazy shownItemCount$delegate;
    private final FlowLayoutOverflowState state;
    private final Lazy totalItemCount$delegate;

    public FlowColumnOverflowScopeImpl(FlowLayoutOverflowState flowLayoutOverflowState) {
        this.state = flowLayoutOverflowState;
        FlowColumnOverflowScopeImpl$$ExternalSyntheticLambda0 flowColumnOverflowScopeImpl$$ExternalSyntheticLambda0 = new FlowColumnOverflowScopeImpl$$ExternalSyntheticLambda0(0);
        flowColumnOverflowScopeImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.totalItemCount$delegate = FlowLayoutOverflowKt.lazyInt("Lazy item is not yet initialized", flowColumnOverflowScopeImpl$$ExternalSyntheticLambda0);
        String shownItemLazyErrorMessage$foundation_layout = flowLayoutOverflowState.getShownItemLazyErrorMessage$foundation_layout();
        FlowColumnOverflowScopeImpl$$ExternalSyntheticLambda0 flowColumnOverflowScopeImpl$$ExternalSyntheticLambda02 = new FlowColumnOverflowScopeImpl$$ExternalSyntheticLambda0(1);
        flowColumnOverflowScopeImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.shownItemCount$delegate = FlowLayoutOverflowKt.lazyInt(shownItemLazyErrorMessage$foundation_layout, flowColumnOverflowScopeImpl$$ExternalSyntheticLambda02);
    }

    @Override // androidx.compose.foundation.layout.FlowColumnScope, androidx.compose.foundation.layout.ColumnScope
    public Modifier align(Modifier modifier, Alignment.Horizontal horizontal) {
        return this.$$delegate_0.align(modifier, horizontal);
    }

    @Override // androidx.compose.foundation.layout.FlowColumnScope, androidx.compose.foundation.layout.ColumnScope
    public Modifier alignBy(Modifier modifier, VerticalAlignmentLine verticalAlignmentLine) {
        return this.$$delegate_0.alignBy(modifier, verticalAlignmentLine);
    }

    @Override // androidx.compose.foundation.layout.FlowColumnScope
    public Modifier fillMaxColumnWidth(Modifier modifier, float f) {
        return this.$$delegate_0.fillMaxColumnWidth(modifier, f);
    }

    @Override // androidx.compose.foundation.layout.FlowColumnOverflowScope
    public int getShownItemCount() {
        return ((Number) this.shownItemCount$delegate.getValue()).intValue();
    }

    @Override // androidx.compose.foundation.layout.FlowColumnOverflowScope
    public int getTotalItemCount() {
        return ((Number) this.totalItemCount$delegate.getValue()).intValue();
    }

    @Override // androidx.compose.foundation.layout.FlowColumnScope, androidx.compose.foundation.layout.ColumnScope
    public Modifier weight(Modifier modifier, float f, boolean z) {
        return this.$$delegate_0.weight(modifier, f, z);
    }

    @Override // androidx.compose.foundation.layout.FlowColumnScope, androidx.compose.foundation.layout.ColumnScope
    public Modifier alignBy(Modifier modifier, Function1 function1) {
        return this.$$delegate_0.alignBy(modifier, function1);
    }
}
