package com.android.compose.animation.scene;

import androidx.compose.foundation.gestures.Orientation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FixedDistance implements UserActionDistance {
    public float distance;

    @Override // com.android.compose.animation.scene.UserActionDistance
    public float absoluteDistance(UserActionDistanceScope userActionDistanceScope, ContentKey contentKey, ContentKey contentKey2, Orientation orientation) {
        return ((UserActionGestureScopeImpl) userActionDistanceScope).mo239toPx0680j_4(this.distance);
    }
}
