package com.android.compose.gesture.effect;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OffsetOverscrollEffect extends BaseContentOverscrollEffect {
    public static final Companion Companion = new Companion();
    public static final float DefaultMaxDistance = Dp.m4514constructorimpl(400.0f);
    public static final float ShortMaxDistance = Dp.m4514constructorimpl(50.0f);
    private final DelegatableNode node;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: computeOffset-wH6b6FI, reason: not valid java name */
        public final int m4955computeOffsetwH6b6FI(Density density, float f, float f2) {
            float fMo239toPx0680j_4 = density.mo239toPx0680j_4(f2);
            return MathKt.roundToInt(ProgressConverter.Companion.getDefault().convert(f / fMo239toPx0680j_4) * fMo239toPx0680j_4);
        }

        /* renamed from: getDefaultMaxDistance-D9Ej5fM, reason: not valid java name */
        public final float m4956getDefaultMaxDistanceD9Ej5fM() {
            return OffsetOverscrollEffect.DefaultMaxDistance;
        }

        /* renamed from: getShortMaxDistance-D9Ej5fM, reason: not valid java name */
        public final float m4957getShortMaxDistanceD9Ej5fM() {
            return OffsetOverscrollEffect.ShortMaxDistance;
        }
    }

    public OffsetOverscrollEffect(CoroutineScope coroutineScope, AnimationSpec animationSpec, float f) {
        super(coroutineScope, animationSpec);
        this.node = new OffsetOverscrollEffect$node$1(this, f);
    }

    @Override // com.android.compose.gesture.effect.BaseContentOverscrollEffect, com.android.compose.gesture.effect.ContentOverscrollEffect, androidx.compose.foundation.OverscrollEffect
    public /* bridge */ /* synthetic */ Modifier getEffectModifier() {
        return super.getEffectModifier();
    }

    @Override // com.android.compose.gesture.effect.BaseContentOverscrollEffect, com.android.compose.gesture.effect.ContentOverscrollEffect, androidx.compose.foundation.OverscrollEffect
    public DelegatableNode getNode() {
        return this.node;
    }
}
