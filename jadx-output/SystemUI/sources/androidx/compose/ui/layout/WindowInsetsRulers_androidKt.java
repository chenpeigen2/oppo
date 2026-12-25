package androidx.compose.ui.layout;

import android.graphics.Rect;
import androidx.collection.IntObjectMap;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableObjectList;
import androidx.collection.ScatterMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.WindowInsetsRulers;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.NodeKindKt;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.platform.AndroidComposeView;
import com.oplus.transition.OplusAnimationController;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class WindowInsetsRulers_androidKt {
    private static final WindowInsetsRulers[] AnimatableInsetsRulers;
    public static final String RulerKey = "androidx.compose.ui.layout.WindowInsetsRulers";
    private static final IntObjectMap WindowInsetsTypeMap;

    static {
        MutableIntObjectMap mutableIntObjectMap = new MutableIntObjectMap(8);
        WindowInsetsRulers.Companion companion = WindowInsetsRulers.Companion;
        mutableIntObjectMap.set(1, companion.getStatusBars());
        mutableIntObjectMap.set(2, companion.getNavigationBars());
        mutableIntObjectMap.set(4, companion.getCaptionBar());
        mutableIntObjectMap.set(8, companion.getIme());
        mutableIntObjectMap.set(16, companion.getSystemGestures());
        mutableIntObjectMap.set(32, companion.getMandatorySystemGestures());
        mutableIntObjectMap.set(64, companion.getTappableElement());
        mutableIntObjectMap.set(128, companion.getDisplayCutout());
        WindowInsetsTypeMap = mutableIntObjectMap;
        AnimatableInsetsRulers = new WindowInsetsRulers[]{companion.getStatusBars(), companion.getNavigationBars(), companion.getCaptionBar(), companion.getTappableElement(), companion.getSystemGestures(), companion.getMandatorySystemGestures(), companion.getIme(), companion.getWaterfall(), companion.getDisplayCutout()};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final List<RectRulers> findDisplayCutouts(Placeable.PlacementScope placementScope) {
        LayoutCoordinates coordinates = placementScope.getCoordinates();
        LayoutCoordinates layoutCoordinatesFindRootCoordinates = coordinates != null ? LayoutCoordinatesKt.findRootCoordinates(coordinates) : null;
        for (NodeCoordinator wrapped$ui = layoutCoordinatesFindRootCoordinates instanceof NodeCoordinator ? (NodeCoordinator) layoutCoordinatesFindRootCoordinates : null; wrapped$ui != null; wrapped$ui = wrapped$ui.getWrapped$ui()) {
            boolean zM3989getIncludeSelfInTraversalH91voCI = NodeKindKt.m3989getIncludeSelfInTraversalH91voCI(OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION);
            Modifier.Node tail = wrapped$ui.getTail();
            if (zM3989getIncludeSelfInTraversalH91voCI || (tail = tail.getParent$ui()) != null) {
                NodeCoordinator.Companion companion = NodeCoordinator.Companion;
                for (Modifier.Node nodeHeadNode = wrapped$ui.headNode(zM3989getIncludeSelfInTraversalH91voCI); nodeHeadNode != null && (nodeHeadNode.getAggregateChildKindSet$ui() & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0; nodeHeadNode = nodeHeadNode.getChild$ui()) {
                    if ((nodeHeadNode.getKindSet$ui() & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0) {
                        ?? mutableVector = 0;
                        DelegatingNode delegatingNodeAccess$pop = nodeHeadNode;
                        while (delegatingNodeAccess$pop != 0) {
                            if (delegatingNodeAccess$pop instanceof TraversableNode) {
                                TraversableNode traversableNode = (TraversableNode) delegatingNodeAccess$pop;
                                if (traversableNode.getTraverseKey() == RulerKey) {
                                    return ((AndroidComposeView.RootModifierNode) ((WindowInsetsRulerProvider) traversableNode)).getCutoutRulers();
                                }
                            } else if ((delegatingNodeAccess$pop.getKindSet$ui() & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0 && (delegatingNodeAccess$pop instanceof DelegatingNode)) {
                                Modifier.Node delegate$ui = delegatingNodeAccess$pop.getDelegate$ui();
                                int i = 0;
                                delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                                mutableVector = mutableVector;
                                while (delegate$ui != null) {
                                    if ((delegate$ui.getKindSet$ui() & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0) {
                                        i++;
                                        mutableVector = mutableVector;
                                        if (i == 1) {
                                            delegatingNodeAccess$pop = delegate$ui;
                                        } else {
                                            if (mutableVector == 0) {
                                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (delegatingNodeAccess$pop != 0) {
                                                mutableVector.add(delegatingNodeAccess$pop);
                                                delegatingNodeAccess$pop = 0;
                                            }
                                            mutableVector.add(delegate$ui);
                                        }
                                    }
                                    delegate$ui = delegate$ui.getChild$ui();
                                    delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                                    mutableVector = mutableVector;
                                }
                                if (i == 1) {
                                }
                            }
                            delegatingNodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector);
                        }
                    }
                    if (nodeHeadNode != tail) {
                    }
                }
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final WindowInsetsAnimation findInsetsAnimationProperties(Placeable.PlacementScope placementScope, WindowInsetsRulers windowInsetsRulers) {
        LayoutCoordinates coordinates = placementScope.getCoordinates();
        LayoutCoordinates layoutCoordinatesFindRootCoordinates = coordinates != null ? LayoutCoordinatesKt.findRootCoordinates(coordinates) : null;
        for (NodeCoordinator wrapped$ui = layoutCoordinatesFindRootCoordinates instanceof NodeCoordinator ? (NodeCoordinator) layoutCoordinatesFindRootCoordinates : null; wrapped$ui != null; wrapped$ui = wrapped$ui.getWrapped$ui()) {
            boolean zM3989getIncludeSelfInTraversalH91voCI = NodeKindKt.m3989getIncludeSelfInTraversalH91voCI(OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION);
            Modifier.Node tail = wrapped$ui.getTail();
            if (zM3989getIncludeSelfInTraversalH91voCI || (tail = tail.getParent$ui()) != null) {
                NodeCoordinator.Companion companion = NodeCoordinator.Companion;
                for (Modifier.Node nodeHeadNode = wrapped$ui.headNode(zM3989getIncludeSelfInTraversalH91voCI); nodeHeadNode != null && (nodeHeadNode.getAggregateChildKindSet$ui() & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0; nodeHeadNode = nodeHeadNode.getChild$ui()) {
                    if ((nodeHeadNode.getKindSet$ui() & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0) {
                        ?? mutableVector = 0;
                        DelegatingNode delegatingNodeAccess$pop = nodeHeadNode;
                        while (delegatingNodeAccess$pop != 0) {
                            if (delegatingNodeAccess$pop instanceof TraversableNode) {
                                TraversableNode traversableNode = (TraversableNode) delegatingNodeAccess$pop;
                                if (traversableNode.getTraverseKey() == RulerKey) {
                                    WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues = (WindowWindowInsetsAnimationValues) ((AndroidComposeView.RootModifierNode) ((WindowInsetsRulerProvider) traversableNode)).getInsetsValues().get(windowInsetsRulers);
                                    return windowWindowInsetsAnimationValues != null ? windowWindowInsetsAnimationValues : NoWindowInsetsAnimation.INSTANCE;
                                }
                            } else if ((delegatingNodeAccess$pop.getKindSet$ui() & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0 && (delegatingNodeAccess$pop instanceof DelegatingNode)) {
                                Modifier.Node delegate$ui = delegatingNodeAccess$pop.getDelegate$ui();
                                int i = 0;
                                delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                                mutableVector = mutableVector;
                                while (delegate$ui != null) {
                                    if ((delegate$ui.getKindSet$ui() & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0) {
                                        i++;
                                        mutableVector = mutableVector;
                                        if (i == 1) {
                                            delegatingNodeAccess$pop = delegate$ui;
                                        } else {
                                            if (mutableVector == 0) {
                                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (delegatingNodeAccess$pop != 0) {
                                                mutableVector.add(delegatingNodeAccess$pop);
                                                delegatingNodeAccess$pop = 0;
                                            }
                                            mutableVector.add(delegate$ui);
                                        }
                                    }
                                    delegate$ui = delegate$ui.getChild$ui();
                                    delegatingNodeAccess$pop = delegatingNodeAccess$pop;
                                    mutableVector = mutableVector;
                                }
                                if (i == 1) {
                                }
                            }
                            delegatingNodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector);
                        }
                    }
                    if (nodeHeadNode != tail) {
                    }
                }
            }
        }
        return NoWindowInsetsAnimation.INSTANCE;
    }

    /* renamed from: provideInsetsValues-cytEWk0, reason: not valid java name */
    public static final void m3889provideInsetsValuescytEWk0(LookaheadCapablePlaceable.ResettableRulerScope resettableRulerScope, RectRulers rectRulers, long j, int i, int i2) {
        if (ValueInsets.m3887equalsimpl0(j, ValueInsets_androidKt.getUnsetValueInsets())) {
            return;
        }
        resettableRulerScope.provides(rectRulers.getLeft(), (int) ((j >>> 48) & 65535));
        resettableRulerScope.provides(rectRulers.getTop(), (int) ((j >>> 32) & 65535));
        resettableRulerScope.provides(rectRulers.getRight(), i - ((int) ((j >>> 16) & 65535)));
        resettableRulerScope.provides(rectRulers.getBottom(), i2 - ((int) (j & 65535)));
    }

    public static final void provideWindowInsetsRulers(RulerScope rulerScope, WindowInsetsRulerProvider windowInsetsRulerProvider) {
        LookaheadCapablePlaceable.ResettableRulerScope resettableRulerScope = (LookaheadCapablePlaceable.ResettableRulerScope) rulerScope;
        long jMo3828getSizeYbymL2g = resettableRulerScope.getCoordinates().mo3828getSizeYbymL2g();
        AndroidComposeView.RootModifierNode rootModifierNode = (AndroidComposeView.RootModifierNode) windowInsetsRulerProvider;
        ScatterMap insetsValues = rootModifierNode.getInsetsListener().getInsetsValues();
        int i = (int) (jMo3828getSizeYbymL2g >> 32);
        int i2 = (int) (jMo3828getSizeYbymL2g & 4294967295L);
        for (WindowInsetsRulers windowInsetsRulers : AnimatableInsetsRulers) {
            Object obj = insetsValues.get(windowInsetsRulers);
            obj.getClass();
            WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues = (WindowWindowInsetsAnimationValues) obj;
            m3889provideInsetsValuescytEWk0(resettableRulerScope, windowInsetsRulers.getCurrent(), windowWindowInsetsAnimationValues.m3890getCurrenthdzbrEE(), i, i2);
            if (windowWindowInsetsAnimationValues.isAnimating()) {
                m3889provideInsetsValuescytEWk0(resettableRulerScope, windowWindowInsetsAnimationValues.getSource(), windowWindowInsetsAnimationValues.m3892getSourceValueInsetshdzbrEE(), i, i2);
                m3889provideInsetsValuescytEWk0(resettableRulerScope, windowWindowInsetsAnimationValues.getTarget(), windowWindowInsetsAnimationValues.m3893getTargetValueInsetshdzbrEE(), i, i2);
            }
            m3889provideInsetsValuescytEWk0(resettableRulerScope, windowInsetsRulers.getMaximum(), windowWindowInsetsAnimationValues.m3891getMaximumhdzbrEE(), i, i2);
        }
        MutableObjectList cutoutRects = rootModifierNode.getCutoutRects();
        if (cutoutRects.isNotEmpty()) {
            List<RectRulers> cutoutRulers = rootModifierNode.getCutoutRulers();
            Object[] objArr = cutoutRects.content;
            int i3 = cutoutRects._size;
            for (int i4 = 0; i4 < i3; i4++) {
                MutableState mutableState = (MutableState) objArr[i4];
                RectRulers rectRulers = cutoutRulers.get(i4);
                Rect rect = (Rect) mutableState.getValue();
                resettableRulerScope.provides(rectRulers.getLeft(), rect.left);
                resettableRulerScope.provides(rectRulers.getTop(), rect.top);
                resettableRulerScope.provides(rectRulers.getRight(), rect.right);
                resettableRulerScope.provides(rectRulers.getBottom(), rect.bottom);
            }
        }
    }
}
