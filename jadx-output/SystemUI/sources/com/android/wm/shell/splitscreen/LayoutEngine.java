package com.android.wm.shell.splitscreen;

import android.graphics.Rect;
import android.util.Log;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LayoutEngine {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "LayoutEngine";

    private final void calculateFlexibleSplit(BranchNode branchNode, Rect rect, Map<LayoutNode, Rect> map, Map<Pair<LayoutNode, LayoutNode>, Rect> map2) {
        Rect rect2;
        Rect rect3;
        Rect rect4;
        Rect rect5;
        Log.d(TAG, "calculateFlexibleSplit: node=" + branchNode + ", bounds=" + rect);
        if (branchNode.getChildren().size() != 2) {
            return;
        }
        int dividerSize = branchNode.getDividerSize();
        LayoutNode layoutNode = branchNode.getChildren().get(0);
        LayoutNode layoutNode2 = branchNode.getChildren().get(1);
        if (branchNode.getOrientation() == 1) {
            float fWidth = rect.width() - dividerSize;
            float f = 0.9f * fWidth;
            float f2 = fWidth * 0.1f;
            if (branchNode.getMainChildIndex() == 0) {
                int i = rect.left;
                rect5 = new Rect(i, rect.top, MathKt.roundToInt(i + f), rect.bottom);
                int i2 = rect5.right + dividerSize;
                rect4 = new Rect(i2, rect.top, MathKt.roundToInt(i2 + f), rect.bottom);
            } else {
                int iRoundToInt = MathKt.roundToInt(rect.left + f2);
                Rect rect6 = new Rect(MathKt.roundToInt(iRoundToInt - f), rect.top, iRoundToInt, rect.bottom);
                int i3 = iRoundToInt + dividerSize;
                rect4 = new Rect(i3, rect.top, MathKt.roundToInt(i3 + f), rect.bottom);
                rect5 = rect6;
            }
            map.put(layoutNode, rect5);
            map.put(layoutNode2, rect4);
            map2.put(new Pair<>(layoutNode, layoutNode2), new Rect(rect5.right, rect.top, rect4.left, rect.bottom));
            Log.d(TAG, "  - child 1 bounds: " + rect5 + " child 2 bounds: " + rect4);
            return;
        }
        float fHeight = rect.height() - dividerSize;
        float f3 = 0.9f * fHeight;
        float f4 = fHeight * 0.1f;
        if (branchNode.getMainChildIndex() == 0) {
            int i4 = rect.left;
            int i5 = rect.top;
            rect3 = new Rect(i4, i5, rect.right, MathKt.roundToInt(i5 + f3));
            int i6 = rect3.bottom + dividerSize;
            rect2 = new Rect(rect.left, i6, rect.right, MathKt.roundToInt(i6 + f3));
        } else {
            int iRoundToInt2 = MathKt.roundToInt(rect.top + f4);
            Rect rect7 = new Rect(rect.left, MathKt.roundToInt(iRoundToInt2 - f3), rect.right, iRoundToInt2);
            int i7 = iRoundToInt2 + dividerSize;
            rect2 = new Rect(rect.left, i7, rect.right, MathKt.roundToInt(i7 + f3));
            rect3 = rect7;
        }
        map.put(layoutNode, rect3);
        map.put(layoutNode2, rect2);
        map2.put(new Pair<>(layoutNode, layoutNode2), new Rect(rect.left, rect3.bottom, rect.right, rect2.top));
        Log.d(TAG, "  - child 1 bounds: " + rect3 + " child 2 bounds: " + rect2);
    }

    private final void calculateStandardSplit(BranchNode branchNode, Rect rect, Map<LayoutNode, Rect> map, Map<Pair<LayoutNode, LayoutNode>, Rect> map2) {
        int i;
        Iterator it;
        int i2;
        float f;
        Iterator it2;
        int i3;
        StringBuilder sb = new StringBuilder("calculateStandardSplit: node=");
        BranchNode branchNode2 = branchNode;
        sb.append(branchNode2);
        sb.append(", bounds=");
        sb.append(rect);
        Log.d(TAG, sb.toString());
        int dividerSize = branchNode2.getDividerSize();
        Iterator<T> it3 = branchNode2.getChildren().iterator();
        float weight = 0.0f;
        while (it3.hasNext()) {
            weight += ((LayoutNode) it3.next()).getWeight();
        }
        if (weight == 0.0f) {
            return;
        }
        int size = (branchNode2.getChildren().size() - 1) * dividerSize;
        int i4 = 0;
        if (branchNode2.getOrientation() == 1) {
            int iWidth = rect.width() - size;
            float weight2 = rect.left;
            Iterator it4 = branchNode2.getChildren().iterator();
            while (it4.hasNext()) {
                int i5 = i4 + 1;
                LayoutNode layoutNode = (LayoutNode) it4.next();
                if (i4 > 0) {
                    float f2 = weight2;
                    f = weight;
                    it2 = it4;
                    float f3 = f2 + dividerSize;
                    i3 = i5;
                    map2.put(new Pair<>(branchNode2.getChildren().get(i4 - 1), layoutNode), new Rect(MathKt.roundToInt(f2), rect.top, MathKt.roundToInt(f3), rect.bottom));
                    weight2 = f3;
                } else {
                    f = weight;
                    it2 = it4;
                    i3 = i5;
                }
                weight2 += (layoutNode.getWeight() / f) * iWidth;
                Rect rect2 = new Rect(MathKt.roundToInt(weight2), rect.top, MathKt.roundToInt(weight2), rect.bottom);
                map.put(layoutNode, rect2);
                Log.d(TAG, "  - child " + i4 + " bounds: " + rect2);
                branchNode2 = branchNode;
                weight = f;
                it4 = it2;
                i4 = i3;
            }
            return;
        }
        float f4 = weight;
        int iHeight = rect.height() - size;
        float weight3 = rect.top;
        Iterator it5 = branchNode.getChildren().iterator();
        while (it5.hasNext()) {
            int i6 = i4 + 1;
            LayoutNode layoutNode2 = (LayoutNode) it5.next();
            if (i4 > 0) {
                float f5 = weight3;
                it = it5;
                i2 = i6;
                float f6 = f5 + dividerSize;
                i = dividerSize;
                map2.put(new Pair<>(branchNode.getChildren().get(i4 - 1), layoutNode2), new Rect(rect.left, MathKt.roundToInt(f5), rect.right, MathKt.roundToInt(f6)));
                weight3 = f6;
            } else {
                i = dividerSize;
                it = it5;
                i2 = i6;
            }
            weight3 += (layoutNode2.getWeight() / f4) * iHeight;
            Rect rect3 = new Rect(rect.left, MathKt.roundToInt(weight3), rect.right, MathKt.roundToInt(weight3));
            map.put(layoutNode2, rect3);
            Log.d(TAG, "  - child " + i4 + " bounds: " + rect3);
            it5 = it;
            i4 = i2;
            dividerSize = i;
        }
    }

    private final void recursiveCalculate(LayoutNode layoutNode, Rect rect, Map<LayoutNode, Rect> map, Map<Pair<LayoutNode, LayoutNode>, Rect> map2) {
        Log.d(TAG, "recursiveCalculate: currentNode=" + layoutNode + ", parentBounds=" + rect);
        map.put(layoutNode, rect);
        if (layoutNode instanceof BranchNode) {
            BranchNode branchNode = (BranchNode) layoutNode;
            if (branchNode.isOffscreen()) {
                calculateFlexibleSplit(branchNode, rect, map, map2);
            } else {
                calculateStandardSplit(branchNode, rect, map, map2);
            }
            for (LayoutNode layoutNode2 : branchNode.getChildren()) {
                Rect rect2 = map.get(layoutNode2);
                if (rect2 != null) {
                    recursiveCalculate(layoutNode2, rect2, map, map2);
                }
            }
        }
    }

    public final CalculatedBounds calculateLayout(LayoutNode layoutNode, Rect rect) {
        Log.d(TAG, "calculateLayout: rootNode=" + layoutNode + ", screenBounds=" + rect);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        recursiveCalculate(layoutNode, rect, linkedHashMap, linkedHashMap2);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry<LayoutNode, Rect> entry : linkedHashMap.entrySet()) {
            if (entry.getKey() instanceof LeafNode) {
                linkedHashMap3.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap3.size()));
        for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
            linkedHashMap4.put(entry2.getKey(), (Rect) entry2.getValue());
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap4.size()));
        for (Map.Entry entry3 : linkedHashMap4.entrySet()) {
            linkedHashMap5.put((LeafNode) entry3.getKey(), entry3.getValue());
        }
        Log.d(TAG, "calculateLayout finished: leafNodeBounds=" + linkedHashMap5 + ", dividerBounds=" + linkedHashMap2);
        return new CalculatedBounds(linkedHashMap5, linkedHashMap2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
