package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FocusableChildrenComparator implements Comparator {
    public static final FocusableChildrenComparator INSTANCE = new FocusableChildrenComparator();

    @Override // java.util.Comparator
    public int compare(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2) {
        if (FocusTraversalKt.isEligibleForFocusSearch(focusTargetNode) && FocusTraversalKt.isEligibleForFocusSearch(focusTargetNode2)) {
            LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(focusTargetNode);
            LayoutNode layoutNodeRequireLayoutNode2 = DelegatableNodeKt.requireLayoutNode(focusTargetNode2);
            if (!Intrinsics.areEqual(layoutNodeRequireLayoutNode, layoutNodeRequireLayoutNode2)) {
                MutableVector mutableVector = new MutableVector(new LayoutNode[16], 0);
                while (layoutNodeRequireLayoutNode != null) {
                    mutableVector.add(0, layoutNodeRequireLayoutNode);
                    layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui();
                }
                MutableVector mutableVector2 = new MutableVector(new LayoutNode[16], 0);
                while (layoutNodeRequireLayoutNode2 != null) {
                    mutableVector2.add(0, layoutNodeRequireLayoutNode2);
                    layoutNodeRequireLayoutNode2 = layoutNodeRequireLayoutNode2.getParent$ui();
                }
                int iMin = Math.min(mutableVector.getSize() - 1, mutableVector2.getSize() - 1);
                if (iMin >= 0) {
                    int i = 0;
                    while (Intrinsics.areEqual(mutableVector.content[i], mutableVector2.content[i])) {
                        if (i != iMin) {
                            i++;
                        }
                    }
                    return Intrinsics.compare(((LayoutNode) mutableVector.content[i]).getPlaceOrder$ui(), ((LayoutNode) mutableVector2.content[i]).getPlaceOrder$ui());
                }
                Path$$ExternalSyntheticBUOutline0.m$1("Could not find a common ancestor between the two FocusModifiers.");
                return 0;
            }
        } else {
            if (FocusTraversalKt.isEligibleForFocusSearch(focusTargetNode)) {
                return -1;
            }
            if (FocusTraversalKt.isEligibleForFocusSearch(focusTargetNode2)) {
                return 1;
            }
        }
        return 0;
    }
}
