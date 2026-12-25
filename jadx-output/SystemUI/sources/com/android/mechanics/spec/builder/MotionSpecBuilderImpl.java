package com.android.mechanics.spec.builder;

import androidx.collection.IntSetKt;
import androidx.collection.LongSetKt;
import androidx.collection.MutableIntIntMap;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntLongMap;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableLongList;
import androidx.collection.MutableObjectList;
import androidx.collection.ScatterMapKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.DpRect;
import com.android.mechanics.haptics.BreakpointHaptics;
import com.android.mechanics.haptics.SegmentHaptics;
import com.android.mechanics.spec.Breakpoint;
import com.android.mechanics.spec.BreakpointKey;
import com.android.mechanics.spec.Guarantee;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.SegmentKey;
import com.android.mechanics.spec.SemanticValue;
import com.android.mechanics.spec.builder.Effect;
import com.android.mechanics.spec.builder.EffectPlacement;
import com.android.mechanics.spring.SpringParameters;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MotionSpecBuilderImpl implements MotionSpecBuilderScope, MotionBuilderContext, EffectApplyScope {
    public static final Companion Companion = new Companion();
    public final /* synthetic */ MotionBuilderContext $$delegate_0;
    private final MutableIntLongMap absoluteEffectPlacements;
    public boolean backwardInvoked;
    private final Mapping baseMapping;
    private final List<SemanticValue> baseSemantics;
    public MutableObjectList builders;
    public final long defaultSpring;
    public boolean forwardInvoked;
    private final MutableIntObjectMap placedEffects = new MutableIntObjectMap((Object) null);
    private final MutableIntIntMap relativeEffectPlacements;
    public final long resetSpring;
    public Map segmentHandlers;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MotionSpecBuilderImpl(Mapping mapping, long j, long j2, List list, MotionBuilderContext motionBuilderContext) {
        this.$$delegate_0 = motionBuilderContext;
        this.baseMapping = mapping;
        this.defaultSpring = j;
        this.resetSpring = j2;
        this.baseSemantics = list;
        MutableIntLongMap mutableIntLongMap = new MutableIntLongMap();
        mutableIntLongMap.metadata = ScatterMapKt.EmptyGroup;
        mutableIntLongMap.keys = IntSetKt.getEmptyIntArray();
        mutableIntLongMap.values = LongSetKt.getEmptyLongArray();
        mutableIntLongMap.initializeStorage(ScatterMapKt.unloadedCapacity(6));
        this.absoluteEffectPlacements = mutableIntLongMap;
        this.relativeEffectPlacements = new MutableIntIntMap();
    }

    private final DirectionalEffectBuilderScopeImpl getForwardBuilder() {
        MutableObjectList mutableObjectList = this.builders;
        if (mutableObjectList == null) {
            mutableObjectList = null;
        }
        return (DirectionalEffectBuilderScopeImpl) mutableObjectList.get(0);
    }

    private final DirectionalEffectBuilderScopeImpl getReverseBuilder() {
        MutableObjectList mutableObjectList = this.builders;
        if (mutableObjectList == null) {
            mutableObjectList = null;
        }
        return (DirectionalEffectBuilderScopeImpl) mutableObjectList.get(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0017, code lost:
    
        if (java.lang.Math.abs(java.lang.Math.min(com.android.mechanics.spec.builder.EffectPlacement.m5249getStartimpl(r19), com.android.mechanics.spec.builder.EffectPlacement.m5245getEndimpl(r19))) <= Float.MAX_VALUE) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void placeEffects_nnq2ods$appendEffect(androidx.collection.MutableLongList r12, androidx.collection.MutableIntList r13, androidx.collection.MutableLongList r14, com.android.mechanics.spec.builder.MotionSpecBuilderImpl r15, int r16, long r17, long r19) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.mechanics.spec.builder.MotionSpecBuilderImpl.placeEffects_nnq2ods$appendEffect(androidx.collection.MutableLongList, androidx.collection.MutableIntList, androidx.collection.MutableLongList, com.android.mechanics.spec.builder.MotionSpecBuilderImpl, int, long, long):void");
    }

    public static final void placeEffects_nnq2ods$processEffectsPlacedAfter(MotionSpecBuilderImpl motionSpecBuilderImpl, MutableLongList mutableLongList, MutableIntList mutableIntList, MutableLongList mutableLongList2, int i, long j) {
        if (motionSpecBuilderImpl.relativeEffectPlacements.containsKey(i)) {
            int i2 = motionSpecBuilderImpl.relativeEffectPlacements.get(i);
            Object obj = motionSpecBuilderImpl.placedEffects.get(i2);
            if (obj == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                return;
            }
            Effect effect = (Effect) obj;
            if (Math.abs(Math.max(EffectPlacement.m5249getStartimpl(j), EffectPlacement.m5245getEndimpl(j))) > Float.MAX_VALUE) {
                Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                return;
            }
            EffectPlacement.Companion companion = EffectPlacement.Companion;
            float fMax = Math.max(EffectPlacement.m5249getStartimpl(j), EffectPlacement.m5245getEndimpl(j));
            companion.getClass();
            long jM5252afterIDkGlAI = EffectPlacement.Companion.m5252afterIDkGlAI(fMax);
            long jM5267access$measureEffectVYxtfWs = MotionSpecBuilderImplKt.m5267access$measureEffectVYxtfWs(motionSpecBuilderImpl, effect, jM5252afterIDkGlAI);
            placeEffects_nnq2ods$appendEffect(mutableLongList, mutableIntList, mutableLongList2, motionSpecBuilderImpl, i2, jM5252afterIDkGlAI, jM5267access$measureEffectVYxtfWs);
            placeEffects_nnq2ods$processEffectsPlacedAfter(motionSpecBuilderImpl, mutableLongList, mutableIntList, mutableLongList2, i2, jM5267access$measureEffectVYxtfWs);
        }
    }

    public static final void placeEffects_nnq2ods$processEffectsPlacedBefore(MotionSpecBuilderImpl motionSpecBuilderImpl, MutableLongList mutableLongList, MutableIntList mutableIntList, MutableLongList mutableLongList2, int i, long j) {
        int i2 = -i;
        if (motionSpecBuilderImpl.relativeEffectPlacements.containsKey(i2)) {
            int i3 = motionSpecBuilderImpl.relativeEffectPlacements.get(i2);
            Object obj = motionSpecBuilderImpl.placedEffects.get(i3);
            if (obj == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                return;
            }
            Effect effect = (Effect) obj;
            if (Math.abs(Math.min(EffectPlacement.m5249getStartimpl(j), EffectPlacement.m5245getEndimpl(j))) > Float.MAX_VALUE) {
                Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                return;
            }
            EffectPlacement.Companion companion = EffectPlacement.Companion;
            float fMin = Math.min(EffectPlacement.m5249getStartimpl(j), EffectPlacement.m5245getEndimpl(j));
            companion.getClass();
            long jM5253beforeIDkGlAI = EffectPlacement.Companion.m5253beforeIDkGlAI(fMin);
            long jM5267access$measureEffectVYxtfWs = MotionSpecBuilderImplKt.m5267access$measureEffectVYxtfWs(motionSpecBuilderImpl, effect, jM5253beforeIDkGlAI);
            placeEffects_nnq2ods$processEffectsPlacedBefore(motionSpecBuilderImpl, mutableLongList, mutableIntList, mutableLongList2, i3, jM5267access$measureEffectVYxtfWs);
            placeEffects_nnq2ods$appendEffect(mutableLongList, mutableIntList, mutableLongList2, motionSpecBuilderImpl, i3, jM5253beforeIDkGlAI, jM5267access$measureEffectVYxtfWs);
        }
    }

    /* renamed from: addEffect-LJM2TIc, reason: not valid java name */
    public final int m5259addEffectLJM2TIc(Effect effect) {
        int size = this.placedEffects.getSize() + 1;
        this.placedEffects.set(size, effect);
        return size;
    }

    @Override // com.android.mechanics.spec.builder.EffectApplyScope
    public void addSegmentHandler(SegmentKey segmentKey, Function4 function4) {
        Map map = this.segmentHandlers;
        if (map == null) {
            map = null;
        }
        if (map.containsKey(segmentKey)) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
        } else {
            Map map2 = this.segmentHandlers;
            (map2 != null ? map2 : null).put(segmentKey, function4);
        }
    }

    @Override // com.android.mechanics.spec.builder.MotionSpecBuilderScope
    /* renamed from: after-_X4nJt0, reason: not valid java name */
    public int mo5260after_X4nJt0(float f, Effect.PlaceableAfter placeableAfter) {
        int iM5259addEffectLJM2TIc = m5259addEffectLJM2TIc(placeableAfter);
        MutableIntLongMap mutableIntLongMap = this.absoluteEffectPlacements;
        EffectPlacement.Companion.getClass();
        mutableIntLongMap.set(iM5259addEffectLJM2TIc, EffectPlacement.Companion.m5252afterIDkGlAI(f));
        return iM5259addEffectLJM2TIc;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    @Override // com.android.mechanics.spec.builder.MotionSpecBuilderScope
    /* renamed from: after-nUw37Xg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int mo5261afternUw37Xg(int r20, com.android.mechanics.spec.builder.Effect.PlaceableAfter r21) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            androidx.collection.MutableIntObjectMap r3 = r0.placedEffects
            boolean r3 = r3.containsKey(r1)
            r4 = 0
            java.lang.String r5 = "Failed requirement."
            if (r3 == 0) goto L8f
            androidx.collection.MutableIntIntMap r3 = r0.relativeEffectPlacements
            boolean r3 = r3.containsKey(r1)
            if (r3 != 0) goto L8b
            androidx.collection.MutableIntIntMap r3 = r0.relativeEffectPlacements
            int[] r6 = r3.keys
            int[] r7 = r3.values
            long[] r3 = r3.metadata
            int r8 = r3.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto L75
            r9 = r4
        L27:
            r10 = r3[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L70
            int r12 = r9 - r8
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r14 = r4
        L41:
            if (r14 >= r12) goto L6e
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r10
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L6a
            int r15 = r9 << 3
            int r15 = r15 + r14
            r16 = r6[r15]
            r15 = r7[r15]
            if (r15 != r1) goto L6a
            if (r16 <= 0) goto L58
            goto L6a
        L58:
            androidx.collection.MutableIntObjectMap r0 = r0.placedEffects
            java.lang.Object r0 = r0.get(r1)
            com.android.mechanics.spec.builder.Effect r0 = (com.android.mechanics.spec.builder.Effect) r0
            java.lang.String r1 = "] *after* ["
            java.lang.String r3 = "], since the latter was placed*before* an effect"
            java.lang.String r5 = "Cannot place effect ["
            androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0.m(r5, r2, r1, r0, r3)
            return r4
        L6a:
            long r10 = r10 >> r13
            int r14 = r14 + 1
            goto L41
        L6e:
            if (r12 != r13) goto L75
        L70:
            if (r9 == r8) goto L75
            int r9 = r9 + 1
            goto L27
        L75:
            androidx.collection.MutableIntIntMap r3 = r0.relativeEffectPlacements
            boolean r3 = r3.containsKey(r1)
            if (r3 != 0) goto L87
            int r2 = r0.m5259addEffectLJM2TIc(r2)
            androidx.collection.MutableIntIntMap r0 = r0.relativeEffectPlacements
            r0.set(r1, r2)
            return r2
        L87:
            okio.Path$$ExternalSyntheticBUOutline0.m(r5)
            return r4
        L8b:
            okio.Path$$ExternalSyntheticBUOutline0.m(r5)
            return r4
        L8f:
            okio.Path$$ExternalSyntheticBUOutline0.m(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.mechanics.spec.builder.MotionSpecBuilderImpl.mo5261afternUw37Xg(int, com.android.mechanics.spec.builder.Effect$PlaceableAfter):int");
    }

    /* renamed from: applyEffect-Tr9_4FU, reason: not valid java name */
    public final void m5262applyEffectTr9_4FU(int i, long j, long j2, BreakpointKey breakpointKey, BreakpointKey breakpointKey2) {
        if (Intrinsics.areEqual(breakpointKey, breakpointKey2)) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return;
        }
        int i2 = 0;
        if (i == -1) {
            Breakpoint breakpointM5211xb11c5ed7 = Breakpoint.Companion.m5211xb11c5ed7(breakpointKey2, Math.max(EffectPlacement.m5249getStartimpl(j2), EffectPlacement.m5245getEndimpl(j2)), mo5243getDefaultSpringXm82nJY(), Guarantee.None.INSTANCE, BreakpointHaptics.None.INSTANCE);
            MutableObjectList mutableObjectList = this.builders;
            MutableObjectList mutableObjectList2 = mutableObjectList == null ? null : mutableObjectList;
            Object[] objArr = mutableObjectList2.content;
            int i3 = mutableObjectList2._size;
            while (i2 < i3) {
                DirectionalEffectBuilderScopeImpl directionalEffectBuilderScopeImpl = (DirectionalEffectBuilderScopeImpl) objArr[i2];
                List<Mapping> mappings$frameworks__libs__systemui__mechanics__android_common__mechanics = directionalEffectBuilderScopeImpl.getMappings$frameworks__libs__systemui__mechanics__android_common__mechanics();
                Mapping afterMapping = directionalEffectBuilderScopeImpl.getAfterMapping();
                if (afterMapping == null) {
                    afterMapping = getBaseMapping();
                }
                mappings$frameworks__libs__systemui__mechanics__android_common__mechanics.add(afterMapping);
                directionalEffectBuilderScopeImpl.getSegmentHaptics$frameworks__libs__systemui__mechanics__android_common__mechanics().add(SegmentHaptics.None.INSTANCE);
                directionalEffectBuilderScopeImpl.getBreakpoints$frameworks__libs__systemui__mechanics__android_common__mechanics().add(breakpointM5211xb11c5ed7);
                i2++;
            }
            return;
        }
        int size = getForwardBuilder().getBreakpoints$frameworks__libs__systemui__mechanics__android_common__mechanics().size();
        int size2 = getReverseBuilder().getBreakpoints$frameworks__libs__systemui__mechanics__android_common__mechanics().size();
        Object obj = this.placedEffects.get(i);
        if (obj == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return;
        }
        Effect effect = (Effect) obj;
        this.forwardInvoked = false;
        this.backwardInvoked = false;
        MutableObjectList mutableObjectList3 = this.builders;
        if (mutableObjectList3 == null) {
            mutableObjectList3 = null;
        }
        Object[] objArr2 = mutableObjectList3.content;
        int i4 = mutableObjectList3._size;
        for (int i5 = 0; i5 < i4; i5++) {
            ((DirectionalEffectBuilderScopeImpl) objArr2[i5]).resetBeforeAfter();
        }
        effect.mo5182createSpec5bRuw0(this, Math.min(EffectPlacement.m5249getStartimpl(j2), EffectPlacement.m5245getEndimpl(j2)), breakpointKey, Math.max(EffectPlacement.m5249getStartimpl(j2), EffectPlacement.m5245getEndimpl(j2)), breakpointKey2, j);
        if (!this.forwardInvoked) {
            Path$$ExternalSyntheticBUOutline0.m$1("forward() spec not defined during createSpec()");
            return;
        }
        if (!this.backwardInvoked) {
            Path$$ExternalSyntheticBUOutline0.m$1("backward() spec not defined during createSpec()");
            return;
        }
        MutableObjectList mutableObjectList4 = this.builders;
        if (mutableObjectList4 == null) {
            mutableObjectList4 = null;
        }
        Object[] objArr3 = mutableObjectList4.content;
        int i6 = mutableObjectList4._size;
        while (i2 < i6) {
            DirectionalEffectBuilderScopeImpl directionalEffectBuilderScopeImpl2 = (DirectionalEffectBuilderScopeImpl) objArr3[i2];
            int i7 = i2 == 0 ? size : size2;
            int i8 = i7 - 1;
            if (!Intrinsics.areEqual(directionalEffectBuilderScopeImpl2.getBreakpoints$frameworks__libs__systemui__mechanics__android_common__mechanics().get(i8).getKey(), breakpointKey)) {
                Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                return;
            }
            float fMax = Math.max(EffectPlacement.m5249getStartimpl(j2), EffectPlacement.m5245getEndimpl(j2));
            BreakpointHaptics afterBreakpointHaptics = directionalEffectBuilderScopeImpl2.getAfterBreakpointHaptics();
            if (afterBreakpointHaptics == null) {
                afterBreakpointHaptics = BreakpointHaptics.None.INSTANCE;
            }
            BreakpointHaptics breakpointHaptics = afterBreakpointHaptics;
            SpringParameters springParametersM5235getAfterSpringWXZkZbc = directionalEffectBuilderScopeImpl2.m5235getAfterSpringWXZkZbc();
            int i9 = i2;
            long jMo5243getDefaultSpringXm82nJY = springParametersM5235getAfterSpringWXZkZbc != null ? springParametersM5235getAfterSpringWXZkZbc.packedValue : mo5243getDefaultSpringXm82nJY();
            Guarantee afterGuarantee = directionalEffectBuilderScopeImpl2.getAfterGuarantee();
            if (afterGuarantee == null) {
                afterGuarantee = Guarantee.None.INSTANCE;
            }
            Guarantee guarantee = afterGuarantee;
            List<SemanticValue> afterSemantics = directionalEffectBuilderScopeImpl2.getAfterSemantics();
            if (afterSemantics == null) {
                afterSemantics = CollectionsKt__CollectionsKt.emptyList();
            }
            directionalEffectBuilderScopeImpl2.m5215finalizeBuilderFnVpjdckA(fMax, breakpointKey2, breakpointHaptics, jMo5243getDefaultSpringXm82nJY, guarantee, afterSemantics);
            if (directionalEffectBuilderScopeImpl2.getBreakpoints$frameworks__libs__systemui__mechanics__android_common__mechanics().size() <= i7) {
                Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                return;
            }
            if (directionalEffectBuilderScopeImpl2.m5236getBeforeSpringWXZkZbc() != null || directionalEffectBuilderScopeImpl2.getBeforeGuarantee() != null) {
                Breakpoint breakpoint = directionalEffectBuilderScopeImpl2.getBreakpoints$frameworks__libs__systemui__mechanics__android_common__mechanics().get(i8);
                List<Breakpoint> breakpoints$frameworks__libs__systemui__mechanics__android_common__mechanics = directionalEffectBuilderScopeImpl2.getBreakpoints$frameworks__libs__systemui__mechanics__android_common__mechanics();
                SpringParameters springParametersM5236getBeforeSpringWXZkZbc = directionalEffectBuilderScopeImpl2.m5236getBeforeSpringWXZkZbc();
                long jM5210getSpringXm82nJY = springParametersM5236getBeforeSpringWXZkZbc != null ? springParametersM5236getBeforeSpringWXZkZbc.packedValue : breakpoint.m5210getSpringXm82nJY();
                Guarantee beforeGuarantee = directionalEffectBuilderScopeImpl2.getBeforeGuarantee();
                if (beforeGuarantee == null) {
                    beforeGuarantee = breakpoint.getGuarantee();
                }
                breakpoints$frameworks__libs__systemui__mechanics__android_common__mechanics.set(i8, breakpoint.m5209copyvb50M2U(breakpoint.key, breakpoint.position, jM5210getSpringXm82nJY, beforeGuarantee, breakpoint.breakpointHaptics));
            }
            Mapping beforeMapping = directionalEffectBuilderScopeImpl2.getBeforeMapping();
            if (beforeMapping != null) {
                if (i7 < 2 || directionalEffectBuilderScopeImpl2.getMappings$frameworks__libs__systemui__mechanics__android_common__mechanics().get(i7 - 2) != getBaseMapping()) {
                    beforeMapping = null;
                }
                if (beforeMapping != null) {
                    directionalEffectBuilderScopeImpl2.getMappings$frameworks__libs__systemui__mechanics__android_common__mechanics().set(i7 - 2, beforeMapping);
                }
            }
            List<SemanticValue> beforeSemantics = directionalEffectBuilderScopeImpl2.getBeforeSemantics();
            if (beforeSemantics != null) {
                for (SemanticValue semanticValue : beforeSemantics) {
                    directionalEffectBuilderScopeImpl2.getSemantics$frameworks__libs__systemui__mechanics__android_common__mechanics(semanticValue.getKey()).updateBefore(i7 - 2, semanticValue.getValue());
                }
            }
            i2 = i9 + 1;
        }
    }

    @Override // com.android.mechanics.spec.builder.MotionSpecBuilderScope
    /* renamed from: at-_X4nJt0, reason: not valid java name */
    public int mo5263at_X4nJt0(float f, Effect.PlaceableAt placeableAt) {
        int iM5259addEffectLJM2TIc = m5259addEffectLJM2TIc(placeableAt);
        MutableIntLongMap mutableIntLongMap = this.absoluteEffectPlacements;
        EffectPlacement.Companion.getClass();
        mutableIntLongMap.set(iM5259addEffectLJM2TIc, EffectPlacement.Companion.m5252afterIDkGlAI(f));
        return iM5259addEffectLJM2TIc;
    }

    @Override // com.android.mechanics.spec.builder.EffectApplyScope
    public void backward(Mapping mapping, List<? extends SemanticValue> list, Function1 function1) {
        if (this.backwardInvoked) {
            Path$$ExternalSyntheticBUOutline0.m$1("Cannot define backward spec more than once");
            return;
        }
        this.backwardInvoked = true;
        getReverseBuilder().prepareBuilderFn(mapping, SegmentHaptics.None.INSTANCE, list);
        function1.invoke(getReverseBuilder());
    }

    public final float baseValue(float f) {
        return getBaseMapping().map(f);
    }

    @Override // com.android.mechanics.spec.builder.MotionSpecBuilderScope
    /* renamed from: before-_X4nJt0, reason: not valid java name */
    public int mo5264before_X4nJt0(float f, Effect.PlaceableBefore placeableBefore) {
        int iM5259addEffectLJM2TIc = m5259addEffectLJM2TIc(placeableBefore);
        MutableIntLongMap mutableIntLongMap = this.absoluteEffectPlacements;
        EffectPlacement.Companion.getClass();
        mutableIntLongMap.set(iM5259addEffectLJM2TIc, EffectPlacement.Companion.m5253beforeIDkGlAI(f));
        return iM5259addEffectLJM2TIc;
    }

    @Override // com.android.mechanics.spec.builder.MotionSpecBuilderScope
    /* renamed from: before-nUw37Xg, reason: not valid java name */
    public int mo5265beforenUw37Xg(int i, Effect.PlaceableBefore placeableBefore) {
        if (!this.placedEffects.containsKey(i)) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return 0;
        }
        int i2 = -i;
        if (this.relativeEffectPlacements.containsKey(i2)) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return 0;
        }
        int iM5259addEffectLJM2TIc = m5259addEffectLJM2TIc(placeableBefore);
        this.relativeEffectPlacements.set(i2, iM5259addEffectLJM2TIc);
        return iM5259addEffectLJM2TIc;
    }

    @Override // com.android.mechanics.spec.builder.MotionSpecBuilderScope
    /* renamed from: between-pty0mFM, reason: not valid java name */
    public int mo5266betweenpty0mFM(float f, float f2, Effect.PlaceableBetween placeableBetween) {
        int iM5259addEffectLJM2TIc = m5259addEffectLJM2TIc(placeableBetween);
        MutableIntLongMap mutableIntLongMap = this.absoluteEffectPlacements;
        EffectPlacement.Companion.getClass();
        mutableIntLongMap.set(iM5259addEffectLJM2TIc, EffectPlacement.Companion.m5254between2wAvMCY(f, f2));
        return iM5259addEffectLJM2TIc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cc A[PHI: r8
  0x00cc: PHI (r8v4 int) = (r8v3 int), (r8v5 int) binds: [B:15:0x009a, B:22:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.mechanics.spec.MotionSpec build() {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.mechanics.spec.builder.MotionSpecBuilderImpl.build():com.android.mechanics.spec.MotionSpec");
    }

    @Override // com.android.mechanics.spec.builder.EffectApplyScope
    public void forward(Mapping mapping, SegmentHaptics segmentHaptics, List<? extends SemanticValue> list, Function1 function1) {
        if (this.forwardInvoked) {
            Path$$ExternalSyntheticBUOutline0.m$1("Cannot define forward spec more than once");
            return;
        }
        this.forwardInvoked = true;
        getForwardBuilder().prepareBuilderFn(mapping, segmentHaptics, list);
        function1.invoke(getForwardBuilder());
    }

    @Override // com.android.mechanics.spec.builder.EffectApplyScope
    public Mapping getBaseMapping() {
        return this.baseMapping;
    }

    @Override // com.android.mechanics.spec.builder.EffectApplyScope
    /* renamed from: getDefaultSpring-Xm82nJY */
    public long mo5243getDefaultSpringXm82nJY() {
        return this.defaultSpring;
    }

    @Override // com.android.mechanics.spec.builder.MotionSpecBuilderScope, com.android.mechanics.spec.builder.MotionBuilderContext, androidx.compose.ui.unit.Density
    public float getDensity() {
        return this.$$delegate_0.getDensity();
    }

    @Override // com.android.mechanics.spec.builder.MotionSpecBuilderScope, com.android.mechanics.spec.builder.MotionBuilderContext
    public MaterialSprings getEffects() {
        return this.$$delegate_0.getEffects();
    }

    @Override // com.android.mechanics.spec.builder.MotionSpecBuilderScope, com.android.mechanics.spec.builder.MotionBuilderContext, androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
        return this.$$delegate_0.getFontScale();
    }

    @Override // com.android.mechanics.spec.builder.MotionSpecBuilderScope, com.android.mechanics.spec.builder.MotionBuilderContext
    public MaterialSprings getSpatial() {
        return this.$$delegate_0.getSpatial();
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx--R2X_6o */
    public final int mo232roundToPxR2X_6o(long j) {
        return this.$$delegate_0.mo232roundToPxR2X_6o(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx-0680j_4 */
    public final int mo233roundToPx0680j_4(float f) {
        return this.$$delegate_0.mo233roundToPx0680j_4(f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toDp-GaN1DYA */
    public final float mo234toDpGaN1DYA(long j) {
        return this.$$delegate_0.mo234toDpGaN1DYA(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    public final float mo235toDpu2uoSUM(float f) {
        return this.$$delegate_0.mo235toDpu2uoSUM(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDpSize-k-rfVVM */
    public final long mo237toDpSizekrfVVM(long j) {
        return this.$$delegate_0.mo237toDpSizekrfVVM(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx--R2X_6o */
    public final float mo238toPxR2X_6o(long j) {
        return this.$$delegate_0.mo238toPxR2X_6o(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx-0680j_4 */
    public final float mo239toPx0680j_4(float f) {
        return this.$$delegate_0.mo239toPx0680j_4(f);
    }

    @Override // com.android.mechanics.spec.builder.MotionSpecBuilderScope, com.android.mechanics.spec.builder.MotionBuilderContext, androidx.compose.ui.unit.Density
    public Rect toRect(DpRect dpRect) {
        return this.$$delegate_0.toRect(dpRect);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSize-XkaWNTQ */
    public final long mo240toSizeXkaWNTQ(long j) {
        return this.$$delegate_0.mo240toSizeXkaWNTQ(j);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toSp-0xMU5do */
    public final long mo241toSp0xMU5do(float f) {
        return this.$$delegate_0.mo241toSp0xMU5do(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSp-kPz2Gy4 */
    public final long mo242toSpkPz2Gy4(float f) {
        return this.$$delegate_0.mo242toSpkPz2Gy4(f);
    }

    @Override // com.android.mechanics.spec.builder.EffectApplyScope
    public void unidirectional(Mapping mapping, List<? extends SemanticValue> list, Function1 function1) {
        forward(mapping, SegmentHaptics.None.INSTANCE, list, function1);
        backward(mapping, list, function1);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    public final float mo236toDpu2uoSUM(int i) {
        return this.$$delegate_0.mo236toDpu2uoSUM(i);
    }

    @Override // com.android.mechanics.spec.builder.EffectApplyScope
    public void unidirectional(Mapping mapping, List<? extends SemanticValue> list) {
        forward(mapping, list);
        backward(mapping, list);
    }

    @Override // com.android.mechanics.spec.builder.EffectApplyScope
    public void forward(Mapping mapping, List<? extends SemanticValue> list) {
        if (!this.forwardInvoked) {
            this.forwardInvoked = true;
            getForwardBuilder().prepareBuilderFn(mapping, SegmentHaptics.None.INSTANCE, list);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Cannot define forward spec more than once");
        }
    }

    @Override // com.android.mechanics.spec.builder.EffectApplyScope
    public void backward(Mapping mapping, List<? extends SemanticValue> list) {
        if (!this.backwardInvoked) {
            this.backwardInvoked = true;
            getReverseBuilder().prepareBuilderFn(mapping, SegmentHaptics.None.INSTANCE, list);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Cannot define backward spec more than once");
        }
    }
}
