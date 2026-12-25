package com.android.mechanics.spec.builder;

import com.android.mechanics.haptics.BreakpointHaptics;
import com.android.mechanics.haptics.SegmentHaptics;
import com.android.mechanics.spec.BreakpointKey;
import com.android.mechanics.spec.Guarantee;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.SemanticValue;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface DirectionalBuilderScope {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: fixedValue-yRiQpYE$default, reason: not valid java name */
    static /* synthetic */ CanBeLastSegment m5227fixedValueyRiQpYE$default(DirectionalBuilderScope directionalBuilderScope, float f, float f2, List list, int i) {
        BreakpointHaptics.None none = BreakpointHaptics.None.INSTANCE;
        long jMo5220getDefaultSpringXm82nJY = ((DirectionalBuilderImpl) directionalBuilderScope).mo5220getDefaultSpringXm82nJY();
        Guarantee.None none2 = Guarantee.None.INSTANCE;
        BreakpointKey breakpointKey = new BreakpointKey((String) null, 3);
        if ((i & 64) != 0) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        return ((DirectionalBuilderImpl) directionalBuilderScope).mo5216fixedValueyRiQpYE(f, f2, none, jMo5220getDefaultSpringXm82nJY, none2, breakpointKey, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: fractionalInput-A-c4XoU$default, reason: not valid java name */
    static /* synthetic */ void m5228fractionalInputAc4XoU$default(DirectionalEffectBuilderScope directionalEffectBuilderScope, float f, float f2, float f3, Guarantee guarantee, int i) {
        BreakpointHaptics.None none = BreakpointHaptics.None.INSTANCE;
        long jMo5220getDefaultSpringXm82nJY = ((DirectionalBuilderImpl) directionalEffectBuilderScope).mo5220getDefaultSpringXm82nJY();
        if ((i & 32) != 0) {
            guarantee = Guarantee.None.INSTANCE;
        }
        ((DirectionalBuilderImpl) directionalEffectBuilderScope).mo5218fractionalInputAc4XoU(f, f2, f3, none, jMo5220getDefaultSpringXm82nJY, guarantee, new BreakpointKey((String) null, 3), CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: fractionalInputFromCurrent-A-c4XoU$default, reason: not valid java name */
    static /* synthetic */ void m5229fractionalInputFromCurrentAc4XoU$default(DirectionalBuilderScope directionalBuilderScope, float f, float f2, float f3, BreakpointKey breakpointKey, List list, int i) {
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        ((DirectionalBuilderImpl) directionalBuilderScope).mo5219fractionalInputFromCurrentAc4XoU(f, f2, f3, BreakpointHaptics.None.INSTANCE, ((DirectionalBuilderImpl) directionalBuilderScope).mo5220getDefaultSpringXm82nJY(), Guarantee.None.INSTANCE, (i & 64) != 0 ? new BreakpointKey((String) null, 3) : breakpointKey, (i & 128) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
    }

    /* renamed from: identity-yRiQpYE$default, reason: not valid java name */
    static /* synthetic */ CanBeLastSegment m5230identityyRiQpYE$default(DirectionalBuilderScope directionalBuilderScope, float f, long j, BreakpointKey breakpointKey, List list, int i) {
        BreakpointHaptics.None none = BreakpointHaptics.None.INSTANCE;
        if ((i & 8) != 0) {
            j = ((DirectionalBuilderImpl) directionalBuilderScope).mo5220getDefaultSpringXm82nJY();
        }
        long j2 = j;
        Guarantee.None none2 = Guarantee.None.INSTANCE;
        if ((i & 32) != 0) {
            breakpointKey = new BreakpointKey((String) null, 3);
        }
        BreakpointKey breakpointKey2 = breakpointKey;
        if ((i & 64) != 0) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        return directionalBuilderScope.mo5221identityyRiQpYE(f, 0.0f, none, j2, none2, breakpointKey2, list);
    }

    /* renamed from: fixedValue-yRiQpYE */
    CanBeLastSegment mo5216fixedValueyRiQpYE(float f, float f2, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List<? extends SemanticValue> list);

    /* renamed from: fixedValueFromCurrent-yRiQpYE */
    CanBeLastSegment mo5217fixedValueFromCurrentyRiQpYE(float f, float f2, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List<? extends SemanticValue> list);

    /* renamed from: fractionalInput-A-c4XoU */
    CanBeLastSegment mo5218fractionalInputAc4XoU(float f, float f2, float f3, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List<? extends SemanticValue> list);

    /* renamed from: fractionalInputFromCurrent-A-c4XoU */
    CanBeLastSegment mo5219fractionalInputFromCurrentAc4XoU(float f, float f2, float f3, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List<? extends SemanticValue> list);

    /* renamed from: getDefaultSpring-Xm82nJY */
    long mo5220getDefaultSpringXm82nJY();

    <T> void haptics(SegmentHaptics segmentHaptics, Function1 function1);

    /* renamed from: identity-yRiQpYE */
    default CanBeLastSegment mo5221identityyRiQpYE(float f, float f2, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List<? extends SemanticValue> list) {
        if (f2 == 0.0f) {
            return ((DirectionalBuilderImpl) this).mo5224mappingC4nXjoE(f, j, guarantee, breakpointKey, list, breakpointHaptics, Mapping.Identity.INSTANCE);
        }
        return ((DirectionalBuilderImpl) this).mo5218fractionalInputAc4XoU(f, f + f2, 1.0f, breakpointHaptics, j, guarantee, breakpointKey, list);
    }

    /* renamed from: mapping-C4nXjoE */
    CanBeLastSegment mo5224mappingC4nXjoE(float f, long j, Guarantee guarantee, BreakpointKey breakpointKey, List<? extends SemanticValue> list, BreakpointHaptics breakpointHaptics, Mapping mapping);

    /* renamed from: target-A-c4XoU */
    void mo5225targetAc4XoU(float f, float f2, float f3, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List<? extends SemanticValue> list);

    /* renamed from: targetFromCurrent-A-c4XoU */
    void mo5226targetFromCurrentAc4XoU(float f, float f2, float f3, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List<? extends SemanticValue> list);
}
