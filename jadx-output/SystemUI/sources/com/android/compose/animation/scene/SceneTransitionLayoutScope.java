package com.android.compose.animation.scene;

import androidx.compose.foundation.OverscrollFactory;
import androidx.compose.ui.Alignment;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface SceneTransitionLayoutScope {
    static /* synthetic */ void scene$default(SceneTransitionLayoutScope sceneTransitionLayoutScope, SceneKey sceneKey, Map map, Function3 function3, int i) {
        if ((i & 2) != 0) {
            map = MapsKt__MapsKt.emptyMap();
        }
        ((SceneTransitionLayoutImpl$updateContents$1) sceneTransitionLayoutScope).scene(sceneKey, map, null, (i & 8) == 0, function3);
    }

    void overlay(OverlayKey overlayKey, Map<UserAction, ? extends UserActionResult> map, Alignment alignment, boolean z, OverscrollFactory overscrollFactory, boolean z2, Function3 function3);

    void scene(SceneKey sceneKey, Map<UserAction, ? extends UserActionResult> map, OverscrollFactory overscrollFactory, boolean z, Function3 function3);
}
