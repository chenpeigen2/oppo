package androidx.compose.ui.node;

import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MeasureScopeWithLayoutNodeKt {
    public static final List<List<Measurable>> getChildrenOfVirtualChildren(IntrinsicMeasureScope intrinsicMeasureScope) {
        LayoutNode layoutNode = ((MeasureScopeWithLayoutNode) intrinsicMeasureScope).getLayoutNode();
        boolean zIsInLookaheadPass = isInLookaheadPass(layoutNode);
        List<LayoutNode> foldedChildren$ui = layoutNode.getFoldedChildren$ui();
        ArrayList arrayList = new ArrayList(foldedChildren$ui.size());
        int size = foldedChildren$ui.size();
        for (int i = 0; i < size; i++) {
            LayoutNode layoutNode2 = foldedChildren$ui.get(i);
            arrayList.add(zIsInLookaheadPass ? layoutNode2.getChildLookaheadMeasurables$ui() : layoutNode2.getChildMeasurables$ui());
        }
        return arrayList;
    }

    public static final boolean isInLookaheadPass(LayoutNode layoutNode) {
        int iOrdinal = layoutNode.getLayoutState$ui().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                            return false;
                        }
                        LayoutNode parent$ui = layoutNode.getParent$ui();
                        if (parent$ui != null) {
                            return isInLookaheadPass(parent$ui);
                        }
                        Path$$ExternalSyntheticBUOutline0.m("no parent for idle node");
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }
}
