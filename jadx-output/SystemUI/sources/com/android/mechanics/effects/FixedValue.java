package com.android.mechanics.effects;

import com.android.mechanics.spec.BreakpointKey;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.builder.Effect;
import com.android.mechanics.spec.builder.EffectApplyScope;
import com.android.mechanics.spec.builder.MotionBuilderContext;
import com.android.mechanics.spec.builder.MotionSpecBuilderImpl;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FixedValue implements Effect.PlaceableAfter, Effect.PlaceableBefore, Effect.PlaceableBetween {
    public final float value;
    public static final Companion Companion = new Companion();
    private static final FixedValue Zero = new FixedValue(0.0f);
    private static final FixedValue One = new FixedValue(1.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final FixedValue getOne() {
            return FixedValue.One;
        }

        public final FixedValue getZero() {
            return FixedValue.Zero;
        }
    }

    public FixedValue(float f) {
        this.value = f;
    }

    @Override // com.android.mechanics.spec.builder.Effect.PlaceableAfter, com.android.mechanics.spec.builder.Effect, com.android.mechanics.spec.builder.Effect.PlaceableBefore, com.android.mechanics.spec.builder.Effect.PlaceableBetween
    /* renamed from: createSpec-5bR-uw0, reason: not valid java name */
    public void mo5182createSpec5bRuw0(EffectApplyScope effectApplyScope, float f, BreakpointKey breakpointKey, float f2, BreakpointKey breakpointKey2, long j) {
        ((MotionSpecBuilderImpl) effectApplyScope).unidirectional(new Mapping.Fixed(this.value), CollectionsKt__CollectionsKt.emptyList());
    }

    public final float getValue() {
        return this.value;
    }

    @Override // com.android.mechanics.spec.builder.Effect.PlaceableAfter, com.android.mechanics.spec.builder.Effect.PlaceableBefore
    public float intrinsicSize(MotionBuilderContext motionBuilderContext) {
        return Float.NaN;
    }
}
