package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.Easings;
import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.UserActionDistance;
import com.android.compose.animation.scene.UserActionDistanceScope;
import com.android.systemui.bouncer.ui.composable.Bouncer$Elements;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FromBouncerTransitionKt {
    public static final float BOUNCER_INITIAL_TRANSLATION = Dp.m4514constructorimpl(48.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.ui.composable.transitions.FromBouncerTransitionKt$fromBouncerTransition$1, reason: invalid class name */
    public final class AnonymousClass1 implements UserActionDistance {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // com.android.compose.animation.scene.UserActionDistance
        public final float absoluteDistance(UserActionDistanceScope userActionDistanceScope, ContentKey contentKey, ContentKey contentKey2, Orientation orientation) {
            if (userActionDistanceScope.mo4861targetSizeGG5KONw(contentKey) != null) {
                return ((int) (r0.packedValue & 4294967295L)) * 0.5f;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return 0.0f;
        }
    }

    public static final void fromBouncerPreview(TransitionBuilder transitionBuilder) {
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, null, Easings.INSTANCE.getPredictiveBack(), new FromBouncerTransitionKt$$ExternalSyntheticLambda0(2), 3);
    }

    public static final void fromBouncerTransition(TransitionBuilder transitionBuilder, boolean z) {
        Float fValueOf = Float.valueOf(0.5f);
        transitionBuilder.setSpec(AnimationSpecKt.tween$default(500, 0, null, 6));
        transitionBuilder.setDistance(AnonymousClass1.INSTANCE);
        PropertyTransformationBuilder.m4900translateVpY3zN4$default(transitionBuilder, Bouncer$Elements.INSTANCE.getContent(), 0.0f, Dp.m4514constructorimpl((z ? -1 : 1) * BOUNCER_INITIAL_TRANSLATION), 2);
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, fValueOf, null, new FromBouncerTransitionKt$$ExternalSyntheticLambda0(0), 5);
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, fValueOf, null, null, new FromBouncerTransitionKt$$ExternalSyntheticLambda0(1), 6);
    }

    public static final float getBOUNCER_INITIAL_TRANSLATION() {
        return BOUNCER_INITIAL_TRANSLATION;
    }
}
