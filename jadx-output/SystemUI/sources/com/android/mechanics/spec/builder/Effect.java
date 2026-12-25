package com.android.mechanics.spec.builder;

import com.android.mechanics.spec.BreakpointKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface Effect {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PlaceableAfter extends Effect {
        @Override // com.android.mechanics.spec.builder.Effect, com.android.mechanics.spec.builder.Effect.PlaceableBefore, com.android.mechanics.spec.builder.Effect.PlaceableBetween
        /* renamed from: createSpec-5bR-uw0 */
        /* synthetic */ void mo5182createSpec5bRuw0(EffectApplyScope effectApplyScope, float f, BreakpointKey breakpointKey, float f2, BreakpointKey breakpointKey2, long j);

        float intrinsicSize(MotionBuilderContext motionBuilderContext);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PlaceableAt extends Effect {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PlaceableBefore extends Effect {
        /* renamed from: createSpec-5bR-uw0 */
        /* synthetic */ void mo5182createSpec5bRuw0(EffectApplyScope effectApplyScope, float f, BreakpointKey breakpointKey, float f2, BreakpointKey breakpointKey2, long j);

        float intrinsicSize(MotionBuilderContext motionBuilderContext);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PlaceableBetween extends Effect {
        /* renamed from: createSpec-5bR-uw0 */
        /* synthetic */ void mo5182createSpec5bRuw0(EffectApplyScope effectApplyScope, float f, BreakpointKey breakpointKey, float f2, BreakpointKey breakpointKey2, long j);
    }

    /* renamed from: createSpec-5bR-uw0 */
    void mo5182createSpec5bRuw0(EffectApplyScope effectApplyScope, float f, BreakpointKey breakpointKey, float f2, BreakpointKey breakpointKey2, long j);
}
