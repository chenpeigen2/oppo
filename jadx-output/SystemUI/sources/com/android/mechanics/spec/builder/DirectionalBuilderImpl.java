package com.android.mechanics.spec.builder;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.BreakpointHaptics;
import com.android.mechanics.haptics.SegmentHaptics;
import com.android.mechanics.spec.Breakpoint;
import com.android.mechanics.spec.BreakpointKey;
import com.android.mechanics.spec.DirectionalMotionSpec;
import com.android.mechanics.spec.Guarantee;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.SemanticKey;
import com.android.mechanics.spec.SemanticValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class DirectionalBuilderImpl implements DirectionalBuilderScope {
    private BreakpointKey breakpointKey;
    public final long defaultSpring;
    private final List<Breakpoint> breakpoints = CollectionsKt__CollectionsKt.mutableListOf(Breakpoint.Companion.getMinLimit());
    private final List<SegmentSemanticValuesBuilder> semantics = new ArrayList();
    private final List<Mapping> mappings = new ArrayList();
    private final List<SegmentHaptics> segmentHaptics = new ArrayList();
    private SegmentHaptics currentSegmentHaptics = SegmentHaptics.None.INSTANCE;
    public float sourceValue = Float.NaN;
    public float targetValue = Float.NaN;
    public float fractionalMapping = Float.NaN;
    public float breakpointPosition = Float.NaN;

    public DirectionalBuilderImpl(long j, List list) {
        this.defaultSpring = j;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SemanticValue semanticValue = (SemanticValue) it.next();
            getSemantics$frameworks__libs__systemui__mechanics__android_common__mechanics(semanticValue.getKey()).set(0, semanticValue.getValue());
        }
    }

    public final DirectionalMotionSpec build() {
        if (this.mappings.size() != this.breakpoints.size() - 1) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return null;
        }
        if (this.segmentHaptics.size() != this.breakpoints.size() - 1) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return null;
        }
        if (!Intrinsics.areEqual(CollectionsKt___CollectionsKt.last((List) this.breakpoints), Breakpoint.Companion.getMaxLimit())) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return null;
        }
        int size = this.mappings.size();
        List<SegmentSemanticValuesBuilder> list = this.semantics;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((SegmentSemanticValuesBuilder) it.next()).build(size));
        }
        return new DirectionalMotionSpec(CollectionsKt___CollectionsKt.toList(this.breakpoints), CollectionsKt___CollectionsKt.toList(this.mappings), CollectionsKt___CollectionsKt.toList(this.segmentHaptics), arrayList);
    }

    public final void continueWithFixedValueImpl() {
        if (Math.abs(this.sourceValue) > Float.MAX_VALUE) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return;
        }
        this.mappings.add(new Mapping.Fixed(this.sourceValue));
        this.segmentHaptics.add(this.currentSegmentHaptics);
        this.sourceValue = Float.NaN;
    }

    /* renamed from: doAddBreakpointImpl-La0_ouQ, reason: not valid java name */
    public final Breakpoint m5214doAddBreakpointImplLa0_ouQ(long j, Guarantee guarantee, BreakpointHaptics breakpointHaptics) {
        Breakpoint.Companion companion = Breakpoint.Companion;
        BreakpointKey breakpointKey = this.breakpointKey;
        if (breakpointKey == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return null;
        }
        Breakpoint breakpointM5211xb11c5ed7 = companion.m5211xb11c5ed7(breakpointKey, this.breakpointPosition, j, guarantee, breakpointHaptics);
        this.breakpoints.add(breakpointM5211xb11c5ed7);
        this.breakpointPosition = Float.NaN;
        this.breakpointKey = null;
        return breakpointM5211xb11c5ed7;
    }

    public final void finalizeBuilderFn(Breakpoint breakpoint) {
        m5215finalizeBuilderFnVpjdckA(breakpoint.getPosition(), breakpoint.getKey(), breakpoint.getBreakpointHaptics(), breakpoint.m5210getSpringXm82nJY(), breakpoint.getGuarantee(), CollectionsKt__CollectionsKt.emptyList());
    }

    /* renamed from: finalizeBuilderFn-VpjdckA, reason: not valid java name */
    public final void m5215finalizeBuilderFnVpjdckA(float f, BreakpointKey breakpointKey, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, List<? extends SemanticValue> list) {
        if (Float.isNaN(this.targetValue) && Float.isNaN(this.fractionalMapping)) {
            if (this.mappings.size() != this.breakpoints.size()) {
                Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                return;
            } else if (this.segmentHaptics.size() != this.breakpoints.size()) {
                Path$$ExternalSyntheticBUOutline0.m((Object) MutableVectorKt$$ExternalSyntheticOutline0.m("Total segment haptics: ", this.segmentHaptics.size(), this.breakpoints.size(), ". A total of ", " was expected"));
                return;
            }
        } else if (this.mappings.size() != this.breakpoints.size() - 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return;
        } else if (this.segmentHaptics.size() != this.breakpoints.size() - 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return;
        }
        if (Intrinsics.areEqual(breakpointKey, BreakpointKey.Companion.getMaxLimit())) {
            if (!Float.isNaN(this.targetValue)) {
                Path$$ExternalSyntheticBUOutline0.m$1("cant specify target value for last segment");
                return;
            } else if (!list.isEmpty()) {
                Path$$ExternalSyntheticBUOutline0.m$1("cant specify semantics for last breakpoint");
                return;
            }
        } else {
            if (Math.abs(f) > Float.MAX_VALUE) {
                Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                return;
            }
            if (f <= ((Breakpoint) CollectionsKt___CollectionsKt.last((List) this.breakpoints)).getPosition()) {
                throw new IllegalStateException(("Breakpoint " + CollectionsKt___CollectionsKt.last((List<? extends Object>) this.breakpoints) + " placed after partial sequence (end=" + f + ")").toString());
            }
        }
        toBreakpointImpl(f, breakpointKey, list);
        m5214doAddBreakpointImplLa0_ouQ(j, guarantee, breakpointHaptics);
    }

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: fixedValue-yRiQpYE, reason: not valid java name */
    public CanBeLastSegment mo5216fixedValueyRiQpYE(float f, float f2, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List<? extends SemanticValue> list) {
        toBreakpointImpl(f, breakpointKey, list);
        m5223jumpToImpl6jUyM0U(f2, j, guarantee, breakpointHaptics);
        continueWithFixedValueImpl();
        return CanBeLastSegmentImpl.INSTANCE;
    }

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: fixedValueFromCurrent-yRiQpYE, reason: not valid java name */
    public CanBeLastSegment mo5217fixedValueFromCurrentyRiQpYE(float f, float f2, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List<? extends SemanticValue> list) {
        toBreakpointImpl(f, breakpointKey, list);
        m5222jumpByImpl6jUyM0U(f2, j, guarantee, breakpointHaptics);
        continueWithFixedValueImpl();
        return CanBeLastSegmentImpl.INSTANCE;
    }

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: fractionalInput-A-c4XoU, reason: not valid java name */
    public CanBeLastSegment mo5218fractionalInputAc4XoU(float f, float f2, float f3, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List<? extends SemanticValue> list) {
        toBreakpointImpl(f, breakpointKey, list);
        m5223jumpToImpl6jUyM0U(f2, j, guarantee, breakpointHaptics);
        if (Math.abs(this.sourceValue) <= Float.MAX_VALUE) {
            this.fractionalMapping = f3;
            return CanBeLastSegmentImpl.INSTANCE;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        return null;
    }

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: fractionalInputFromCurrent-A-c4XoU, reason: not valid java name */
    public CanBeLastSegment mo5219fractionalInputFromCurrentAc4XoU(float f, float f2, float f3, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List<? extends SemanticValue> list) {
        toBreakpointImpl(f, breakpointKey, list);
        m5222jumpByImpl6jUyM0U(f3, j, guarantee, breakpointHaptics);
        if (Math.abs(this.sourceValue) <= Float.MAX_VALUE) {
            this.fractionalMapping = f2;
            return CanBeLastSegmentImpl.INSTANCE;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        return null;
    }

    public final List<Breakpoint> getBreakpoints$frameworks__libs__systemui__mechanics__android_common__mechanics() {
        return this.breakpoints;
    }

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: getDefaultSpring-Xm82nJY, reason: not valid java name */
    public long mo5220getDefaultSpringXm82nJY() {
        return this.defaultSpring;
    }

    public final List<Mapping> getMappings$frameworks__libs__systemui__mechanics__android_common__mechanics() {
        return this.mappings;
    }

    public final List<SegmentHaptics> getSegmentHaptics$frameworks__libs__systemui__mechanics__android_common__mechanics() {
        return this.segmentHaptics;
    }

    public final <T> SegmentSemanticValuesBuilder getSemantics$frameworks__libs__systemui__mechanics__android_common__mechanics(SemanticKey semanticKey) {
        T next;
        Iterator<T> it = this.semantics.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = (T) null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((SegmentSemanticValuesBuilder) next).getKey(), semanticKey)) {
                break;
            }
        }
        SegmentSemanticValuesBuilder segmentSemanticValuesBuilder = next;
        if (segmentSemanticValuesBuilder != null) {
            return segmentSemanticValuesBuilder;
        }
        SegmentSemanticValuesBuilder segmentSemanticValuesBuilder2 = new SegmentSemanticValuesBuilder(semanticKey);
        this.semantics.add(segmentSemanticValuesBuilder2);
        return segmentSemanticValuesBuilder2;
    }

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    public <T> void haptics(SegmentHaptics segmentHaptics, Function1 function1) {
        this.currentSegmentHaptics = segmentHaptics;
        try {
            function1.invoke(this);
        } finally {
            this.currentSegmentHaptics = SegmentHaptics.None.INSTANCE;
        }
    }

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: identity-yRiQpYE, reason: not valid java name */
    public /* bridge */ /* synthetic */ CanBeLastSegment mo5221identityyRiQpYE(float f, float f2, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List list) {
        return super.mo5221identityyRiQpYE(f, f2, breakpointHaptics, j, guarantee, breakpointKey, list);
    }

    /* renamed from: jumpByImpl-6jUyM0U, reason: not valid java name */
    public final void m5222jumpByImpl6jUyM0U(float f, long j, Guarantee guarantee, BreakpointHaptics breakpointHaptics) {
        if (!Float.isNaN(this.sourceValue)) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        } else {
            this.sourceValue = ((Mapping) CollectionsKt___CollectionsKt.last((List) this.mappings)).map(m5214doAddBreakpointImplLa0_ouQ(j, guarantee, breakpointHaptics).getPosition()) + f;
        }
    }

    /* renamed from: jumpToImpl-6jUyM0U, reason: not valid java name */
    public final void m5223jumpToImpl6jUyM0U(float f, long j, Guarantee guarantee, BreakpointHaptics breakpointHaptics) {
        if (!Float.isNaN(this.sourceValue)) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        } else {
            m5214doAddBreakpointImplLa0_ouQ(j, guarantee, breakpointHaptics);
            this.sourceValue = f;
        }
    }

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: mapping-C4nXjoE, reason: not valid java name */
    public CanBeLastSegment mo5224mappingC4nXjoE(float f, long j, Guarantee guarantee, BreakpointKey breakpointKey, List<? extends SemanticValue> list, BreakpointHaptics breakpointHaptics, Mapping mapping) {
        toBreakpointImpl(f, breakpointKey, list);
        if (!Float.isNaN(this.sourceValue)) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return null;
        }
        m5214doAddBreakpointImplLa0_ouQ(j, guarantee, breakpointHaptics);
        this.mappings.add(mapping);
        this.segmentHaptics.add(this.currentSegmentHaptics);
        return CanBeLastSegmentImpl.INSTANCE;
    }

    public final void prepareBuilderFn(Mapping mapping, SegmentHaptics segmentHaptics, List<? extends SemanticValue> list) {
        if (this.mappings.size() != this.breakpoints.size() - 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return;
        }
        if (this.segmentHaptics.size() != this.breakpoints.size() - 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return;
        }
        this.mappings.add(mapping);
        this.segmentHaptics.add(segmentHaptics);
        int size = this.mappings.size() - 1;
        for (SemanticValue semanticValue : list) {
            getSemantics$frameworks__libs__systemui__mechanics__android_common__mechanics(semanticValue.getKey()).set(size, semanticValue.getValue());
        }
    }

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: target-A-c4XoU, reason: not valid java name */
    public void mo5225targetAc4XoU(float f, float f2, float f3, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List<? extends SemanticValue> list) {
        toBreakpointImpl(f, breakpointKey, list);
        m5223jumpToImpl6jUyM0U(f2, j, guarantee, breakpointHaptics);
        if (Math.abs(this.sourceValue) <= Float.MAX_VALUE) {
            this.targetValue = f3;
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        }
    }

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: targetFromCurrent-A-c4XoU, reason: not valid java name */
    public void mo5226targetFromCurrentAc4XoU(float f, float f2, float f3, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List<? extends SemanticValue> list) {
        toBreakpointImpl(f, breakpointKey, list);
        m5222jumpByImpl6jUyM0U(f3, j, guarantee, breakpointHaptics);
        if (Math.abs(this.sourceValue) <= Float.MAX_VALUE) {
            this.targetValue = f2;
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        }
    }

    public final void toBreakpointImpl(float f, BreakpointKey breakpointKey, List list) {
        Mapping linear;
        if (!Float.isNaN(this.breakpointPosition)) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return;
        }
        if (this.breakpointKey != null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return;
        }
        if (f < ((Breakpoint) CollectionsKt___CollectionsKt.last((List) this.breakpoints)).getPosition()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Breakpoint position specified is before last breakpoint");
            return;
        }
        if (!Float.isNaN(this.targetValue) || !Float.isNaN(this.fractionalMapping)) {
            if (Float.isNaN(this.sourceValue)) {
                Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                return;
            }
            float position = ((Breakpoint) CollectionsKt___CollectionsKt.last((List) this.breakpoints)).getPosition();
            float f2 = f - position;
            if (f2 == 0.0f) {
                linear = new Mapping.Fixed(this.sourceValue);
            } else {
                if (Float.isNaN(this.fractionalMapping)) {
                    this.fractionalMapping = (this.targetValue - this.sourceValue) / f2;
                } else {
                    this.targetValue = this.sourceValue + (f2 * this.fractionalMapping);
                }
                float f3 = this.sourceValue;
                float f4 = this.fractionalMapping;
                linear = new Mapping.Linear(f4, f3 - (position * f4));
            }
            this.mappings.add(linear);
            this.segmentHaptics.add(this.currentSegmentHaptics);
            this.targetValue = Float.NaN;
            this.sourceValue = Float.NaN;
            this.fractionalMapping = Float.NaN;
        }
        this.breakpointPosition = f;
        this.breakpointKey = breakpointKey;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SemanticValue semanticValue = (SemanticValue) it.next();
            SemanticKey semanticKeyComponent1 = semanticValue.component1();
            getSemantics$frameworks__libs__systemui__mechanics__android_common__mechanics(semanticKeyComponent1).set(this.mappings.size(), semanticValue.value);
        }
    }

    public final List<SegmentSemanticValuesBuilder> getSemantics$frameworks__libs__systemui__mechanics__android_common__mechanics() {
        return this.semantics;
    }
}
