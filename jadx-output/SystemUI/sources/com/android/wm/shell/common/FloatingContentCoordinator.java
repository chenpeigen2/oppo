package com.android.wm.shell.common;

import android.graphics.Rect;
import android.util.Log;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FloatingContentCoordinator {
    public static final Companion Companion = new Companion(null);
    private final Map<FloatingContent, Rect> allContentBounds = new HashMap();
    private boolean currentlyResolvingConflicts;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface FloatingContent {
        default Rect calculateNewBoundsOnOverlap(Rect rect, List<Rect> list) {
            return FloatingContentCoordinator.Companion.findAreaForContentVertically(getFloatingBoundsOnScreen(), rect, list, getAllowedFloatingBoundsRegion());
        }

        Rect getAllowedFloatingBoundsRegion();

        Rect getFloatingBoundsOnScreen();

        void moveToBounds(Rect rect);
    }

    public static final Rect findAreaForContentVertically(Rect rect, Rect rect2, Collection<Rect> collection, Rect rect3) {
        return Companion.findAreaForContentVertically(rect, rect2, collection, rect3);
    }

    private final void maybeMoveConflictingContent(FloatingContent floatingContent) {
        this.currentlyResolvingConflicts = true;
        Rect rect = this.allContentBounds.get(floatingContent);
        rect.getClass();
        Rect rect2 = rect;
        Map<FloatingContent, Rect> map = this.allContentBounds;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<FloatingContent, Rect> entry : map.entrySet()) {
            FloatingContent key = entry.getKey();
            Rect value = entry.getValue();
            if (!Intrinsics.areEqual(key, floatingContent) && Rect.intersects(rect2, value)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            FloatingContent floatingContent2 = (FloatingContent) entry2.getKey();
            Rect rectCalculateNewBoundsOnOverlap = floatingContent2.calculateNewBoundsOnOverlap(rect2, CollectionsKt___CollectionsKt.minus(CollectionsKt___CollectionsKt.minus(this.allContentBounds.values(), (Rect) entry2.getValue()), rect2));
            if (!rectCalculateNewBoundsOnOverlap.isEmpty()) {
                floatingContent2.moveToBounds(rectCalculateNewBoundsOnOverlap);
                this.allContentBounds.put(floatingContent2, floatingContent2.getFloatingBoundsOnScreen());
            }
        }
        this.currentlyResolvingConflicts = false;
    }

    private final void updateContentBounds() {
        for (FloatingContent floatingContent : this.allContentBounds.keySet()) {
            this.allContentBounds.put(floatingContent, floatingContent.getFloatingBoundsOnScreen());
        }
    }

    public final Collection<Rect> getOccupiedBounds() {
        return this.allContentBounds.values();
    }

    public final void onContentAdded(FloatingContent floatingContent) {
        updateContentBounds();
        this.allContentBounds.put(floatingContent, floatingContent.getFloatingBoundsOnScreen());
        maybeMoveConflictingContent(floatingContent);
    }

    public final void onContentMoved(FloatingContent floatingContent) {
        if (this.currentlyResolvingConflicts) {
            return;
        }
        if (!this.allContentBounds.containsKey(floatingContent)) {
            Log.wtf("FloatingCoordinator", "Received onContentMoved call before onContentAdded! This should never happen.");
        } else {
            updateContentBounds();
            maybeMoveConflictingContent(floatingContent);
        }
    }

    public final void onContentRemoved(FloatingContent floatingContent) {
        this.allContentBounds.remove(floatingContent);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Rect findAreaForContentVertically$lambda$2(Rect rect, Ref$ObjectRef ref$ObjectRef, Rect rect2) {
            return FloatingContentCoordinator.Companion.findAreaForContentAboveOrBelow(rect, CollectionsKt___CollectionsKt.plus((Collection<? extends Rect>) ref$ObjectRef.element, rect2), true);
        }

        private static final Rect findAreaForContentVertically$lambda$3(Lazy lazy) {
            return (Rect) lazy.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Rect findAreaForContentVertically$lambda$4(Rect rect, Ref$ObjectRef ref$ObjectRef, Rect rect2) {
            return FloatingContentCoordinator.Companion.findAreaForContentAboveOrBelow(rect, CollectionsKt___CollectionsKt.plus((Collection<? extends Rect>) ref$ObjectRef.element, rect2), false);
        }

        private static final Rect findAreaForContentVertically$lambda$5(Lazy lazy) {
            return (Rect) lazy.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean findAreaForContentVertically$lambda$6(Rect rect, Lazy lazy) {
            return rect.contains(findAreaForContentVertically$lambda$3(lazy));
        }

        private static final boolean findAreaForContentVertically$lambda$7(Lazy lazy) {
            return ((Boolean) lazy.getValue()).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean findAreaForContentVertically$lambda$8(Rect rect, Lazy lazy) {
            return rect.contains(findAreaForContentVertically$lambda$5(lazy));
        }

        private static final boolean findAreaForContentVertically$lambda$9(Lazy lazy) {
            return ((Boolean) lazy.getValue()).booleanValue();
        }

        private final boolean rectsIntersectVertically(Rect rect, Rect rect2) {
            int i = rect.left;
            int i2 = rect2.left;
            if (i >= i2 && i <= rect2.right) {
                return true;
            }
            int i3 = rect.right;
            return i3 <= rect2.right && i3 >= i2;
        }

        public final Rect findAreaForContentAboveOrBelow(Rect rect, Collection<Rect> collection, final boolean z) {
            List<Rect> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(collection, new Comparator() { // from class: com.android.wm.shell.common.FloatingContentCoordinator$Companion$findAreaForContentAboveOrBelow$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    boolean z2 = z;
                    int i = ((Rect) t).top;
                    if (z2) {
                        i = -i;
                    }
                    Rect rect2 = (Rect) t2;
                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(i), Integer.valueOf(z ? -rect2.top : rect2.top));
                }
            });
            Rect rect2 = new Rect(rect);
            for (Rect rect3 : listSortedWith) {
                if (!Rect.intersects(rect2, rect3)) {
                    break;
                }
                rect2.offsetTo(rect2.left, rect3.top + (z ? -rect.height() : rect3.height()));
            }
            return rect2;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Object] */
        public final Rect findAreaForContentVertically(Rect rect, Rect rect2, Collection<Rect> collection, Rect rect3) {
            int i = 0;
            int i2 = 1;
            boolean z = rect2.centerY() < rect.centerY();
            ArrayList arrayList = new ArrayList();
            for (Object obj : collection) {
                if (FloatingContentCoordinator.Companion.rectsIntersectVertically((Rect) obj, rect)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                if (((Rect) obj2).top < rect.top) {
                    arrayList2.add(obj2);
                } else {
                    arrayList3.add(obj2);
                }
            }
            Pair pair = new Pair(arrayList2, arrayList3);
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = pair.component1();
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = pair.component2();
            FloatingContentCoordinator$Companion$$ExternalSyntheticLambda0 floatingContentCoordinator$Companion$$ExternalSyntheticLambda0 = new FloatingContentCoordinator$Companion$$ExternalSyntheticLambda0(i);
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda0.f$0 = rect;
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda0.f$1 = ref$ObjectRef;
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda0.f$2 = rect2;
            VarHandle.storeStoreFence();
            Lazy lazy = LazyKt__LazyJVMKt.lazy(floatingContentCoordinator$Companion$$ExternalSyntheticLambda0);
            FloatingContentCoordinator$Companion$$ExternalSyntheticLambda0 floatingContentCoordinator$Companion$$ExternalSyntheticLambda02 = new FloatingContentCoordinator$Companion$$ExternalSyntheticLambda0(i2);
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda02.f$0 = rect;
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda02.f$1 = ref$ObjectRef2;
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda02.f$2 = rect2;
            VarHandle.storeStoreFence();
            Lazy lazy2 = LazyKt__LazyJVMKt.lazy(floatingContentCoordinator$Companion$$ExternalSyntheticLambda02);
            FloatingContentCoordinator$Companion$$ExternalSyntheticLambda2 floatingContentCoordinator$Companion$$ExternalSyntheticLambda2 = new FloatingContentCoordinator$Companion$$ExternalSyntheticLambda2(i);
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda2.f$0 = rect3;
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda2.f$1 = lazy;
            VarHandle.storeStoreFence();
            Lazy lazy3 = LazyKt__LazyJVMKt.lazy(floatingContentCoordinator$Companion$$ExternalSyntheticLambda2);
            FloatingContentCoordinator$Companion$$ExternalSyntheticLambda2 floatingContentCoordinator$Companion$$ExternalSyntheticLambda22 = new FloatingContentCoordinator$Companion$$ExternalSyntheticLambda2(i2);
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda22.f$0 = rect3;
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda22.f$1 = lazy2;
            VarHandle.storeStoreFence();
            Rect rectFindAreaForContentVertically$lambda$3 = (!(z && findAreaForContentVertically$lambda$9(LazyKt__LazyJVMKt.lazy(floatingContentCoordinator$Companion$$ExternalSyntheticLambda22))) && (z || findAreaForContentVertically$lambda$7(lazy3))) ? findAreaForContentVertically$lambda$3(lazy) : findAreaForContentVertically$lambda$5(lazy2);
            return rect3.contains(rectFindAreaForContentVertically$lambda$3) ? rectFindAreaForContentVertically$lambda$3 : new Rect();
        }

        private Companion() {
        }
    }
}
