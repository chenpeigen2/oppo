package com.android.mechanics.spec.builder;

import com.android.mechanics.spec.builder.Effect;
import com.android.mechanics.spec.builder.EffectPlacement;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MotionSpecBuilderImplKt {
    /* renamed from: access$measureEffect-VYxtfWs, reason: not valid java name */
    public static final long m5267access$measureEffectVYxtfWs(MotionSpecBuilderImpl motionSpecBuilderImpl, Effect effect, long j) {
        int iOrdinal = EffectPlacement.m5250getTypeimpl(j).ordinal();
        if (iOrdinal == 0) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return 0L;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return 0L;
                }
            } else {
                if (!(effect instanceof Effect.PlaceableAfter)) {
                    Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                    return 0L;
                }
                float fIntrinsicSize = ((Effect.PlaceableAfter) effect).intrinsicSize(motionSpecBuilderImpl);
                if (Math.abs(fIntrinsicSize) <= Float.MAX_VALUE) {
                    if (fIntrinsicSize < 0.0f) {
                        Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                        return 0L;
                    }
                    EffectPlacement.Companion companion = EffectPlacement.Companion;
                    float fM5249getStartimpl = EffectPlacement.m5249getStartimpl(j);
                    float fM5249getStartimpl2 = EffectPlacement.m5249getStartimpl(j) + fIntrinsicSize;
                    companion.getClass();
                    return EffectPlacement.Companion.m5254between2wAvMCY(fM5249getStartimpl, fM5249getStartimpl2);
                }
            }
        } else {
            if (!(effect instanceof Effect.PlaceableBefore)) {
                Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                return 0L;
            }
            float fIntrinsicSize2 = ((Effect.PlaceableBefore) effect).intrinsicSize(motionSpecBuilderImpl);
            if (Math.abs(fIntrinsicSize2) <= Float.MAX_VALUE) {
                if (fIntrinsicSize2 < 0.0f) {
                    Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                    return 0L;
                }
                EffectPlacement.Companion companion2 = EffectPlacement.Companion;
                float fM5249getStartimpl3 = EffectPlacement.m5249getStartimpl(j);
                float fM5249getStartimpl4 = EffectPlacement.m5249getStartimpl(j) - fIntrinsicSize2;
                companion2.getClass();
                return EffectPlacement.Companion.m5254between2wAvMCY(fM5249getStartimpl3, fM5249getStartimpl4);
            }
        }
        return j;
    }
}
