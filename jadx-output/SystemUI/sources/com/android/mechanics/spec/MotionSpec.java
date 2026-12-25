package com.android.mechanics.spec;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.mechanics.spec.DirectionalMotionSpec;
import com.android.mechanics.spring.SpringParameters;
import com.android.mechanics.spring.SpringParametersKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MotionSpec {
    public static final Companion Companion = new Companion();
    public static final long DefaultResetSpring = SpringParametersKt.SpringParameters(1400.0f, 1.0f);
    private static final MotionSpec Identity;
    private static final MotionSpec InitiallyUndefined;
    private final DirectionalMotionSpec maxDirection;
    private final DirectionalMotionSpec minDirection;
    public final long resetSpring;
    private final Map<SegmentKey, Function4> segmentHandlers;
    private final List<SemanticValue> semantics;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final MotionSpec getIdentity() {
            return MotionSpec.Identity;
        }

        public final MotionSpec getInitiallyUndefined() {
            return MotionSpec.InitiallyUndefined;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        DirectionalMotionSpec.Companion companion = DirectionalMotionSpec.Companion;
        Identity = new MotionSpec(companion.getIdentity(), null, 0L, null, null, 30);
        InitiallyUndefined = new MotionSpec(companion.getInitiallyUndefined$frameworks__libs__systemui__mechanics__android_common__mechanics(), null, 0L, 0 == true ? 1 : 0, null, 30);
    }

    public /* synthetic */ MotionSpec(DirectionalMotionSpec directionalMotionSpec, DirectionalMotionSpec directionalMotionSpec2, long j, Map map, List list, int i) {
        this(directionalMotionSpec, (i & 2) != 0 ? directionalMotionSpec : directionalMotionSpec2, (i & 4) != 0 ? DefaultResetSpring : j, (i & 8) != 0 ? MapsKt__MapsKt.emptyMap() : map, (i & 16) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
    }

    public final DirectionalMotionSpec component1() {
        return this.maxDirection;
    }

    public final DirectionalMotionSpec component2() {
        return this.minDirection;
    }

    public final Map<SegmentKey, Function4> component4() {
        return this.segmentHandlers;
    }

    public final List<SemanticValue> component5() {
        return this.semantics;
    }

    public final boolean containsSegment(SegmentKey segmentKey) {
        return get(segmentKey.getDirection()).findSegmentIndex(segmentKey) != -1;
    }

    /* renamed from: copy-vb50M2U, reason: not valid java name */
    public final MotionSpec m5212copyvb50M2U(DirectionalMotionSpec directionalMotionSpec, DirectionalMotionSpec directionalMotionSpec2, long j, Map<SegmentKey, ? extends Function4> map, List<? extends SemanticValue> list) {
        return new MotionSpec(directionalMotionSpec, directionalMotionSpec2, j, map, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MotionSpec)) {
            return false;
        }
        MotionSpec motionSpec = (MotionSpec) obj;
        return Intrinsics.areEqual(this.maxDirection, motionSpec.maxDirection) && Intrinsics.areEqual(this.minDirection, motionSpec.minDirection) && SpringParameters.m5279equalsimpl0(this.resetSpring, motionSpec.resetSpring) && Intrinsics.areEqual(this.segmentHandlers, motionSpec.segmentHandlers) && Intrinsics.areEqual(this.semantics, motionSpec.semantics);
    }

    public final DirectionalMotionSpec get(InputDirection inputDirection) {
        int iOrdinal = inputDirection.ordinal();
        if (iOrdinal == 0) {
            return this.minDirection;
        }
        if (iOrdinal == 1) {
            return this.maxDirection;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final DirectionalMotionSpec getMaxDirection() {
        return this.maxDirection;
    }

    public final DirectionalMotionSpec getMinDirection() {
        return this.minDirection;
    }

    /* renamed from: getResetSpring-Xm82nJY, reason: not valid java name */
    public final long m5213getResetSpringXm82nJY() {
        return this.resetSpring;
    }

    public final Map<SegmentKey, Function4> getSegmentHandlers() {
        return this.segmentHandlers;
    }

    public final List<SemanticValue> getSemantics() {
        return this.semantics;
    }

    public final int hashCode() {
        int iHashCode = (this.minDirection.hashCode() + (this.maxDirection.hashCode() * 31)) * 31;
        SpringParameters.Companion companion = SpringParameters.Companion;
        return this.semantics.hashCode() + ((this.segmentHandlers.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(iHashCode, 31, this.resetSpring)) * 31);
    }

    public final SegmentData onChangeSegment$frameworks__libs__systemui__mechanics__android_common__mechanics(SegmentData segmentData, float f, InputDirection inputDirection) {
        SegmentData segmentData2;
        Function4 function4 = this.segmentHandlers.get(segmentData.getKey());
        return (function4 == null || (segmentData2 = (SegmentData) function4.invoke(this, segmentData, Float.valueOf(f), inputDirection)) == null) ? segmentAtInput(f, inputDirection) : segmentData2;
    }

    public final SegmentData segmentAtInput(float f, InputDirection inputDirection) {
        if (Math.abs(f) > Float.MAX_VALUE) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return null;
        }
        DirectionalMotionSpec directionalMotionSpec = get(inputDirection);
        int iFindBreakpointIndex = directionalMotionSpec.findBreakpointIndex(f);
        if (inputDirection == InputDirection.Min && directionalMotionSpec.getBreakpoints().get(iFindBreakpointIndex).getPosition() == f) {
            iFindBreakpointIndex--;
        }
        return new SegmentData(this, directionalMotionSpec.getBreakpoints().get(iFindBreakpointIndex), directionalMotionSpec.getBreakpoints().get(iFindBreakpointIndex + 1), inputDirection, directionalMotionSpec.getMappings().get(iFindBreakpointIndex), directionalMotionSpec.getHaptics().get(iFindBreakpointIndex));
    }

    public final <T> T semanticState(SemanticKey semanticKey, SegmentKey segmentKey) {
        SegmentSemanticValues segmentSemanticValues;
        DirectionalMotionSpec directionalMotionSpec = get(segmentKey.getDirection());
        List<SegmentSemanticValues> semantics = directionalMotionSpec.getSemantics();
        int size = semantics.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                segmentSemanticValues = null;
                break;
            }
            segmentSemanticValues = semantics.get(i);
            if (Intrinsics.areEqual(segmentSemanticValues.getKey(), semanticKey)) {
                break;
            }
            i++;
        }
        SegmentSemanticValues segmentSemanticValues2 = segmentSemanticValues;
        if (segmentSemanticValues2 == null) {
            return (T) semanticState(semanticKey);
        }
        int iFindSegmentIndex = directionalMotionSpec.findSegmentIndex(segmentKey);
        if (iFindSegmentIndex >= 0) {
            return (T) segmentSemanticValues2.getValues().get(iFindSegmentIndex);
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final List<SemanticValue> semantics(SegmentKey segmentKey) {
        DirectionalMotionSpec directionalMotionSpec = get(segmentKey.getDirection());
        int iFindSegmentIndex = directionalMotionSpec.findSegmentIndex(segmentKey);
        if (iFindSegmentIndex < 0) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        List<SegmentSemanticValues> semantics = directionalMotionSpec.getSemantics();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(semantics, 10));
        Iterator<T> it = semantics.iterator();
        while (it.hasNext()) {
            arrayList.add(((SegmentSemanticValues) it.next()).get(iFindSegmentIndex));
        }
        return arrayList;
    }

    public String toString() {
        return MotionSpecDebugFormatterKt.toDebugString(this);
    }

    public MotionSpec(DirectionalMotionSpec directionalMotionSpec, DirectionalMotionSpec directionalMotionSpec2, long j, Map map, List list) {
        this.maxDirection = directionalMotionSpec;
        this.minDirection = directionalMotionSpec2;
        this.resetSpring = j;
        this.segmentHandlers = map;
        this.semantics = list;
    }

    public final <T> T semanticState(SemanticKey semanticKey) {
        SemanticValue semanticValue;
        List<SemanticValue> list = this.semantics;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                semanticValue = null;
                break;
            }
            semanticValue = list.get(i);
            if (Intrinsics.areEqual(semanticValue.getKey(), semanticKey)) {
                break;
            }
            i++;
        }
        SemanticValue semanticValue2 = semanticValue;
        if (semanticValue2 != null) {
            return (T) semanticValue2.getValue();
        }
        return null;
    }
}
