package androidx.compose.animation;

import androidx.compose.animation.SharedTransitionScope;
import androidx.compose.ui.geometry.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SharedTransitionDefaults {
    public static final SharedTransitionDefaults INSTANCE = new SharedTransitionDefaults();
    private static final BoundsTransform BoundsTransform = new SharedTransitionDefaults$$ExternalSyntheticLambda0();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SharedContentConfig implements SharedTransitionScope.SharedContentConfig {
        public static final SharedContentConfig INSTANCE = new SharedContentConfig();

        @Override // androidx.compose.animation.SharedTransitionScope.SharedContentConfig
        /* renamed from: alternativeTargetBoundsInTransitionScopeAfterRemoval-cSwnlzA */
        public /* bridge */ /* synthetic */ Rect mo52alternativeTargetBoundsInTransitionScopeAfterRemovalcSwnlzA(SharedTransitionScope.SharedContentState sharedContentState, Rect rect, long j) {
            return super.mo52alternativeTargetBoundsInTransitionScopeAfterRemovalcSwnlzA(sharedContentState, rect, j);
        }

        @Override // androidx.compose.animation.SharedTransitionScope.SharedContentConfig
        public /* bridge */ /* synthetic */ boolean getShouldKeepEnabledForOngoingAnimation() {
            return super.getShouldKeepEnabledForOngoingAnimation();
        }

        @Override // androidx.compose.animation.SharedTransitionScope.SharedContentConfig
        public /* bridge */ /* synthetic */ boolean isEnabled(SharedTransitionScope.SharedContentState sharedContentState) {
            return super.isEnabled(sharedContentState);
        }
    }

    public final BoundsTransform getBoundsTransform() {
        return BoundsTransform;
    }
}
