package com.android.systemui.communal.domain.model;

import com.android.compose.animation.scene.SceneKey;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalTransitionProgressModel$Idle {
    private final SceneKey scene;

    public CommunalTransitionProgressModel$Idle(SceneKey sceneKey) {
        this.scene = sceneKey;
    }

    public final SceneKey component1() {
        return this.scene;
    }

    public final CommunalTransitionProgressModel$Idle copy(SceneKey sceneKey) {
        return new CommunalTransitionProgressModel$Idle(sceneKey);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CommunalTransitionProgressModel$Idle) && Intrinsics.areEqual(this.scene, ((CommunalTransitionProgressModel$Idle) obj).scene);
    }

    public final SceneKey getScene() {
        return this.scene;
    }

    public final int hashCode() {
        return this.scene.hashCode();
    }

    public String toString() {
        return "Idle(scene=" + this.scene + ")";
    }
}
