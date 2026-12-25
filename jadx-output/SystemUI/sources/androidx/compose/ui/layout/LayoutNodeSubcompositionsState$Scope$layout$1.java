package androidx.compose.ui.layout;

import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.node.LookaheadDelegate;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LayoutNodeSubcompositionsState$Scope$layout$1 implements MeasureResult {
    public /* synthetic */ Map $alignmentLines;
    public /* synthetic */ int $height;
    public /* synthetic */ Function1 $placementBlock;
    public /* synthetic */ Function1 $rulers;
    public /* synthetic */ int $width;
    public /* synthetic */ LayoutNodeSubcompositionsState.Scope this$0;
    public /* synthetic */ LayoutNodeSubcompositionsState this$1;

    @Override // androidx.compose.ui.layout.MeasureResult
    public Map<AlignmentLine, Integer> getAlignmentLines() {
        return this.$alignmentLines;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public int getHeight() {
        return this.$height;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public Function1 getRulers() {
        return this.$rulers;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public int getWidth() {
        return this.$width;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final void placeChildren() {
        LookaheadDelegate lookaheadDelegate;
        Function1 function1 = this.$placementBlock;
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.this$1;
        if (!this.this$0.isLookingAhead() || (lookaheadDelegate = layoutNodeSubcompositionsState.root.getInnerCoordinator$ui().getLookaheadDelegate()) == null) {
            function1.invoke(layoutNodeSubcompositionsState.root.getInnerCoordinator$ui().getPlacementScope());
        } else {
            function1.invoke(lookaheadDelegate.getPlacementScope());
        }
    }
}
