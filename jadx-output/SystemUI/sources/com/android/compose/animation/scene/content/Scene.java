package com.android.compose.animation.scene.content;

import androidx.compose.foundation.OverscrollFactory;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutImpl;
import com.android.compose.animation.scene.UserAction;
import com.android.compose.animation.scene.UserActionResult;
import java.util.Map;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Scene extends Content {
    private final SceneKey key;

    public Scene(SceneKey sceneKey, SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Function3 function3, Map<UserAction.Resolved, ? extends UserActionResult> map, float f, long j, OverscrollFactory overscrollFactory, boolean z) {
        super(sceneKey, sceneTransitionLayoutImpl, function3, map, f, j, overscrollFactory, z);
        this.key = sceneKey;
    }

    public String toString() {
        return "Scene(key=" + getKey() + ")";
    }

    @Override // com.android.compose.animation.scene.content.Content
    public SceneKey getKey() {
        return this.key;
    }
}
