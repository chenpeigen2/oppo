package com.android.systemui.bouncer.ui.composable;

import com.android.compose.animation.scene.SceneKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SceneKeys {
    public static final SceneKeys INSTANCE = new SceneKeys();
    private static final SceneKey ContiguousSceneKey = new SceneKey("default");
    private static final SceneKey SplitSceneKey = new SceneKey("split");

    public final SceneKey getContiguousSceneKey() {
        return ContiguousSceneKey;
    }

    public final SceneKey getSplitSceneKey() {
        return SplitSceneKey;
    }
}
