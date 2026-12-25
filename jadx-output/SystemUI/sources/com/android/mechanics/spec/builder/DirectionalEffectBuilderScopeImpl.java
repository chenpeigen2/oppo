package com.android.mechanics.spec.builder;

import com.android.mechanics.haptics.BreakpointHaptics;
import com.android.mechanics.spec.BreakpointKey;
import com.android.mechanics.spec.Guarantee;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.SemanticValue;
import com.android.mechanics.spring.SpringParameters;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DirectionalEffectBuilderScopeImpl extends DirectionalBuilderImpl implements DirectionalEffectBuilderScope {
    private BreakpointHaptics afterBreakpointHaptics;
    private Guarantee afterGuarantee;
    private Mapping afterMapping;
    private List<? extends SemanticValue> afterSemantics;
    private SpringParameters afterSpring;
    private BreakpointHaptics beforeBreakpointHaptics;
    private Guarantee beforeGuarantee;
    private Mapping beforeMapping;
    private List<? extends SemanticValue> beforeSemantics;
    private SpringParameters beforeSpring;

    public DirectionalEffectBuilderScopeImpl(long j) {
        super(j, CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // com.android.mechanics.spec.builder.DirectionalEffectBuilderScope
    /* renamed from: after-7qD2yd0 */
    public void mo5233after7qD2yd0(SpringParameters springParameters, Guarantee guarantee, List<? extends SemanticValue> list, Mapping mapping, BreakpointHaptics breakpointHaptics) {
        this.afterGuarantee = guarantee;
        this.afterSpring = springParameters;
        this.afterSemantics = list;
        this.afterMapping = mapping;
        this.afterBreakpointHaptics = breakpointHaptics;
    }

    @Override // com.android.mechanics.spec.builder.DirectionalEffectBuilderScope
    /* renamed from: before-7qD2yd0 */
    public void mo5234before7qD2yd0(SpringParameters springParameters, Guarantee guarantee, List<? extends SemanticValue> list, Mapping mapping, BreakpointHaptics breakpointHaptics) {
        this.beforeGuarantee = guarantee;
        this.beforeSpring = springParameters;
        this.beforeSemantics = list;
        this.beforeMapping = mapping;
        this.beforeBreakpointHaptics = breakpointHaptics;
    }

    public final BreakpointHaptics getAfterBreakpointHaptics() {
        return this.afterBreakpointHaptics;
    }

    public final Guarantee getAfterGuarantee() {
        return this.afterGuarantee;
    }

    public final Mapping getAfterMapping() {
        return this.afterMapping;
    }

    public final List<SemanticValue> getAfterSemantics() {
        return this.afterSemantics;
    }

    /* renamed from: getAfterSpring-WXZkZbc, reason: not valid java name */
    public final SpringParameters m5235getAfterSpringWXZkZbc() {
        return this.afterSpring;
    }

    public final BreakpointHaptics getBeforeBreakpointHaptics() {
        return this.beforeBreakpointHaptics;
    }

    public final Guarantee getBeforeGuarantee() {
        return this.beforeGuarantee;
    }

    public final Mapping getBeforeMapping() {
        return this.beforeMapping;
    }

    public final List<SemanticValue> getBeforeSemantics() {
        return this.beforeSemantics;
    }

    /* renamed from: getBeforeSpring-WXZkZbc, reason: not valid java name */
    public final SpringParameters m5236getBeforeSpringWXZkZbc() {
        return this.beforeSpring;
    }

    @Override // com.android.mechanics.spec.builder.DirectionalBuilderImpl, com.android.mechanics.spec.builder.DirectionalBuilderScope
    /* renamed from: identity-yRiQpYE */
    public /* bridge */ /* synthetic */ CanBeLastSegment mo5221identityyRiQpYE(float f, float f2, BreakpointHaptics breakpointHaptics, long j, Guarantee guarantee, BreakpointKey breakpointKey, List list) {
        return super.mo5221identityyRiQpYE(f, f2, breakpointHaptics, j, guarantee, breakpointKey, list);
    }

    public final void resetBeforeAfter() {
        this.beforeGuarantee = null;
        this.beforeSpring = null;
        this.beforeSemantics = null;
        this.beforeMapping = null;
        this.afterGuarantee = null;
        this.afterSpring = null;
        this.afterSemantics = null;
        this.afterMapping = null;
        this.afterBreakpointHaptics = null;
        this.beforeBreakpointHaptics = null;
    }

    public final void setAfterBreakpointHaptics(BreakpointHaptics breakpointHaptics) {
        this.afterBreakpointHaptics = breakpointHaptics;
    }

    public final void setAfterGuarantee(Guarantee guarantee) {
        this.afterGuarantee = guarantee;
    }

    public final void setAfterMapping(Mapping mapping) {
        this.afterMapping = mapping;
    }

    public final void setAfterSemantics(List<? extends SemanticValue> list) {
        this.afterSemantics = list;
    }

    /* renamed from: setAfterSpring-LuN2U9M, reason: not valid java name */
    public final void m5237setAfterSpringLuN2U9M(SpringParameters springParameters) {
        this.afterSpring = springParameters;
    }

    public final void setBeforeBreakpointHaptics(BreakpointHaptics breakpointHaptics) {
        this.beforeBreakpointHaptics = breakpointHaptics;
    }

    public final void setBeforeGuarantee(Guarantee guarantee) {
        this.beforeGuarantee = guarantee;
    }

    public final void setBeforeMapping(Mapping mapping) {
        this.beforeMapping = mapping;
    }

    public final void setBeforeSemantics(List<? extends SemanticValue> list) {
        this.beforeSemantics = list;
    }

    /* renamed from: setBeforeSpring-LuN2U9M, reason: not valid java name */
    public final void m5238setBeforeSpringLuN2U9M(SpringParameters springParameters) {
        this.beforeSpring = springParameters;
    }
}
