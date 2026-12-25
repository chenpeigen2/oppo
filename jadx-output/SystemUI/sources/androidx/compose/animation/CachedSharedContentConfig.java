package androidx.compose.animation;

import androidx.compose.animation.SharedTransitionScope;
import androidx.compose.ui.geometry.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CachedSharedContentConfig implements SharedTransitionScope.SharedContentConfig {
    public static final CachedSharedContentConfig INSTANCE = new CachedSharedContentConfig();

    @Override // androidx.compose.animation.SharedTransitionScope.SharedContentConfig
    /* renamed from: alternativeTargetBoundsInTransitionScopeAfterRemoval-cSwnlzA, reason: not valid java name */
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
