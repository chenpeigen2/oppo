package androidx.compose.ui.semantics;

import android.os.Trace;
import androidx.collection.IntObjectMap;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutInfo;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SemanticsOwnerKt {
    private static final Rect DefaultFakeNodeBounds = new Rect(0.0f, 0.0f, 10.0f, 10.0f);

    public static final List<SemanticsNode> getAllSemanticsNodes(SemanticsOwner semanticsOwner, boolean z, boolean z2) {
        return CollectionsKt___CollectionsKt.toList(getAllSemanticsNodesToMap(semanticsOwner, !z, z2).values());
    }

    public static final Map<Integer, SemanticsNode> getAllSemanticsNodesToMap(SemanticsOwner semanticsOwner, boolean z, boolean z2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SemanticsNode unmergedRootSemanticsNode = z ? semanticsOwner.getUnmergedRootSemanticsNode() : semanticsOwner.getRootSemanticsNode();
        if (z2 && unmergedRootSemanticsNode.getLayoutNode$ui().isDeactivated) {
            return linkedHashMap;
        }
        getAllSemanticsNodesToMap$findAllSemanticNodesRecursive(linkedHashMap, z2, unmergedRootSemanticsNode);
        return linkedHashMap;
    }

    public static final void getAllSemanticsNodesToMap$findAllSemanticNodesRecursive(Map map, boolean z, SemanticsNode semanticsNode) {
        map.put(Integer.valueOf(semanticsNode.getId()), semanticsNode);
        List children$ui$default = SemanticsNode.getChildren$ui$default(semanticsNode, !z, 3);
        int size = children$ui$default.size();
        for (int i = 0; i < size; i++) {
            getAllSemanticsNodesToMap$findAllSemanticNodesRecursive(map, z, (SemanticsNode) children$ui$default.get(i));
        }
    }

    public static final IntObjectMap getAllUncoveredSemanticsNodesToIntObjectMap(SemanticsOwner semanticsOwner, int i, Function1 function1) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            SemanticsNode unmergedRootSemanticsNode = semanticsOwner.getUnmergedRootSemanticsNode();
            if (unmergedRootSemanticsNode.getLayoutNode$ui().getMeasurePassDelegate$ui().isPlaced && unmergedRootSemanticsNode.getLayoutNode$ui().isAttached$1()) {
                Rect boundsInRoot = unmergedRootSemanticsNode.getBoundsInRoot();
                MutableIntObjectMap mutableIntObjectMap = new MutableIntObjectMap(48);
                SemanticRegionImpl semanticRegionImpl = (SemanticRegionImpl) SemanticsRegion_androidKt.SemanticsRegion();
                semanticRegionImpl.set(IntRectKt.roundToIntRect(boundsInRoot));
                getAllUncoveredSemanticsNodesToIntObjectMap$lambda$0$findAllSemanticNodesRecursive(i, mutableIntObjectMap, semanticRegionImpl, unmergedRootSemanticsNode, unmergedRootSemanticsNode, SemanticsRegion_androidKt.SemanticsRegion(), function1);
                return mutableIntObjectMap;
            }
            return IntObjectMapKt.emptyIntObjectMap();
        } finally {
            Trace.endSection();
        }
    }

    public static final void getAllUncoveredSemanticsNodesToIntObjectMap$lambda$0$addDescendantsOfMergingNodePartiallyVisibleInScrollParent(int i, MutableIntObjectMap mutableIntObjectMap, SemanticRegionImpl semanticRegionImpl, SemanticsNode semanticsNode, SemanticsNode semanticsNode2, SemanticsRegion semanticsRegion, Function1 function1) {
        int i2;
        MutableIntObjectMap mutableIntObjectMap2;
        SemanticRegionImpl semanticRegionImpl2;
        SemanticsNode semanticsNode3;
        Function1 function12;
        if (!semanticsNode2.getLayoutNode$ui().getMeasurePassDelegate$ui().isPlaced || !semanticsNode2.getLayoutNode$ui().isAttached$1() || semanticRegionImpl.isEmpty()) {
            if (semanticsNode2.isFake$ui()) {
                getAllUncoveredSemanticsNodesToIntObjectMap$lambda$0$addFakeNode(mutableIntObjectMap, semanticsNode, i, semanticsNode2);
                return;
            }
            return;
        }
        Rect touchBoundsInRoot = semanticsNode2.getTouchBoundsInRoot();
        if (touchBoundsInRoot.isEmpty()) {
            touchBoundsInRoot = semanticsNode2.getUnclippedBoundsInRoot$ui();
        }
        IntRect intRectRoundToIntRect = IntRectKt.roundToIntRect(touchBoundsInRoot);
        SemanticRegionImpl semanticRegionImpl3 = (SemanticRegionImpl) semanticsRegion;
        semanticRegionImpl3.set(intRectRoundToIntRect);
        if (semanticRegionImpl3.intersect(semanticRegionImpl)) {
            mutableIntObjectMap.set(semanticsNode2.getId() == semanticsNode.getId() ? i : semanticsNode2.getId(), new SemanticsNodeWithAdjustedBounds(semanticsNode2, semanticRegionImpl3.getBounds()));
            List<SemanticsNode> replacedChildren$ui = semanticsNode2.getReplacedChildren$ui();
            int size = replacedChildren$ui.size() - 1;
            while (-1 < size) {
                if (((Boolean) function1.invoke(replacedChildren$ui.get(size))).booleanValue()) {
                    i2 = i;
                    mutableIntObjectMap2 = mutableIntObjectMap;
                    semanticRegionImpl2 = semanticRegionImpl;
                    semanticsNode3 = semanticsNode;
                    function12 = function1;
                } else {
                    i2 = i;
                    mutableIntObjectMap2 = mutableIntObjectMap;
                    semanticRegionImpl2 = semanticRegionImpl;
                    semanticsNode3 = semanticsNode;
                    function12 = function1;
                    getAllUncoveredSemanticsNodesToIntObjectMap$lambda$0$addDescendantsOfMergingNodePartiallyVisibleInScrollParent(i2, mutableIntObjectMap2, semanticRegionImpl2, semanticsNode3, replacedChildren$ui.get(size), semanticRegionImpl3, function12);
                }
                size--;
                i = i2;
                mutableIntObjectMap = mutableIntObjectMap2;
                semanticRegionImpl = semanticRegionImpl2;
                semanticsNode = semanticsNode3;
                function1 = function12;
            }
            SemanticRegionImpl semanticRegionImpl4 = semanticRegionImpl;
            if (isImportantForAccessibility(semanticsNode2)) {
                semanticRegionImpl4.difference(intRectRoundToIntRect);
            }
        }
    }

    public static final void getAllUncoveredSemanticsNodesToIntObjectMap$lambda$0$addFakeNode(MutableIntObjectMap mutableIntObjectMap, SemanticsNode semanticsNode, int i, SemanticsNode semanticsNode2) {
        LayoutInfo layoutInfo;
        SemanticsNode parent = semanticsNode2.getParent();
        Rect boundsInRoot = (parent == null || (layoutInfo = parent.getLayoutInfo()) == null || !((LayoutNode) layoutInfo).getMeasurePassDelegate$ui().isPlaced) ? DefaultFakeNodeBounds : parent.getBoundsInRoot();
        if (semanticsNode2.getId() != semanticsNode.getId()) {
            i = semanticsNode2.getId();
        }
        mutableIntObjectMap.set(i, new SemanticsNodeWithAdjustedBounds(semanticsNode2, IntRectKt.roundToIntRect(boundsInRoot)));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void getAllUncoveredSemanticsNodesToIntObjectMap$lambda$0$findAllSemanticNodesRecursive(int r16, androidx.collection.MutableIntObjectMap r17, androidx.compose.ui.semantics.SemanticRegionImpl r18, androidx.compose.ui.semantics.SemanticsNode r19, androidx.compose.ui.semantics.SemanticsNode r20, androidx.compose.ui.semantics.SemanticsRegion r21, kotlin.jvm.functions.Function1 r22) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.semantics.SemanticsOwnerKt.getAllUncoveredSemanticsNodesToIntObjectMap$lambda$0$findAllSemanticNodesRecursive(int, androidx.collection.MutableIntObjectMap, androidx.compose.ui.semantics.SemanticRegionImpl, androidx.compose.ui.semantics.SemanticsNode, androidx.compose.ui.semantics.SemanticsNode, androidx.compose.ui.semantics.SemanticsRegion, kotlin.jvm.functions.Function1):void");
    }

    public static final boolean isHidden(SemanticsNode semanticsNode) {
        NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui = semanticsNode.findCoordinatorToGetBounds$ui();
        if (nodeCoordinatorFindCoordinatorToGetBounds$ui != null ? nodeCoordinatorFindCoordinatorToGetBounds$ui.isTransparent() : false) {
            return true;
        }
        SemanticsConfiguration unmergedConfig$ui = semanticsNode.getUnmergedConfig$ui();
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        return unmergedConfig$ui.contains(semanticsProperties.getHideFromAccessibility()) || semanticsNode.getUnmergedConfig$ui().contains(semanticsProperties.getInvisibleToUser());
    }

    public static final boolean isImportantForAccessibility(SemanticsNode semanticsNode) {
        if (isHidden(semanticsNode)) {
            return false;
        }
        return semanticsNode.getUnmergedConfig$ui().isMergingSemanticsOfDescendants || semanticsNode.getUnmergedConfig$ui().containsImportantForAccessibility$ui();
    }
}
