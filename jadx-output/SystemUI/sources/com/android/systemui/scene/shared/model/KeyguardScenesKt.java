package com.android.systemui.scene.shared.model;

import com.android.compose.animation.scene.SceneKey;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class KeyguardScenesKt {
    private static final Set<SceneKey> keyguardScenes = SetsKt__SetsKt.setOf((Object[]) new SceneKey[]{Scenes.Lockscreen, Scenes.Communal, Scenes.Dream, Scenes.Occluded});
    private static final Set<SceneKey> nonKeyguardScenes = SetsKt__SetsKt.setOf((Object[]) new SceneKey[]{Scenes.Gone, Scenes.QuickSettings, Scenes.Shade});

    public static final boolean isKeyguardScene(SceneKey sceneKey) {
        if (keyguardScenes.contains(sceneKey)) {
            return true;
        }
        if (nonKeyguardScenes.contains(sceneKey)) {
            return false;
        }
        Gson$$ExternalSyntheticBUOutline0.m(sceneKey, "Unknown scene: ");
        return false;
    }
}
