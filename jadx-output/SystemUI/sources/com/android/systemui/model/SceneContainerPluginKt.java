package com.android.systemui.model;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.scene.shared.model.Scenes;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SceneContainerPluginKt {
    public static final boolean access$isOccluded(SceneKey sceneKey) {
        return Intrinsics.areEqual(sceneKey, Scenes.Occluded) || Intrinsics.areEqual(sceneKey, Scenes.Dream);
    }
}
