package com.android.systemui.communal.shared.model;

import com.android.compose.animation.scene.SceneKey;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalScenes {
    public static final SceneKey Blank;
    public static final SceneKey Communal;
    public static final SceneKey Default;
    public static final CommunalScenes INSTANCE = new CommunalScenes();

    static {
        SceneKey sceneKey = new SceneKey("blank");
        Blank = sceneKey;
        Communal = new SceneKey("communal");
        Default = sceneKey;
    }

    public final boolean isCommunal(SceneKey sceneKey) {
        return Intrinsics.areEqual(sceneKey, Communal);
    }

    public final SceneKey toSceneContainerSceneKey(SceneKey sceneKey) {
        if (!Intrinsics.areEqual(sceneKey, Blank)) {
            Intrinsics.areEqual(sceneKey, Communal);
        }
        return sceneKey;
    }
}
