package com.android.wm.shell.pip.tv;

import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Size;
import android.view.Gravity;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.window.embedding.EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.wm.shell.pip.tv.TvPipKeepClearAlgorithm;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TvPipKeepClearAlgorithm {
    private Size screenSize = new Size(0, 0);
    private Rect movementBounds = new Rect();
    private int pipAreaPadding = 48;
    private int stashOffset = 48;
    private double maxRestrictedDistanceFraction = 0.15d;
    private int pipGravity = 85;
    private Rect transformedScreenBounds = new Rect();
    private Rect transformedMovementBounds = new Rect();
    private Set<Rect> lastAreasOverlappingUnstashPosition = SetsKt__SetsKt.emptySet();
    private Insets pipPermanentDecorInsets = Insets.NONE;

    private final Size addDecors(Size size) {
        Rect rect = new Rect(0, 0, size.getWidth(), size.getHeight());
        rect.inset(this.pipPermanentDecorInsets);
        return new Size(rect.width(), rect.height());
    }

    private final Placement calculatePipPositionTransformed(Rect rect, Set<Rect> set, Set<Rect> set2) {
        Set<Rect> setPlus = SetsKt___SetsKt.plus((Set) set, (Iterable) set2);
        Set<Rect> set3 = setPlus;
        if (!(set3 instanceof Collection) || !set3.isEmpty()) {
            Iterator<T> it = set3.iterator();
            while (it.hasNext()) {
                if (intersects((Rect) it.next(), rect)) {
                    Rect rectFindFreeMovePosition = findFreeMovePosition(rect, set, set2);
                    if (rectFindFreeMovePosition != null) {
                        this.lastAreasOverlappingUnstashPosition = SetsKt__SetsKt.emptySet();
                        return new Placement(rectFindFreeMovePosition, rect, 0, null, false, 28, null);
                    }
                    Rect rectFindRelaxedMovePosition = findRelaxedMovePosition(rect, set, set2);
                    Rect rect2 = (rectFindRelaxedMovePosition == null && (rectFindRelaxedMovePosition = findFreeMovePosition(rect, SetsKt__SetsKt.emptySet(), set2)) == null) ? rect : rectFindRelaxedMovePosition;
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    for (Object obj : set3) {
                        if (intersects((Rect) obj, rect2)) {
                            linkedHashSet.add(obj);
                        }
                    }
                    boolean z = !this.lastAreasOverlappingUnstashPosition.containsAll(linkedHashSet);
                    this.lastAreasOverlappingUnstashPosition = linkedHashSet;
                    Rect nearbyStashedPosition = getNearbyStashedPosition(rect2, setPlus);
                    return new Placement(nearbyStashedPosition, rect, getStashType(nearbyStashedPosition, rect2), rect2, z);
                }
            }
        }
        this.lastAreasOverlappingUnstashPosition = SetsKt__SetsKt.emptySet();
        return new Placement(rect, rect, 0, null, false, 28, null);
    }

    private final int candidateCost(Rect rect, Rect rect2) {
        int i = rect.left - rect2.left;
        int i2 = rect.top - rect2.top;
        return (i2 * i2) + (i * i);
    }

    private final Rect findFreeMovePosition(Rect rect, Set<Rect> set, Set<Rect> set2) {
        Object obj;
        Rect rect2 = this.transformedMovementBounds;
        ArrayList arrayList = new ArrayList();
        double width = rect.right - (this.screenSize.getWidth() * (isPipAnchoredToCorner() ? this.maxRestrictedDistanceFraction : 0.0d));
        int i = 0;
        arrayList.add(offsetCopy(rect2, rect2.width() + this.pipAreaPadding, 0));
        arrayList.addAll(set2);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : set) {
            if (((Rect) obj2).left >= width) {
                arrayList2.add(obj2);
            }
        }
        arrayList.addAll(arrayList2);
        int iWidth = rect.width() + rect2.left;
        TvPipKeepClearAlgorithm$$ExternalSyntheticLambda0 tvPipKeepClearAlgorithm$$ExternalSyntheticLambda0 = new TvPipKeepClearAlgorithm$$ExternalSyntheticLambda0();
        tvPipKeepClearAlgorithm$$ExternalSyntheticLambda0.f$0 = this;
        tvPipKeepClearAlgorithm$$ExternalSyntheticLambda0.f$1 = iWidth;
        VarHandle.storeStoreFence();
        CollectionsKt__MutableCollectionsKt.retainAll((List) arrayList, (Function1) tvPipKeepClearAlgorithm$$ExternalSyntheticLambda0);
        int iRoundToInt = MathKt.roundToInt(this.screenSize.getHeight() * this.maxRestrictedDistanceFraction);
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList.get(i2);
            i2++;
            Rect rect3 = (Rect) obj3;
            int iWidth2 = ((rect3.left - this.pipAreaPadding) - rect.width()) - rect.left;
            Rect rectOffsetCopy = offsetCopy(rect, iWidth2, i);
            boolean zIsPipAnchoredToCorner = isPipAnchoredToCorner();
            SweepLineEvent sweepLineEventFindMinMoveUp = findMinMoveUp(rectOffsetCopy, set, set2);
            if (!sweepLineEventFindMinMoveUp.getStart()) {
                i = this.pipAreaPadding;
            }
            ArrayList arrayList4 = arrayList;
            int pos = (sweepLineEventFindMinMoveUp.getPos() - rect.bottom) - i;
            int iHeight = sweepLineEventFindMinMoveUp.getUnrestricted() ? rect2.height() : iRoundToInt;
            Rect rectOffsetCopy2 = offsetCopy(rect, iWidth2, pos);
            int i3 = iRoundToInt;
            boolean z = rectOffsetCopy2.top > rect2.top;
            boolean zIntersectsY = intersectsY(rectOffsetCopy2, rect3);
            if (z && Math.abs(pos) <= iHeight && zIntersectsY) {
                arrayList3.add(rectOffsetCopy2);
            }
            if (!zIsPipAnchoredToCorner) {
                SweepLineEvent sweepLineEventFindMinMoveDown = findMinMoveDown(rectOffsetCopy, set, set2);
                int pos2 = (sweepLineEventFindMinMoveDown.getPos() - rect.top) + (sweepLineEventFindMinMoveDown.getStart() ? 0 : this.pipAreaPadding);
                int iHeight2 = sweepLineEventFindMinMoveDown.getUnrestricted() ? rect2.height() : i3;
                Rect rectOffsetCopy3 = offsetCopy(rect, iWidth2, pos2);
                boolean z2 = rectOffsetCopy3.bottom < rect2.bottom;
                boolean zIntersectsY2 = intersectsY(rectOffsetCopy3, rect3);
                if (z2 && Math.abs(pos2) <= iHeight2 && zIntersectsY2) {
                    arrayList3.add(rectOffsetCopy3);
                }
            }
            arrayList = arrayList4;
            iRoundToInt = i3;
            i = 0;
        }
        Iterator it = arrayList3.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int iCandidateCost = candidateCost((Rect) next, rect);
                do {
                    Object next2 = it.next();
                    int iCandidateCost2 = candidateCost((Rect) next2, rect);
                    if (iCandidateCost > iCandidateCost2) {
                        next = next2;
                        iCandidateCost = iCandidateCost2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (Rect) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean findFreeMovePosition$lambda$6(TvPipKeepClearAlgorithm tvPipKeepClearAlgorithm, int i, Rect rect) {
        return rect.left - tvPipKeepClearAlgorithm.pipAreaPadding > i;
    }

    private final SweepLineEvent findMinMoveDown(Rect rect, Set<Rect> set, Set<Rect> set2) {
        ArrayList arrayList = new ArrayList();
        TvPipKeepClearAlgorithm$$ExternalSyntheticLambda1 tvPipKeepClearAlgorithm$$ExternalSyntheticLambda1 = new TvPipKeepClearAlgorithm$$ExternalSyntheticLambda1(0);
        tvPipKeepClearAlgorithm$$ExternalSyntheticLambda1.f$0 = this;
        tvPipKeepClearAlgorithm$$ExternalSyntheticLambda1.f$1 = rect;
        tvPipKeepClearAlgorithm$$ExternalSyntheticLambda1.f$2 = arrayList;
        VarHandle.storeStoreFence();
        Function1 function1 = (Function1) tvPipKeepClearAlgorithm$$ExternalSyntheticLambda1.invoke(Boolean.FALSE);
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
        Function1 function12 = (Function1) tvPipKeepClearAlgorithm$$ExternalSyntheticLambda1.invoke(Boolean.TRUE);
        Iterator<T> it2 = set2.iterator();
        while (it2.hasNext()) {
            function12.invoke(it2.next());
        }
        SweepLineEvent sweepLineEventSweepLineFindEarliestGap = sweepLineFindEarliestGap(arrayList, rect.height() + this.pipAreaPadding, -rect.top, rect.height());
        return SweepLineEvent.copy$default(sweepLineEventSweepLineFindEarliestGap, false, -sweepLineEventSweepLineFindEarliestGap.getPos(), false, false, 13, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1 findMinMoveDown$lambda$18(TvPipKeepClearAlgorithm tvPipKeepClearAlgorithm, Rect rect, List list, boolean z) {
        TvPipKeepClearAlgorithm$$ExternalSyntheticLambda2 tvPipKeepClearAlgorithm$$ExternalSyntheticLambda2 = new TvPipKeepClearAlgorithm$$ExternalSyntheticLambda2(0);
        tvPipKeepClearAlgorithm$$ExternalSyntheticLambda2.f$0 = tvPipKeepClearAlgorithm;
        tvPipKeepClearAlgorithm$$ExternalSyntheticLambda2.f$1 = rect;
        tvPipKeepClearAlgorithm$$ExternalSyntheticLambda2.f$2 = list;
        tvPipKeepClearAlgorithm$$ExternalSyntheticLambda2.f$3 = z;
        VarHandle.storeStoreFence();
        return tvPipKeepClearAlgorithm$$ExternalSyntheticLambda2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit findMinMoveDown$lambda$18$lambda$17(TvPipKeepClearAlgorithm tvPipKeepClearAlgorithm, Rect rect, List list, boolean z, Rect rect2) {
        if (tvPipKeepClearAlgorithm.intersectsX(rect, rect2)) {
            list.add(new SweepLineEvent(true, -rect2.top, z, false, 8, null));
            list.add(new SweepLineEvent(false, -rect2.bottom, z, false, 8, null));
        }
        return Unit.INSTANCE;
    }

    private final SweepLineEvent findMinMoveUp(Rect rect, Set<Rect> set, Set<Rect> set2) {
        ArrayList arrayList = new ArrayList();
        TvPipKeepClearAlgorithm$$ExternalSyntheticLambda1 tvPipKeepClearAlgorithm$$ExternalSyntheticLambda1 = new TvPipKeepClearAlgorithm$$ExternalSyntheticLambda1(1);
        tvPipKeepClearAlgorithm$$ExternalSyntheticLambda1.f$0 = this;
        tvPipKeepClearAlgorithm$$ExternalSyntheticLambda1.f$1 = rect;
        tvPipKeepClearAlgorithm$$ExternalSyntheticLambda1.f$2 = arrayList;
        VarHandle.storeStoreFence();
        Function1 function1 = (Function1) tvPipKeepClearAlgorithm$$ExternalSyntheticLambda1.invoke(Boolean.FALSE);
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
        Function1 function12 = (Function1) tvPipKeepClearAlgorithm$$ExternalSyntheticLambda1.invoke(Boolean.TRUE);
        Iterator<T> it2 = set2.iterator();
        while (it2.hasNext()) {
            function12.invoke(it2.next());
        }
        return sweepLineFindEarliestGap(arrayList, rect.height() + this.pipAreaPadding, rect.bottom, rect.height());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1 findMinMoveUp$lambda$16(TvPipKeepClearAlgorithm tvPipKeepClearAlgorithm, Rect rect, List list, boolean z) {
        TvPipKeepClearAlgorithm$$ExternalSyntheticLambda2 tvPipKeepClearAlgorithm$$ExternalSyntheticLambda2 = new TvPipKeepClearAlgorithm$$ExternalSyntheticLambda2(1);
        tvPipKeepClearAlgorithm$$ExternalSyntheticLambda2.f$0 = tvPipKeepClearAlgorithm;
        tvPipKeepClearAlgorithm$$ExternalSyntheticLambda2.f$1 = rect;
        tvPipKeepClearAlgorithm$$ExternalSyntheticLambda2.f$2 = list;
        tvPipKeepClearAlgorithm$$ExternalSyntheticLambda2.f$3 = z;
        VarHandle.storeStoreFence();
        return tvPipKeepClearAlgorithm$$ExternalSyntheticLambda2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit findMinMoveUp$lambda$16$lambda$15(TvPipKeepClearAlgorithm tvPipKeepClearAlgorithm, Rect rect, List list, boolean z, Rect rect2) {
        if (tvPipKeepClearAlgorithm.intersectsX(rect, rect2)) {
            list.add(new SweepLineEvent(true, rect2.bottom, z, false, 8, null));
            list.add(new SweepLineEvent(false, rect2.top, z, false, 8, null));
        }
        return Unit.INSTANCE;
    }

    private final Rect findRelaxedMovePosition(int i, Rect rect, Set<Rect> set, Set<Rect> set2) {
        Object obj;
        if (i == 0) {
            return findFreeMovePosition(rect, set, set2);
        }
        ArrayList arrayList = new ArrayList();
        for (Rect rect2 : CollectionsKt___CollectionsKt.toList(set)) {
            set.remove(rect2);
            Rect rectFindRelaxedMovePosition = findRelaxedMovePosition(i - 1, rect, set, set2);
            set.add(rect2);
            if (rectFindRelaxedMovePosition != null) {
                arrayList.add(rectFindRelaxedMovePosition);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int iCandidateCost = candidateCost((Rect) next, rect);
                do {
                    Object next2 = it.next();
                    int iCandidateCost2 = candidateCost((Rect) next2, rect);
                    if (iCandidateCost > iCandidateCost2) {
                        next = next2;
                        iCandidateCost = iCandidateCost2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (Rect) obj;
    }

    private final Rect fromTransformedSpace(Rect rect) {
        boolean zShouldTransformRotate = shouldTransformRotate();
        Size size = this.screenSize;
        int height = zShouldTransformRotate ? size.getHeight() : size.getWidth();
        Size size2 = this.screenSize;
        int width = zShouldTransformRotate ? size2.getWidth() : size2.getHeight();
        int i = 1;
        Point[] pointArr = {new Point(rect.left, rect.top), new Point(rect.right, rect.top), new Point(rect.right, rect.bottom), new Point(rect.left, rect.bottom)};
        for (int i2 = 0; i2 < 4; i2++) {
            Point point = pointArr[i2];
            if (shouldTransformFlipX()) {
                point.x = height - point.x;
            }
            if (shouldTransformFlipY()) {
                point.y = width - point.y;
            }
        }
        if (zShouldTransformRotate) {
            for (int i3 = 0; i3 < 4; i3++) {
                Point point2 = pointArr[i3];
                int width2 = point2.y - this.screenSize.getWidth();
                int i4 = point2.x;
                point2.x = -width2;
                point2.y = i4;
            }
        }
        Point point3 = pointArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(pointArr);
        if (lastIndex != 0) {
            int i5 = point3.y;
            if (1 <= lastIndex) {
                int i6 = 1;
                while (true) {
                    Point point4 = pointArr[i6];
                    int i7 = point4.y;
                    if (i5 > i7) {
                        point3 = point4;
                        i5 = i7;
                    }
                    if (i6 == lastIndex) {
                        break;
                    }
                    i6++;
                }
            }
        }
        point3.getClass();
        int i8 = point3.y;
        Point point5 = pointArr[0];
        int lastIndex2 = ArraysKt___ArraysKt.getLastIndex(pointArr);
        if (lastIndex2 != 0) {
            int i9 = point5.x;
            if (1 <= lastIndex2) {
                int i10 = 1;
                while (true) {
                    Point point6 = pointArr[i10];
                    int i11 = point6.x;
                    if (i9 < i11) {
                        point5 = point6;
                        i9 = i11;
                    }
                    if (i10 == lastIndex2) {
                        break;
                    }
                    i10++;
                }
            }
        }
        point5.getClass();
        int i12 = point5.x;
        Point point7 = pointArr[0];
        int lastIndex3 = ArraysKt___ArraysKt.getLastIndex(pointArr);
        if (lastIndex3 != 0) {
            int i13 = point7.y;
            if (1 <= lastIndex3) {
                int i14 = 1;
                while (true) {
                    Point point8 = pointArr[i14];
                    int i15 = point8.y;
                    if (i13 < i15) {
                        point7 = point8;
                        i13 = i15;
                    }
                    if (i14 == lastIndex3) {
                        break;
                    }
                    i14++;
                }
            }
        }
        point7.getClass();
        int i16 = point7.y;
        Point point9 = pointArr[0];
        int lastIndex4 = ArraysKt___ArraysKt.getLastIndex(pointArr);
        if (lastIndex4 != 0) {
            int i17 = point9.x;
            if (1 <= lastIndex4) {
                while (true) {
                    Point point10 = pointArr[i];
                    int i18 = point10.x;
                    if (i17 > i18) {
                        point9 = point10;
                        i17 = i18;
                    }
                    if (i == lastIndex4) {
                        break;
                    }
                    i++;
                }
            }
        }
        point9.getClass();
        return new Rect(point9.x, i8, i12, i16);
    }

    private final Rect getNearbyStashedPosition(Rect rect, Set<Rect> set) {
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Rect rect2 = this.transformedScreenBounds;
        ArrayList arrayList = new ArrayList();
        Set<Rect> set2 = set;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : set2) {
            if (intersectsX((Rect) obj, rect)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : set2) {
            if (intersectsY((Rect) obj2, rect)) {
                arrayList3.add(obj2);
            }
        }
        Object next5 = null;
        if (!arrayList2.isEmpty()) {
            int i = rect2.bottom;
            if (i - rect.bottom <= rect.top - rect2.top) {
                int i2 = i - this.stashOffset;
                Iterator it = arrayList2.iterator();
                if (it.hasNext()) {
                    next4 = it.next();
                    if (it.hasNext()) {
                        int i3 = ((Rect) next4).bottom;
                        do {
                            Object next6 = it.next();
                            int i4 = ((Rect) next6).bottom;
                            if (i3 < i4) {
                                next4 = next6;
                                i3 = i4;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next4 = null;
                }
                next4.getClass();
                int iMin = Math.min(i2, ((Rect) next4).bottom + this.pipAreaPadding);
                if (iMin > rect.top) {
                    Rect rect3 = new Rect(rect);
                    rect3.offsetTo(rect.left, iMin);
                    arrayList.add(rect3);
                }
            }
            int i5 = rect2.bottom - rect.bottom;
            int i6 = rect.top;
            int i7 = rect2.top;
            if (i5 >= i6 - i7) {
                int iHeight = (i7 - rect.height()) + this.stashOffset;
                Iterator it2 = arrayList2.iterator();
                if (it2.hasNext()) {
                    next3 = it2.next();
                    if (it2.hasNext()) {
                        int i8 = ((Rect) next3).top;
                        do {
                            Object next7 = it2.next();
                            int i9 = ((Rect) next7).top;
                            if (i8 > i9) {
                                next3 = next7;
                                i8 = i9;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next3 = null;
                }
                next3.getClass();
                int iMax = Math.max(iHeight, (((Rect) next3).top - rect.height()) - this.pipAreaPadding);
                if (iMax < rect.top) {
                    Rect rect4 = new Rect(rect);
                    rect4.offsetTo(rect.left, iMax);
                    arrayList.add(rect4);
                }
            }
        }
        if (!arrayList3.isEmpty()) {
            int i10 = rect2.right;
            if (i10 - rect.right <= rect.left - rect2.left) {
                int i11 = i10 - this.stashOffset;
                Iterator it3 = arrayList3.iterator();
                if (it3.hasNext()) {
                    next2 = it3.next();
                    if (it3.hasNext()) {
                        int i12 = ((Rect) next2).right;
                        do {
                            Object next8 = it3.next();
                            int i13 = ((Rect) next8).right;
                            if (i12 < i13) {
                                next2 = next8;
                                i12 = i13;
                            }
                        } while (it3.hasNext());
                    }
                } else {
                    next2 = null;
                }
                next2.getClass();
                int iMin2 = Math.min(i11, ((Rect) next2).right + this.pipAreaPadding);
                if (iMin2 > rect.left) {
                    Rect rect5 = new Rect(rect);
                    rect5.offsetTo(iMin2, rect.top);
                    arrayList.add(rect5);
                }
            }
            int i14 = rect2.right - rect.right;
            int i15 = rect.left;
            int i16 = rect2.left;
            if (i14 >= i15 - i16) {
                int iWidth = (i16 - rect.width()) + this.stashOffset;
                Iterator it4 = arrayList3.iterator();
                if (it4.hasNext()) {
                    next = it4.next();
                    if (it4.hasNext()) {
                        int i17 = ((Rect) next).left;
                        do {
                            Object next9 = it4.next();
                            int i18 = ((Rect) next9).left;
                            if (i17 > i18) {
                                next = next9;
                                i17 = i18;
                            }
                        } while (it4.hasNext());
                    }
                } else {
                    next = null;
                }
                next.getClass();
                int iMax2 = Math.max(iWidth, (((Rect) next).left - rect.width()) - this.pipAreaPadding);
                if (iMax2 < rect.left) {
                    Rect rect6 = new Rect(rect);
                    rect6.offsetTo(iMax2, rect.top);
                    arrayList.add(rect6);
                }
            }
        }
        Iterator it5 = arrayList.iterator();
        if (it5.hasNext()) {
            next5 = it5.next();
            if (it5.hasNext()) {
                Rect rect7 = (Rect) next5;
                int iAbs = Math.abs(rect7.top - rect.top) + Math.abs(rect7.left - rect.left);
                do {
                    Object next10 = it5.next();
                    Rect rect8 = (Rect) next10;
                    int iAbs2 = Math.abs(rect8.top - rect.top) + Math.abs(rect8.left - rect.left);
                    if (iAbs > iAbs2) {
                        next5 = next10;
                        iAbs = iAbs2;
                    }
                } while (it5.hasNext());
            }
        }
        Rect rect9 = (Rect) next5;
        return rect9 == null ? rect : rect9;
    }

    private final Rect getNormalPipAnchorBounds(Size size, Rect rect) {
        if (shouldTransformRotate()) {
            size = new Size(size.getHeight(), size.getWidth());
        }
        Rect rect2 = new Rect();
        if (isPipAnchoredToCorner()) {
            Gravity.apply(85, size.getWidth(), size.getHeight(), rect, rect2);
            return rect2;
        }
        Gravity.apply(5, size.getWidth(), size.getHeight(), rect, rect2);
        return rect2;
    }

    private final int getStashType(Rect rect, Rect rect2) {
        if (rect2 == null) {
            return 0;
        }
        if (rect.left < rect2.left) {
            return 1;
        }
        if (rect.right > rect2.right) {
            return 2;
        }
        if (rect.top < rect2.top) {
            return 4;
        }
        return rect.bottom > rect2.bottom ? 3 : 0;
    }

    private final boolean intersects(Rect rect, Rect rect2) {
        return intersectsX(rect, rect2) && intersectsY(rect, rect2);
    }

    private final boolean intersectsX(Rect rect, Rect rect2) {
        return rect.right >= rect2.left && rect.left <= rect2.right;
    }

    private final boolean intersectsY(Rect rect, Rect rect2) {
        return rect.bottom >= rect2.top && rect.top <= rect2.bottom;
    }

    private final boolean isPipAnchoredToCorner() {
        int i = this.pipGravity;
        return (((i & 7) == 3) || ((i & 7) == 5)) && (((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 48) || ((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 80));
    }

    private final Rect offsetCopy(Rect rect, int i, int i2) {
        Rect rect2 = new Rect(rect);
        rect2.offset(i, i2);
        return rect2;
    }

    private final Rect removePermanentDecors(Rect rect) {
        rect.inset(Insets.subtract(Insets.NONE, this.pipPermanentDecorInsets));
        return rect;
    }

    private final boolean shouldTransformFlipX() {
        int i = this.pipGravity;
        return i == 3 || i == 19 || i == 51 || i == 83 || i == 48 || i == 49;
    }

    private final boolean shouldTransformFlipY() {
        int i = this.pipGravity;
        return i == 51 || i == 53;
    }

    private final boolean shouldTransformRotate() {
        int i = this.pipGravity;
        int i2 = i & 7;
        if (i2 == 3 || i2 == 5) {
            return false;
        }
        int i3 = i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        return i3 == 48 || i3 == 80;
    }

    private final SweepLineEvent sweepLineFindEarliestGap(List<SweepLineEvent> list, int i, int i2, int i3) {
        int pos;
        list.add(new SweepLineEvent(false, i2, true, true));
        if (list.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new Comparator() { // from class: com.android.wm.shell.pip.tv.TvPipKeepClearAlgorithm$sweepLineFindEarliestGap$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(-((TvPipKeepClearAlgorithm.SweepLineEvent) t).getPos()), Integer.valueOf(-((TvPipKeepClearAlgorithm.SweepLineEvent) t2).getPos()));
                }
            });
        }
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            SweepLineEvent sweepLineEvent = list.get(i5);
            if (!sweepLineEvent.getStart()) {
                i4 = sweepLineEvent.getOpen() ? i4 + 1 : i4 - 1;
            }
            if (i4 == 0 && (pos = sweepLineEvent.getPos()) <= i2) {
                int i6 = sweepLineEvent.getStart() ? i3 : i;
                SweepLineEvent sweepLineEvent2 = (SweepLineEvent) CollectionsKt___CollectionsKt.getOrNull(list, i5 + 1);
                if (sweepLineEvent2 == null || sweepLineEvent2.getPos() < pos - i6) {
                    return sweepLineEvent;
                }
            }
        }
        return (SweepLineEvent) CollectionsKt___CollectionsKt.last((List) list);
    }

    private final Rect toTransformedSpace(Rect rect) {
        int width = this.screenSize.getWidth();
        int height = this.screenSize.getHeight();
        int i = 1;
        Point[] pointArr = {new Point(rect.left, rect.top), new Point(rect.right, rect.top), new Point(rect.right, rect.bottom), new Point(rect.left, rect.bottom)};
        if (shouldTransformRotate()) {
            for (int i2 = 0; i2 < 4; i2++) {
                Point point = pointArr[i2];
                int i3 = point.x;
                point.x = point.y;
                point.y = (-i3) + width;
            }
            width = this.screenSize.getHeight();
            height = this.screenSize.getWidth();
        }
        for (int i4 = 0; i4 < 4; i4++) {
            Point point2 = pointArr[i4];
            if (shouldTransformFlipX()) {
                point2.x = width - point2.x;
            }
            if (shouldTransformFlipY()) {
                point2.y = height - point2.y;
            }
        }
        Point point3 = pointArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(pointArr);
        if (lastIndex != 0) {
            int i5 = point3.y;
            if (1 <= lastIndex) {
                int i6 = 1;
                while (true) {
                    Point point4 = pointArr[i6];
                    int i7 = point4.y;
                    if (i5 > i7) {
                        point3 = point4;
                        i5 = i7;
                    }
                    if (i6 == lastIndex) {
                        break;
                    }
                    i6++;
                }
            }
        }
        point3.getClass();
        int i8 = point3.y;
        Point point5 = pointArr[0];
        int lastIndex2 = ArraysKt___ArraysKt.getLastIndex(pointArr);
        if (lastIndex2 != 0) {
            int i9 = point5.x;
            if (1 <= lastIndex2) {
                int i10 = 1;
                while (true) {
                    Point point6 = pointArr[i10];
                    int i11 = point6.x;
                    if (i9 < i11) {
                        point5 = point6;
                        i9 = i11;
                    }
                    if (i10 == lastIndex2) {
                        break;
                    }
                    i10++;
                }
            }
        }
        point5.getClass();
        int i12 = point5.x;
        Point point7 = pointArr[0];
        int lastIndex3 = ArraysKt___ArraysKt.getLastIndex(pointArr);
        if (lastIndex3 != 0) {
            int i13 = point7.y;
            if (1 <= lastIndex3) {
                int i14 = 1;
                while (true) {
                    Point point8 = pointArr[i14];
                    int i15 = point8.y;
                    if (i13 < i15) {
                        point7 = point8;
                        i13 = i15;
                    }
                    if (i14 == lastIndex3) {
                        break;
                    }
                    i14++;
                }
            }
        }
        point7.getClass();
        int i16 = point7.y;
        Point point9 = pointArr[0];
        int lastIndex4 = ArraysKt___ArraysKt.getLastIndex(pointArr);
        if (lastIndex4 != 0) {
            int i17 = point9.x;
            if (1 <= lastIndex4) {
                while (true) {
                    Point point10 = pointArr[i];
                    int i18 = point10.x;
                    if (i17 > i18) {
                        point9 = point10;
                        i17 = i18;
                    }
                    if (i == lastIndex4) {
                        break;
                    }
                    i++;
                }
            }
        }
        point9.getClass();
        return new Rect(point9.x, i8, i12, i16);
    }

    private final Set<Rect> transformAndFilterAreas(Set<Rect> set) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Rect rect : set) {
            Rect transformedSpace = rect.contains(this.movementBounds) ? null : toTransformedSpace(rect);
            if (transformedSpace != null) {
                linkedHashSet.add(transformedSpace);
            }
        }
        return linkedHashSet;
    }

    public final Placement calculatePipPosition(Size size, Set<Rect> set, Set<Rect> set2) {
        Placement placementCalculatePipPositionTransformed = calculatePipPositionTransformed(getNormalPipAnchorBounds(addDecors(size), this.transformedMovementBounds), transformAndFilterAreas(set), transformAndFilterAreas(set2));
        Rect rectRemovePermanentDecors = removePermanentDecors(fromTransformedSpace(placementCalculatePipPositionTransformed.getBounds()));
        Rect rectRemovePermanentDecors2 = removePermanentDecors(fromTransformedSpace(placementCalculatePipPositionTransformed.getAnchorBounds()));
        Rect unstashDestinationBounds = placementCalculatePipPositionTransformed.getUnstashDestinationBounds();
        Rect rectRemovePermanentDecors3 = unstashDestinationBounds != null ? removePermanentDecors(fromTransformedSpace(unstashDestinationBounds)) : null;
        return new Placement(rectRemovePermanentDecors, rectRemovePermanentDecors2, getStashType(rectRemovePermanentDecors, rectRemovePermanentDecors3), rectRemovePermanentDecors3, placementCalculatePipPositionTransformed.getTriggerStash());
    }

    public final double getMaxRestrictedDistanceFraction() {
        return this.maxRestrictedDistanceFraction;
    }

    public final int getPipAreaPadding() {
        return this.pipAreaPadding;
    }

    public final int getStashOffset() {
        return this.stashOffset;
    }

    public final void setGravity(int i) {
        if (this.pipGravity == i) {
            return;
        }
        this.pipGravity = i;
        this.transformedScreenBounds = toTransformedSpace(new Rect(0, 0, this.screenSize.getWidth(), this.screenSize.getHeight()));
        this.transformedMovementBounds = toTransformedSpace(this.movementBounds);
    }

    public final void setMaxRestrictedDistanceFraction(double d) {
        this.maxRestrictedDistanceFraction = d;
    }

    public final void setMovementBounds(Rect rect) {
        if (Intrinsics.areEqual(this.movementBounds, rect)) {
            return;
        }
        this.movementBounds.set(rect);
        this.transformedMovementBounds = toTransformedSpace(this.movementBounds);
    }

    public final void setPipAreaPadding(int i) {
        this.pipAreaPadding = i;
    }

    public final void setPipPermanentDecorInsets(Insets insets) {
        this.pipPermanentDecorInsets = insets;
    }

    public final void setScreenSize(Size size) {
        if (Intrinsics.areEqual(this.screenSize, size)) {
            return;
        }
        this.screenSize = size;
        this.transformedScreenBounds = toTransformedSpace(new Rect(0, 0, this.screenSize.getWidth(), this.screenSize.getHeight()));
        this.transformedMovementBounds = toTransformedSpace(this.transformedMovementBounds);
    }

    public final void setStashOffset(int i) {
        this.stashOffset = i;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SweepLineEvent {
        private final boolean open;
        private final int pos;
        private final boolean start;
        private final boolean unrestricted;

        public SweepLineEvent(boolean z, int i, boolean z2, boolean z3) {
            this.open = z;
            this.pos = i;
            this.unrestricted = z2;
            this.start = z3;
        }

        public static /* synthetic */ SweepLineEvent copy$default(SweepLineEvent sweepLineEvent, boolean z, int i, boolean z2, boolean z3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = sweepLineEvent.open;
            }
            if ((i2 & 2) != 0) {
                i = sweepLineEvent.pos;
            }
            if ((i2 & 4) != 0) {
                z2 = sweepLineEvent.unrestricted;
            }
            if ((i2 & 8) != 0) {
                z3 = sweepLineEvent.start;
            }
            return sweepLineEvent.copy(z, i, z2, z3);
        }

        public final boolean component1() {
            return this.open;
        }

        public final int component2() {
            return this.pos;
        }

        public final boolean component3() {
            return this.unrestricted;
        }

        public final boolean component4() {
            return this.start;
        }

        public final SweepLineEvent copy(boolean z, int i, boolean z2, boolean z3) {
            return new SweepLineEvent(z, i, z2, z3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SweepLineEvent)) {
                return false;
            }
            SweepLineEvent sweepLineEvent = (SweepLineEvent) obj;
            return this.open == sweepLineEvent.open && this.pos == sweepLineEvent.pos && this.unrestricted == sweepLineEvent.unrestricted && this.start == sweepLineEvent.start;
        }

        public final boolean getOpen() {
            return this.open;
        }

        public final int getPos() {
            return this.pos;
        }

        public final boolean getStart() {
            return this.start;
        }

        public final boolean getUnrestricted() {
            return this.unrestricted;
        }

        public int hashCode() {
            return Boolean.hashCode(this.start) + ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.pos, Boolean.hashCode(this.open) * 31, 31), 31, this.unrestricted);
        }

        public String toString() {
            boolean z = this.open;
            int i = this.pos;
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", start=", ")", OplusLockIconView$$ExternalSyntheticOutline0.m("SweepLineEvent(open=", i, ", pos=", ", unrestricted=", z), this.unrestricted, this.start);
        }

        public /* synthetic */ SweepLineEvent(boolean z, int i, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, i, z2, (i2 & 8) != 0 ? false : z3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Placement {
        private final Rect anchorBounds;
        private final Rect bounds;
        private final int stashType;
        private final boolean triggerStash;
        private final Rect unstashDestinationBounds;

        public /* synthetic */ Placement(Rect rect, Rect rect2, int i, Rect rect3, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(rect, rect2, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : rect3, (i2 & 16) != 0 ? false : z);
        }

        public static /* synthetic */ Placement copy$default(Placement placement, Rect rect, Rect rect2, int i, Rect rect3, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                rect = placement.bounds;
            }
            if ((i2 & 2) != 0) {
                rect2 = placement.anchorBounds;
            }
            if ((i2 & 4) != 0) {
                i = placement.stashType;
            }
            if ((i2 & 8) != 0) {
                rect3 = placement.unstashDestinationBounds;
            }
            if ((i2 & 16) != 0) {
                z = placement.triggerStash;
            }
            boolean z2 = z;
            int i3 = i;
            return placement.copy(rect, rect2, i3, rect3, z2);
        }

        public final Rect component1() {
            return this.bounds;
        }

        public final Rect component2() {
            return this.anchorBounds;
        }

        public final int component3() {
            return this.stashType;
        }

        public final Rect component4() {
            return this.unstashDestinationBounds;
        }

        public final boolean component5() {
            return this.triggerStash;
        }

        public final Placement copy(Rect rect, Rect rect2, int i, Rect rect3, boolean z) {
            return new Placement(rect, rect2, i, rect3, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Placement)) {
                return false;
            }
            Placement placement = (Placement) obj;
            return Intrinsics.areEqual(this.bounds, placement.bounds) && Intrinsics.areEqual(this.anchorBounds, placement.anchorBounds) && this.stashType == placement.stashType && Intrinsics.areEqual(this.unstashDestinationBounds, placement.unstashDestinationBounds) && this.triggerStash == placement.triggerStash;
        }

        public final Rect getAnchorBounds() {
            return this.anchorBounds;
        }

        public final Rect getBounds() {
            return this.bounds;
        }

        public final int getStashType() {
            return this.stashType;
        }

        public final boolean getTriggerStash() {
            return this.triggerStash;
        }

        public final Rect getUnstashDestinationBounds() {
            return this.unstashDestinationBounds;
        }

        public final Rect getUnstashedBounds() {
            Rect rect = this.unstashDestinationBounds;
            return rect == null ? this.bounds : rect;
        }

        public int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.stashType, EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.anchorBounds, this.bounds.hashCode() * 31, 31), 31);
            Rect rect = this.unstashDestinationBounds;
            return Boolean.hashCode(this.triggerStash) + ((iM + (rect == null ? 0 : rect.hashCode())) * 31);
        }

        public String toString() {
            Rect rect = this.bounds;
            Rect rect2 = this.anchorBounds;
            int i = this.stashType;
            Rect rect3 = this.unstashDestinationBounds;
            boolean z = this.triggerStash;
            StringBuilder sb = new StringBuilder("Placement(bounds=");
            sb.append(rect);
            sb.append(", anchorBounds=");
            sb.append(rect2);
            sb.append(", stashType=");
            sb.append(i);
            sb.append(", unstashDestinationBounds=");
            sb.append(rect3);
            sb.append(", triggerStash=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, z);
        }

        public Placement(Rect rect, Rect rect2, int i, Rect rect3, boolean z) {
            this.bounds = rect;
            this.anchorBounds = rect2;
            this.stashType = i;
            this.unstashDestinationBounds = rect3;
            this.triggerStash = z;
        }
    }

    private final Rect findRelaxedMovePosition(Rect rect, Set<Rect> set, Set<Rect> set2) {
        return findRelaxedMovePosition(1, rect, CollectionsKt___CollectionsKt.toMutableSet(set), set2);
    }
}
