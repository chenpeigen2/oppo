package androidx.compose.ui.scrollcapture;

import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.autofill.AndroidAutofill$$ExternalSyntheticOutline0;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.scrollcapture.ScrollCapture;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsOwnerKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ScrollCapture_androidKt {
    public static final Function2 getScrollCaptureScrollByAction(SemanticsNode semanticsNode) {
        return (Function2) SemanticsConfigurationKt.getOrNull(semanticsNode.getUnmergedConfig$ui(), SemanticsActions.INSTANCE.getScrollByOffset());
    }

    public static final void visitScrollCaptureCandidates(SemanticsNode semanticsNode, int i, Function1 function1) {
        SemanticsNode semanticsNode2;
        MutableVector mutableVector = new MutableVector(new SemanticsNode[16], 0);
        List<SemanticsNode> children$ui = semanticsNode.getChildren$ui(false, false, false);
        while (true) {
            mutableVector.addAll(mutableVector.getSize(), (List<Object>) children$ui);
            while (mutableVector.getSize() != 0) {
                semanticsNode2 = (SemanticsNode) DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(1, mutableVector);
                if (!SemanticsOwnerKt.isHidden(semanticsNode2)) {
                    SemanticsConfiguration unmergedConfig$ui = semanticsNode2.getUnmergedConfig$ui();
                    SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
                    if (unmergedConfig$ui.contains(semanticsProperties.getDisabled())) {
                        continue;
                    } else {
                        NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui = semanticsNode2.findCoordinatorToGetBounds$ui();
                        if (nodeCoordinatorFindCoordinatorToGetBounds$ui == null) {
                            throw AndroidAutofill$$ExternalSyntheticOutline0.m("Expected semantics node to have a coordinator.");
                        }
                        LayoutCoordinates coordinates = nodeCoordinatorFindCoordinatorToGetBounds$ui.getCoordinates();
                        IntRect intRectRoundToIntRect = IntRectKt.roundToIntRect(LayoutCoordinatesKt.boundsInWindow(coordinates, true));
                        if (intRectRoundToIntRect.left < intRectRoundToIntRect.right && intRectRoundToIntRect.top < intRectRoundToIntRect.bottom) {
                            Function2 scrollCaptureScrollByAction = getScrollCaptureScrollByAction(semanticsNode2);
                            ScrollAxisRange scrollAxisRange = (ScrollAxisRange) SemanticsConfigurationKt.getOrNull(semanticsNode2.getUnmergedConfig$ui(), semanticsProperties.getVerticalScrollAxisRange());
                            if (scrollCaptureScrollByAction == null || scrollAxisRange == null || ((Number) scrollAxisRange.getMaxValue().invoke()).floatValue() <= 0.0f) {
                                break;
                            }
                            int i2 = 1 + i;
                            ((ScrollCapture.AnonymousClass1) function1).invoke(new ScrollCaptureCandidate(semanticsNode2, i2, intRectRoundToIntRect, coordinates));
                            visitScrollCaptureCandidates(semanticsNode2, i2, function1);
                        }
                    }
                }
            }
            return;
            children$ui = semanticsNode2.getChildren$ui(false, false, false);
        }
    }
}
