package com.android.mechanics.spec.builder;

import com.android.mechanics.haptics.BreakpointHaptics;
import com.android.mechanics.haptics.SegmentHaptics;
import com.android.mechanics.spec.BreakpointKey;
import com.android.mechanics.spec.Guarantee;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.SemanticValue;
import com.android.mechanics.spring.SpringParameters;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface DirectionalEffectBuilderScope extends DirectionalBuilderScope {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: after-7qD2yd0$default, reason: not valid java name */
    static /* synthetic */ void m5231after7qD2yd0$default(DirectionalEffectBuilderScope directionalEffectBuilderScope, SpringParameters springParameters, Guarantee guarantee, List list, Mapping.Fixed fixed, BreakpointHaptics breakpointHaptics, int i) {
        if ((i & 1) != 0) {
            springParameters = null;
        }
        if ((i & 2) != 0) {
            guarantee = null;
        }
        if ((i & 4) != 0) {
            list = null;
        }
        if ((i & 8) != 0) {
            fixed = null;
        }
        if ((i & 16) != 0) {
            breakpointHaptics = null;
        }
        ((DirectionalEffectBuilderScopeImpl) directionalEffectBuilderScope).mo5233after7qD2yd0(springParameters, guarantee, list, fixed, breakpointHaptics);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: before-7qD2yd0$default, reason: not valid java name */
    static /* synthetic */ void m5232before7qD2yd0$default(DirectionalEffectBuilderScope directionalEffectBuilderScope, SpringParameters springParameters, Guarantee guarantee, List list, Mapping.Fixed fixed, int i) {
        if ((i & 1) != 0) {
            springParameters = null;
        }
        if ((i & 2) != 0) {
            guarantee = null;
        }
        if ((i & 4) != 0) {
            list = null;
        }
        if ((i & 8) != 0) {
            fixed = null;
        }
        ((DirectionalEffectBuilderScopeImpl) directionalEffectBuilderScope).mo5234before7qD2yd0(springParameters, guarantee, list, fixed, null);
    }

    /* renamed from: after-7qD2yd0, reason: not valid java name */
    void mo5233after7qD2yd0(SpringParameters springParameters, Guarantee guarantee, List<? extends SemanticValue> list, Mapping mapping, BreakpointHaptics breakpointHaptics);

    /* renamed from: before-7qD2yd0, reason: not valid java name */
    void mo5234before7qD2yd0(SpringParameters springParameters, Guarantee guarantee, List<? extends SemanticValue> list, Mapping mapping, BreakpointHaptics breakpointHaptics);

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: fixedValue-yRiQpYE */
    /* synthetic */ CanBeLastSegment mo5216fixedValueyRiQpYE(float f, float f2, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List list);

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: fixedValueFromCurrent-yRiQpYE */
    /* synthetic */ CanBeLastSegment mo5217fixedValueFromCurrentyRiQpYE(float f, float f2, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List list);

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: fractionalInput-A-c4XoU */
    /* synthetic */ CanBeLastSegment mo5218fractionalInputAc4XoU(float f, float f2, float f3, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List list);

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: fractionalInputFromCurrent-A-c4XoU */
    /* synthetic */ CanBeLastSegment mo5219fractionalInputFromCurrentAc4XoU(float f, float f2, float f3, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List list);

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: getDefaultSpring-Xm82nJY */
    /* synthetic */ long mo5220getDefaultSpringXm82nJY();

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* synthetic */ void haptics(SegmentHaptics segmentHaptics, Function1 function1);

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: identity-yRiQpYE */
    /* bridge */ /* synthetic */ default CanBeLastSegment mo5221identityyRiQpYE(float f, float f2, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List list) {
        return super.mo5221identityyRiQpYE(f, f2, breakpointHaptics, j, guarantee, breakpointKey, list);
    }

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: mapping-C4nXjoE */
    /* synthetic */ CanBeLastSegment mo5224mappingC4nXjoE(float f, long j, Guarantee guarantee, BreakpointKey breakpointKey, List list, BreakpointHaptics breakpointHaptics, Mapping mapping);

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: target-A-c4XoU */
    /* synthetic */ void mo5225targetAc4XoU(float f, float f2, float f3, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List list);

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: targetFromCurrent-A-c4XoU */
    /* synthetic */ void mo5226targetFromCurrentAc4XoU(float f, float f2, float f3, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List list);
}
