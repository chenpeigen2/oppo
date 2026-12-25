package com.android.systemui.scene.shared.model;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenMovableParentKeys;
import com.android.systemui.shade.ShadeStateTraceLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Scenes {
    public static final Scenes INSTANCE = new Scenes();
    public static final SceneKey Communal = new SceneKey("communal");
    public static final SceneKey Dream = new SceneKey("dream");
    public static final SceneKey Gone = new SceneKey("gone");
    public static final SceneKey Lockscreen = LockscreenMovableParentKeys.INSTANCE.getLockscreen();
    public static final SceneKey Occluded = new SceneKey("occluded");
    public static final SceneKey QuickSettings = new SceneKey("quick_settings");
    public static final SceneKey Shade = new SceneKey(ShadeStateTraceLogger.TRACK_GROUP_NAME);
}
