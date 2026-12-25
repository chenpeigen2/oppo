package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.foundation.gestures.Orientation;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.UserActionDistance;
import com.android.compose.animation.scene.UserActionDistanceScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FromLockscreenToSingleShadeTransitionKt$lockscreenToSingleShadeTransition$1$1 implements UserActionDistance {
    public /* synthetic */ Float $transitionDistancePx;

    @Override // com.android.compose.animation.scene.UserActionDistance
    public final float absoluteDistance(UserActionDistanceScope userActionDistanceScope, ContentKey contentKey, ContentKey contentKey2, Orientation orientation) {
        return this.$transitionDistancePx.floatValue();
    }
}
