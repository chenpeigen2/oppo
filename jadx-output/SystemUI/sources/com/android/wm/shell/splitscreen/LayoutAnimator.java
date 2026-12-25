package com.android.wm.shell.splitscreen;

import android.animation.AnimatorSet;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LayoutAnimator<T> {
    private final Animatable<T> animatable;

    public LayoutAnimator(Animatable<T> animatable) {
        this.animatable = animatable;
    }

    private final Map<Integer, Rect> flattenTree(LayoutNode layoutNode, Map<Integer, Rect> map) {
        if (layoutNode instanceof LeafNode) {
            LeafNode leafNode = (LeafNode) layoutNode;
            map.put(Integer.valueOf(leafNode.getTaskInfo().taskId), leafNode.getBounds());
            return map;
        }
        if (layoutNode instanceof BranchNode) {
            Iterator<T> it = ((BranchNode) layoutNode).getChildren().iterator();
            while (it.hasNext()) {
                flattenTree((LayoutNode) it.next(), map);
            }
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Map flattenTree$default(LayoutAnimator layoutAnimator, LayoutNode layoutNode, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = new LinkedHashMap();
        }
        return layoutAnimator.flattenTree(layoutNode, map);
    }

    public final AnimatorSet createTransition(LayoutNode layoutNode, LayoutNode layoutNode2, Map<Integer, ? extends T> map) {
        Map mapFlattenTree$default = flattenTree$default(this, layoutNode, null, 2, null);
        Map mapFlattenTree$default2 = flattenTree$default(this, layoutNode2, null, 2, null);
        Set setIntersect = CollectionsKt___CollectionsKt.intersect(mapFlattenTree$default.keySet(), mapFlattenTree$default2.keySet());
        Set setMinus = SetsKt___SetsKt.minus(mapFlattenTree$default.keySet(), (Iterable) mapFlattenTree$default2.keySet());
        ArrayList arrayList = new ArrayList();
        Iterator it = setIntersect.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            T t = map.get(Integer.valueOf(iIntValue));
            if (t != null) {
                Object obj = mapFlattenTree$default.get(Integer.valueOf(iIntValue));
                obj.getClass();
                Rect rect = (Rect) obj;
                Object obj2 = mapFlattenTree$default2.get(Integer.valueOf(iIntValue));
                obj2.getClass();
                Rect rect2 = (Rect) obj2;
                if (!Intrinsics.areEqual(rect, rect2)) {
                    arrayList.add(this.animatable.createBoundsAnimator(t, rect, rect2));
                }
            }
        }
        Iterator it2 = setMinus.iterator();
        while (it2.hasNext()) {
            T t2 = map.get(Integer.valueOf(((Number) it2.next()).intValue()));
            if (t2 != null) {
                arrayList.add(this.animatable.createFadeOutAnimator(t2));
            }
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }
}
