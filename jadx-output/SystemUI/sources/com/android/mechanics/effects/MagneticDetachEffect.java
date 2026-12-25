package com.android.mechanics.effects;

import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.Dp;
import com.android.mechanics.haptics.BreakpointHaptics;
import com.android.mechanics.haptics.SegmentHaptics;
import com.android.mechanics.spec.BreakpointKey;
import com.android.mechanics.spec.ChangeSegmentHandlers;
import com.android.mechanics.spec.Guarantee;
import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.SegmentKey;
import com.android.mechanics.spec.SemanticKey;
import com.android.mechanics.spec.SemanticValue;
import com.android.mechanics.spec.SemanticValueKt;
import com.android.mechanics.spec.builder.DirectionalBuilderImpl;
import com.android.mechanics.spec.builder.DirectionalEffectBuilderScope;
import com.android.mechanics.spec.builder.Effect;
import com.android.mechanics.spec.builder.EffectApplyScope;
import com.android.mechanics.spec.builder.EffectPlacemenType;
import com.android.mechanics.spec.builder.EffectPlacement;
import com.android.mechanics.spec.builder.MotionBuilderContext;
import com.android.mechanics.spec.builder.MotionSpecBuilderImpl;
import com.android.mechanics.spring.SpringParameters;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MagneticDetachEffect implements Effect.PlaceableAfter, Effect.PlaceableBefore {
    public final float attachPosition;
    public final float attachScale;
    public final long attachSpring;
    private final SemanticKey attachedStateKey;
    public final float detachPosition;
    public final float detachScale;
    public final long detachSpring;
    public final boolean enableHaptics;
    private final SemanticKey restingValueKey;

    /* renamed from: $r8$lambda$GsBlZq8LNQ-68GoPY62nyFWjahw, reason: not valid java name */
    public static Unit m5186$r8$lambda$GsBlZq8LNQ68GoPY62nyFWjahw(MagneticDetachEffect magneticDetachEffect, List list, BreakpointHaptics breakpointHaptics, DirectionalEffectBuilderScope directionalEffectBuilderScope) {
        long j = magneticDetachEffect.detachSpring;
        SpringParameters springParameters = new SpringParameters();
        springParameters.packedValue = j;
        VarHandle.storeStoreFence();
        DirectionalEffectBuilderScope.m5231after7qD2yd0$default(directionalEffectBuilderScope, springParameters, null, list, null, breakpointHaptics, 10);
        DirectionalEffectBuilderScope.m5232before7qD2yd0$default(directionalEffectBuilderScope, null, null, CollectionsKt__CollectionsJVMKt.listOf(SemanticValueKt.with(magneticDetachEffect.restingValueKey, null)), null, 27);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Unit $r8$lambda$isEw6ngCWoAkns83Ryb6azobZqo(MagneticDetachEffect magneticDetachEffect, float f, float f2, float f3, BreakpointKey breakpointKey, List list, DirectionalEffectBuilderScope directionalEffectBuilderScope) {
        DirectionalBuilderImpl directionalBuilderImpl = (DirectionalBuilderImpl) directionalEffectBuilderScope;
        directionalBuilderImpl.mo5225targetAc4XoU(f, f2, f3, BreakpointHaptics.None.INSTANCE, magneticDetachEffect.attachSpring, Guarantee.None.INSTANCE, breakpointKey, list);
        DirectionalEffectBuilderScope.m5231after7qD2yd0$default(directionalEffectBuilderScope, null, null, CollectionsKt__CollectionsJVMKt.listOf(SemanticValueKt.with(magneticDetachEffect.restingValueKey, null)), null, null, 27);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$rL6sQPCecLs05BZ6j8baVIbLeOg(MagneticDetachEffect magneticDetachEffect, List list, DirectionalEffectBuilderScope directionalEffectBuilderScope) {
        long j = magneticDetachEffect.detachSpring;
        SpringParameters springParameters = new SpringParameters();
        springParameters.packedValue = j;
        VarHandle.storeStoreFence();
        DirectionalEffectBuilderScope.m5232before7qD2yd0$default(directionalEffectBuilderScope, springParameters, null, list, null, 26);
        DirectionalEffectBuilderScope.m5231after7qD2yd0$default(directionalEffectBuilderScope, null, null, CollectionsKt__CollectionsJVMKt.listOf(SemanticValueKt.with(magneticDetachEffect.restingValueKey, null)), null, null, 27);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Unit $r8$lambda$wDx66TVhIMjtcRgXcuTCfLF0_gQ(MagneticDetachEffect magneticDetachEffect, MotionSpecBuilderImpl motionSpecBuilderImpl, float f, BreakpointKey breakpointKey, List list, BreakpointHaptics breakpointHaptics, DirectionalEffectBuilderScope directionalEffectBuilderScope) {
        DirectionalBuilderImpl directionalBuilderImpl = (DirectionalBuilderImpl) directionalEffectBuilderScope;
        directionalBuilderImpl.mo5224mappingC4nXjoE(f, magneticDetachEffect.attachSpring, Guarantee.None.INSTANCE, breakpointKey, list, breakpointHaptics, motionSpecBuilderImpl.getBaseMapping());
        DirectionalEffectBuilderScope.m5232before7qD2yd0$default(directionalEffectBuilderScope, null, null, CollectionsKt__CollectionsJVMKt.listOf(SemanticValueKt.with(magneticDetachEffect.restingValueKey, null)), null, 27);
        DirectionalEffectBuilderScope.m5231after7qD2yd0$default(directionalEffectBuilderScope, null, null, CollectionsKt__CollectionsJVMKt.listOf(SemanticValueKt.with(magneticDetachEffect.restingValueKey, null)), null, null, 27);
        return Unit.INSTANCE;
    }

    public MagneticDetachEffect(SemanticKey semanticKey, SemanticKey semanticKey2, float f, float f2, float f3, float f4, long j, long j2, boolean z) {
        MagneticDetach$State magneticDetach$State = MagneticDetach$State.Attached;
        MagneticDetach$State magneticDetach$State2 = MagneticDetach$State.Attached;
        this.attachedStateKey = semanticKey;
        this.restingValueKey = semanticKey2;
        this.detachPosition = f;
        this.attachPosition = f2;
        this.detachScale = f3;
        this.attachScale = f4;
        this.detachSpring = j;
        this.attachSpring = j2;
        this.enableHaptics = z;
        if (Dp.m4513compareTo0680j_4(f2, f) <= 0) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
        throw null;
    }

    @Override // com.android.mechanics.spec.builder.Effect.PlaceableAfter, com.android.mechanics.spec.builder.Effect, com.android.mechanics.spec.builder.Effect.PlaceableBefore, com.android.mechanics.spec.builder.Effect.PlaceableBetween
    /* renamed from: createSpec-5bR-uw0 */
    public void mo5182createSpec5bRuw0(EffectApplyScope effectApplyScope, float f, BreakpointKey breakpointKey, float f2, BreakpointKey breakpointKey2, long j) {
        boolean z;
        SegmentHaptics springTension;
        EffectPlacemenType effectPlacemenTypeM5250getTypeimpl = EffectPlacement.m5250getTypeimpl(j);
        EffectPlacemenType effectPlacemenType = EffectPlacemenType.Before;
        float f3 = this.attachScale;
        float f4 = this.detachScale;
        float f5 = this.attachPosition;
        if (effectPlacemenTypeM5250getTypeimpl == effectPlacemenType) {
            MotionSpecBuilderImpl motionSpecBuilderImpl = (MotionSpecBuilderImpl) effectApplyScope;
            float fBaseValue = motionSpecBuilderImpl.baseValue(f2);
            float fBaseValue2 = motionSpecBuilderImpl.baseValue(f);
            float fMo239toPx0680j_4 = f2 - motionSpecBuilderImpl.$$delegate_0.mo239toPx0680j_4(f5);
            float fBaseValue3 = motionSpecBuilderImpl.baseValue(fMo239toPx0680j_4);
            List<? extends SemanticValue> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new SemanticValue[]{SemanticValueKt.with(this.attachedStateKey, MagneticDetach$State.Attached), SemanticValueKt.with(this.restingValueKey, Float.valueOf(fBaseValue))});
            List<? extends SemanticValue> listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new SemanticValue[]{SemanticValueKt.with(this.attachedStateKey, MagneticDetach$State.Detached), SemanticValueKt.with(this.restingValueKey, null)});
            float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(fBaseValue2, fBaseValue, f4, fBaseValue);
            float fM2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(fBaseValue3, fBaseValue, f3, fBaseValue);
            BreakpointKey breakpointKey3 = new BreakpointKey("attach", 2);
            Mapping.Linear Linear = Mapping.Companion.Linear(f, fM, f2, fBaseValue);
            MagneticDetachEffect$$ExternalSyntheticLambda2 magneticDetachEffect$$ExternalSyntheticLambda2 = new MagneticDetachEffect$$ExternalSyntheticLambda2();
            magneticDetachEffect$$ExternalSyntheticLambda2.f$0 = this;
            magneticDetachEffect$$ExternalSyntheticLambda2.f$1 = listListOf2;
            VarHandle.storeStoreFence();
            motionSpecBuilderImpl.backward(Linear, listListOf, magneticDetachEffect$$ExternalSyntheticLambda2);
            Mapping baseMapping = motionSpecBuilderImpl.getBaseMapping();
            MagneticDetachEffect$$ExternalSyntheticLambda3 magneticDetachEffect$$ExternalSyntheticLambda3 = new MagneticDetachEffect$$ExternalSyntheticLambda3();
            magneticDetachEffect$$ExternalSyntheticLambda3.f$0 = this;
            magneticDetachEffect$$ExternalSyntheticLambda3.f$1 = fMo239toPx0680j_4;
            magneticDetachEffect$$ExternalSyntheticLambda3.f$2 = fM2;
            magneticDetachEffect$$ExternalSyntheticLambda3.f$3 = fBaseValue;
            magneticDetachEffect$$ExternalSyntheticLambda3.f$4 = breakpointKey3;
            magneticDetachEffect$$ExternalSyntheticLambda3.f$5 = listListOf;
            VarHandle.storeStoreFence();
            motionSpecBuilderImpl.forward(baseMapping, SegmentHaptics.None.INSTANCE, listListOf2, magneticDetachEffect$$ExternalSyntheticLambda3);
            SegmentKey segmentKey = new SegmentKey(breakpointKey, breakpointKey2, InputDirection.Min);
            InputDirection inputDirection = InputDirection.Max;
            SegmentKey segmentKey2 = new SegmentKey(breakpointKey, breakpointKey3, inputDirection);
            SegmentKey segmentKey3 = new SegmentKey(breakpointKey3, breakpointKey2, inputDirection);
            ChangeSegmentHandlers changeSegmentHandlers = ChangeSegmentHandlers.INSTANCE;
            motionSpecBuilderImpl.addSegmentHandler(segmentKey, changeSegmentHandlers.getPreventDirectionChangeWithinCurrentSegment());
            motionSpecBuilderImpl.addSegmentHandler(segmentKey2, changeSegmentHandlers.getPreventDirectionChangeWithinCurrentSegment());
            motionSpecBuilderImpl.addSegmentHandler(segmentKey3, changeSegmentHandlers.getDirectionChangePreservesCurrentValue());
            return;
        }
        if (EffectPlacement.m5250getTypeimpl(j) != EffectPlacemenType.After) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return;
        }
        MotionSpecBuilderImpl motionSpecBuilderImpl2 = (MotionSpecBuilderImpl) effectApplyScope;
        float fBaseValue4 = motionSpecBuilderImpl2.baseValue(f);
        float fBaseValue5 = motionSpecBuilderImpl2.baseValue(f2);
        float fMo239toPx0680j_42 = motionSpecBuilderImpl2.$$delegate_0.mo239toPx0680j_4(f5) + f;
        float fBaseValue6 = motionSpecBuilderImpl2.baseValue(fMo239toPx0680j_42);
        List<? extends SemanticValue> listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new SemanticValue[]{SemanticValueKt.with(this.attachedStateKey, MagneticDetach$State.Attached), SemanticValueKt.with(this.restingValueKey, Float.valueOf(fBaseValue4))});
        List listListOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new SemanticValue[]{SemanticValueKt.with(this.attachedStateKey, MagneticDetach$State.Detached), SemanticValueKt.with(this.restingValueKey, null)});
        float fM3 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(fBaseValue5, fBaseValue4, f4, fBaseValue4);
        float fM4 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(fBaseValue6, fBaseValue4, f3, fBaseValue4);
        boolean z2 = this.enableHaptics;
        if (z2) {
            z = z2;
            springTension = new SegmentHaptics.SpringTension(f, 1.0f, 900.0f, 0.95f);
        } else {
            z = z2;
            springTension = SegmentHaptics.None.INSTANCE;
        }
        BreakpointHaptics breakpointHaptics = z ? BreakpointHaptics.GenericThreshold.INSTANCE : BreakpointHaptics.None.INSTANCE;
        BreakpointKey breakpointKey4 = new BreakpointKey("attach", 2);
        Mapping.Companion companion = Mapping.Companion;
        Mapping.Linear Linear2 = companion.Linear(f, fBaseValue4, f2, fM3);
        MagneticDetachEffect$$ExternalSyntheticLambda0 magneticDetachEffect$$ExternalSyntheticLambda0 = new MagneticDetachEffect$$ExternalSyntheticLambda0();
        magneticDetachEffect$$ExternalSyntheticLambda0.f$0 = this;
        magneticDetachEffect$$ExternalSyntheticLambda0.f$1 = listListOf4;
        magneticDetachEffect$$ExternalSyntheticLambda0.f$2 = breakpointHaptics;
        VarHandle.storeStoreFence();
        motionSpecBuilderImpl2.forward(Linear2, springTension, listListOf3, magneticDetachEffect$$ExternalSyntheticLambda0);
        Mapping.Linear Linear3 = companion.Linear(f, fBaseValue4, fMo239toPx0680j_42, fM4);
        MagneticDetachEffect$$ExternalSyntheticLambda1 magneticDetachEffect$$ExternalSyntheticLambda1 = new MagneticDetachEffect$$ExternalSyntheticLambda1();
        magneticDetachEffect$$ExternalSyntheticLambda1.f$0 = this;
        magneticDetachEffect$$ExternalSyntheticLambda1.f$1 = motionSpecBuilderImpl2;
        magneticDetachEffect$$ExternalSyntheticLambda1.f$2 = fMo239toPx0680j_42;
        magneticDetachEffect$$ExternalSyntheticLambda1.f$3 = breakpointKey4;
        magneticDetachEffect$$ExternalSyntheticLambda1.f$4 = listListOf4;
        magneticDetachEffect$$ExternalSyntheticLambda1.f$5 = breakpointHaptics;
        VarHandle.storeStoreFence();
        motionSpecBuilderImpl2.backward(Linear3, listListOf3, magneticDetachEffect$$ExternalSyntheticLambda1);
        SegmentKey segmentKey4 = new SegmentKey(breakpointKey, breakpointKey2, InputDirection.Max);
        InputDirection inputDirection2 = InputDirection.Min;
        SegmentKey segmentKey5 = new SegmentKey(breakpointKey4, breakpointKey2, inputDirection2);
        SegmentKey segmentKey6 = new SegmentKey(breakpointKey, breakpointKey4, inputDirection2);
        ChangeSegmentHandlers changeSegmentHandlers2 = ChangeSegmentHandlers.INSTANCE;
        motionSpecBuilderImpl2.addSegmentHandler(segmentKey4, changeSegmentHandlers2.getPreventDirectionChangeWithinCurrentSegment());
        motionSpecBuilderImpl2.addSegmentHandler(segmentKey5, changeSegmentHandlers2.getPreventDirectionChangeWithinCurrentSegment());
        motionSpecBuilderImpl2.addSegmentHandler(segmentKey6, changeSegmentHandlers2.getDirectionChangePreservesCurrentValue());
    }

    @Override // com.android.mechanics.spec.builder.Effect.PlaceableAfter, com.android.mechanics.spec.builder.Effect.PlaceableBefore
    public float intrinsicSize(MotionBuilderContext motionBuilderContext) {
        return motionBuilderContext.mo239toPx0680j_4(this.detachPosition);
    }
}
