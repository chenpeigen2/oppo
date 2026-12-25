package com.android.mechanics.spec;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics;
import com.android.mechanics.spec.Breakpoint;
import com.android.mechanics.spec.Mapping;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DirectionalMotionSpec {
    public static final Companion Companion = new Companion();
    private static final DirectionalMotionSpec Identity;
    private static final DirectionalMotionSpec InitiallyUndefined;
    private final Map<BreakpointKey, Integer> breakpointIndexByKey;
    private final List<Breakpoint> breakpoints;
    private final List<SegmentHaptics> haptics;
    private final List<Mapping> mappings;
    private final List<SegmentSemanticValues> semantics;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final DirectionalMotionSpec getIdentity() {
            return DirectionalMotionSpec.Identity;
        }

        public final DirectionalMotionSpec getInitiallyUndefined$frameworks__libs__systemui__mechanics__android_common__mechanics() {
            return DirectionalMotionSpec.InitiallyUndefined;
        }
    }

    static {
        Breakpoint.Companion companion = Breakpoint.Companion;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Breakpoint[]{companion.getMinLimit(), companion.getMaxLimit()});
        List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(Mapping.Identity.INSTANCE);
        SegmentHaptics.None none = SegmentHaptics.None.INSTANCE;
        Identity = new DirectionalMotionSpec(listListOf, listListOf2, CollectionsKt__CollectionsJVMKt.listOf(none));
        InitiallyUndefined = new DirectionalMotionSpec(CollectionsKt__CollectionsKt.listOf((Object[]) new Breakpoint[]{companion.getMinLimit(), companion.getMaxLimit()}), CollectionsKt__CollectionsJVMKt.listOf(new DirectionalMotionSpec$Companion$InitiallyUndefined$1()), CollectionsKt__CollectionsJVMKt.listOf(none));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DirectionalMotionSpec(List<Breakpoint> list, List<? extends Mapping> list2, List<? extends SegmentHaptics> list3, List<? extends SegmentSemanticValues> list4) {
        List listEmptyList;
        this.breakpoints = list;
        this.mappings = list2;
        this.haptics = list3;
        this.semantics = list4;
        if (list.size() < 2) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            throw null;
        }
        Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) list);
        Breakpoint.Companion companion = Breakpoint.Companion;
        if (!Intrinsics.areEqual(objFirst, companion.getMinLimit())) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            throw null;
        }
        if (!Intrinsics.areEqual(CollectionsKt___CollectionsKt.last((List) list), companion.getMaxLimit())) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            throw null;
        }
        Iterator<T> it = list.iterator();
        int i = 0;
        if (it.hasNext()) {
            ArrayList arrayList = new ArrayList();
            Object next = it.next();
            while (it.hasNext()) {
                Object next2 = it.next();
                arrayList.add(Boolean.valueOf(((Breakpoint) next).compareTo((Breakpoint) next2) <= 0));
                next = next2;
            }
            listEmptyList = arrayList;
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List list5 = listEmptyList;
        if (!(list5 instanceof Collection) || !list5.isEmpty()) {
            Iterator it2 = list5.iterator();
            while (it2.hasNext()) {
                if (!((Boolean) it2.next()).booleanValue()) {
                    List<Breakpoint> list6 = this.breakpoints;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10));
                    for (Breakpoint breakpoint : list6) {
                        arrayList2.add(breakpoint.getKey() + "@" + breakpoint.getPosition());
                    }
                    Path$$ExternalSyntheticBUOutline0.m((Object) arrayList2, "Breakpoints are not sorted ascending ");
                    throw null;
                }
            }
        }
        if (this.mappings.size() != this.breakpoints.size() - 1) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            throw null;
        }
        if (this.haptics.size() != this.breakpoints.size() - 1) {
            throw new IllegalArgumentException((this.haptics.size() + " segment haptics were provided but " + (this.breakpoints.size() - 1) + " are required").toString());
        }
        List<Breakpoint> list7 = this.breakpoints;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list7, 10));
        for (Object obj : list7) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            arrayList3.add(TuplesKt.to(((Breakpoint) obj).getKey(), Integer.valueOf(i)));
            i = i2;
        }
        this.breakpointIndexByKey = MapsKt__MapsKt.toMap(arrayList3);
        for (SegmentSemanticValues segmentSemanticValues : this.semantics) {
            if (segmentSemanticValues.getValues().size() != this.mappings.size()) {
                SemanticKey key = segmentSemanticValues.getKey();
                int size = segmentSemanticValues.getValues().size();
                int size2 = this.mappings.size();
                StringBuilder sb = new StringBuilder("Semantics ");
                sb.append(key);
                sb.append(" contains ");
                sb.append(size);
                sb.append(" values vs ");
                Path$$ExternalSyntheticBUOutline0.m$1((Object) SurfaceContainer$$ExternalSyntheticOutline0.m(size2, " expected", sb));
                throw null;
            }
        }
    }

    public final List<Breakpoint> component1() {
        return this.breakpoints;
    }

    public final List<Mapping> component2() {
        return this.mappings;
    }

    public final List<SegmentHaptics> component3() {
        return this.haptics;
    }

    public final List<SegmentSemanticValues> component4() {
        return this.semantics;
    }

    public final DirectionalMotionSpec copy(List<Breakpoint> list, List<? extends Mapping> list2, List<? extends SegmentHaptics> list3, List<? extends SegmentSemanticValues> list4) {
        return new DirectionalMotionSpec(list, list2, list3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DirectionalMotionSpec)) {
            return false;
        }
        DirectionalMotionSpec directionalMotionSpec = (DirectionalMotionSpec) obj;
        return Intrinsics.areEqual(this.breakpoints, directionalMotionSpec.breakpoints) && Intrinsics.areEqual(this.mappings, directionalMotionSpec.mappings) && Intrinsics.areEqual(this.haptics, directionalMotionSpec.haptics) && Intrinsics.areEqual(this.semantics, directionalMotionSpec.semantics);
    }

    public final int findBreakpointIndex(float f) {
        if (Math.abs(f) > Float.MAX_VALUE) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return 0;
        }
        List<Breakpoint> list = this.breakpoints;
        Float fValueOf = Float.valueOf(f);
        int size = list.size();
        DirectionalMotionSpec$findBreakpointIndex$$inlined$binarySearchBy$default$1 directionalMotionSpec$findBreakpointIndex$$inlined$binarySearchBy$default$1 = new DirectionalMotionSpec$findBreakpointIndex$$inlined$binarySearchBy$default$1();
        directionalMotionSpec$findBreakpointIndex$$inlined$binarySearchBy$default$1.$key = fValueOf;
        VarHandle.storeStoreFence();
        int iBinarySearch = CollectionsKt__CollectionsKt.binarySearch(list, 0, size, directionalMotionSpec$findBreakpointIndex$$inlined$binarySearchBy$default$1);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        }
        if (iBinarySearch < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return 0;
        }
        if (iBinarySearch < this.breakpoints.size() - 1) {
            return iBinarySearch;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        return 0;
    }

    public final int findSegmentIndex(SegmentKey segmentKey) {
        Integer num = this.breakpointIndexByKey.get(segmentKey.getMinBreakpoint());
        if (num == null) {
            return -1;
        }
        int iIntValue = num.intValue();
        if (Intrinsics.areEqual(this.breakpoints.get(iIntValue + 1).getKey(), segmentKey.getMaxBreakpoint())) {
            return iIntValue;
        }
        return -1;
    }

    public final List<Breakpoint> getBreakpoints() {
        return this.breakpoints;
    }

    public final List<SegmentHaptics> getHaptics() {
        return this.haptics;
    }

    public final List<Mapping> getMappings() {
        return this.mappings;
    }

    public final List<SegmentSemanticValues> getSemantics() {
        return this.semantics;
    }

    public final int hashCode() {
        return this.semantics.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.breakpoints.hashCode() * 31, 31, this.mappings), 31, this.haptics);
    }

    public String toString() {
        return MotionSpecDebugFormatterKt.toDebugString(this);
    }

    public final int findBreakpointIndex(BreakpointKey breakpointKey) {
        Integer num = this.breakpointIndexByKey.get(breakpointKey);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public /* synthetic */ DirectionalMotionSpec(List list, List list2, List list3) {
        this(list, list2, list3, CollectionsKt__CollectionsKt.emptyList());
    }
}
