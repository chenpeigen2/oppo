package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.foundation.gestures.Orientation;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.UserActionDistance;
import com.android.compose.animation.scene.UserActionDistanceScope;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FromLockscreenToSplitShadeTransitionKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.ui.composable.transitions.FromLockscreenToSplitShadeTransitionKt$lockscreenToSplitShadeTransition$1, reason: invalid class name */
    public final class AnonymousClass1 implements UserActionDistance {
        public /* synthetic */ float $transitionDistancePx;

        @Override // com.android.compose.animation.scene.UserActionDistance
        public final float absoluteDistance(UserActionDistanceScope userActionDistanceScope, ContentKey contentKey, ContentKey contentKey2, Orientation orientation) {
            return this.$transitionDistancePx;
        }
    }

    public static final void lockscreenToSplitShadeTransition(TransitionBuilder transitionBuilder, float f, double d) {
        FromLockscreenFadeOutTransitionKt.lockscreenFadeOutTransition(transitionBuilder, d);
        ToSplitShadeTransitionKt.toSplitShadeTransition(transitionBuilder, d);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$transitionDistancePx = f;
        VarHandle.storeStoreFence();
        transitionBuilder.setDistance(anonymousClass1);
    }
}
