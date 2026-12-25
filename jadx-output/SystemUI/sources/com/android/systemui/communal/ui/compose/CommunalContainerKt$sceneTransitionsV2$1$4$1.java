package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.gestures.Orientation;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.UserActionDistance;
import com.android.compose.animation.scene.UserActionDistanceScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalContainerKt$sceneTransitionsV2$1$4$1 implements UserActionDistance {
    public static final CommunalContainerKt$sceneTransitionsV2$1$4$1 INSTANCE = new CommunalContainerKt$sceneTransitionsV2$1$4$1();

    @Override // com.android.compose.animation.scene.UserActionDistance
    public final float absoluteDistance(UserActionDistanceScope userActionDistanceScope, ContentKey contentKey, ContentKey contentKey2, Orientation orientation) {
        if (userActionDistanceScope.mo4861targetSizeGG5KONw(contentKey) != null) {
            return ((int) (r0.packedValue >> 32)) * 0.5f;
        }
        return 0.0f;
    }
}
