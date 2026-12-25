package com.android.systemui.scene.shared.model;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$$ExternalSyntheticBUOutline0;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.scene.ui.composable.SceneContainerTransitionsBuilder;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SceneContainerConfig {
    private final SceneKey initialSceneKey;
    private final Map<SceneKey, Integer> navigationDistances;
    private final List<OverlayKey> overlayKeys;
    private final List<SceneKey> sceneKeys;
    private final SceneContainerTransitionsBuilder transitionsBuilder;

    public SceneContainerConfig(List<SceneKey> list, SceneKey sceneKey, List<OverlayKey> list2, Map<SceneKey, Integer> map, SceneContainerTransitionsBuilder sceneContainerTransitionsBuilder) {
        this.sceneKeys = list;
        this.initialSceneKey = sceneKey;
        this.overlayKeys = list2;
        this.navigationDistances = map;
        this.transitionsBuilder = sceneContainerTransitionsBuilder;
        if (list.isEmpty()) {
            Path$$ExternalSyntheticBUOutline0.m$1("A container must have at least one scene key.");
            throw null;
        }
        if (!list.contains(sceneKey)) {
            Fragment$$ExternalSyntheticBUOutline0.m$1("The initial key \"", sceneKey, "\" is not present in this container.");
            throw null;
        }
        if (Intrinsics.areEqual(map.keySet(), CollectionsKt___CollectionsKt.toSet(list))) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Scene keys and distance map must match.");
        throw null;
    }

    public final List<SceneKey> component1() {
        return this.sceneKeys;
    }

    public final SceneKey component2() {
        return this.initialSceneKey;
    }

    public final List<OverlayKey> component3() {
        return this.overlayKeys;
    }

    public final Map<SceneKey, Integer> component4() {
        return this.navigationDistances;
    }

    public final SceneContainerTransitionsBuilder component5() {
        return this.transitionsBuilder;
    }

    public final SceneContainerConfig copy(List<SceneKey> list, SceneKey sceneKey, List<OverlayKey> list2, Map<SceneKey, Integer> map, SceneContainerTransitionsBuilder sceneContainerTransitionsBuilder) {
        return new SceneContainerConfig(list, sceneKey, list2, map, sceneContainerTransitionsBuilder);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SceneContainerConfig)) {
            return false;
        }
        SceneContainerConfig sceneContainerConfig = (SceneContainerConfig) obj;
        return Intrinsics.areEqual(this.sceneKeys, sceneContainerConfig.sceneKeys) && Intrinsics.areEqual(this.initialSceneKey, sceneContainerConfig.initialSceneKey) && Intrinsics.areEqual(this.overlayKeys, sceneContainerConfig.overlayKeys) && Intrinsics.areEqual(this.navigationDistances, sceneContainerConfig.navigationDistances) && Intrinsics.areEqual(this.transitionsBuilder, sceneContainerConfig.transitionsBuilder);
    }

    public final SceneKey getInitialSceneKey() {
        return this.initialSceneKey;
    }

    public final Map<SceneKey, Integer> getNavigationDistances() {
        return this.navigationDistances;
    }

    public final List<OverlayKey> getOverlayKeys() {
        return this.overlayKeys;
    }

    public final List<SceneKey> getSceneKeys() {
        return this.sceneKeys;
    }

    public final SceneContainerTransitionsBuilder getTransitionsBuilder() {
        return this.transitionsBuilder;
    }

    public final int hashCode() {
        return this.transitionsBuilder.hashCode() + ((this.navigationDistances.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.initialSceneKey.hashCode() + (this.sceneKeys.hashCode() * 31)) * 31, 31, this.overlayKeys)) * 31);
    }

    public String toString() {
        return "SceneContainerConfig(sceneKeys=" + this.sceneKeys + ", initialSceneKey=" + this.initialSceneKey + ", overlayKeys=" + this.overlayKeys + ", navigationDistances=" + this.navigationDistances + ", transitionsBuilder=" + this.transitionsBuilder + ")";
    }
}
