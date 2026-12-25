package com.android.compose.animation.scene;

import androidx.compose.ui.unit.LayoutDirection;
import com.android.compose.animation.scene.UserActionResult;
import kotlin.Pair;
import kotlin.TuplesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class UserAction {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Resolved {
    }

    public abstract Resolved resolve$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(LayoutDirection layoutDirection);

    public final Pair<UserAction, UserActionResult> to(SceneKey sceneKey) {
        return TuplesKt.to(this, UserActionResult.Companion.invoke$default(UserActionResult.Companion, sceneKey, null, 6));
    }

    public final Pair<UserAction, UserActionResult> to(OverlayKey overlayKey) {
        return TuplesKt.to(this, new UserActionResult.ShowOverlay(overlayKey, null, 14));
    }
}
