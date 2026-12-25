package com.android.systemui.notifications.ui.composable.row;

import com.android.compose.animation.scene.SceneKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BundleHeader$Scenes {
    public static final BundleHeader$Scenes INSTANCE = new BundleHeader$Scenes();
    private static final SceneKey Collapsed = new SceneKey("Collapsed");
    private static final SceneKey Expanded = new SceneKey("Expanded");

    public final SceneKey getCollapsed() {
        return Collapsed;
    }

    public final SceneKey getExpanded() {
        return Expanded;
    }
}
