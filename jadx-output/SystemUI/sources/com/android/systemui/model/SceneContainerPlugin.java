package com.android.systemui.model;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.shade.shared.model.ShadeMode;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SceneContainerPlugin {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class SceneContainerPluginState {
        public final boolean isVisible;
        private final Set<OverlayKey> overlays;
        private final SceneKey scene;
        private final SceneKey sceneBehind;
        private final ShadeMode shadeMode;

        public SceneContainerPluginState(SceneKey sceneKey, SceneKey sceneKey2, Set<OverlayKey> set, boolean z, ShadeMode shadeMode) {
            this.scene = sceneKey;
            this.sceneBehind = sceneKey2;
            this.overlays = set;
            this.isVisible = z;
            this.shadeMode = shadeMode;
        }

        public final SceneKey component1() {
            return this.scene;
        }

        public final SceneKey component2() {
            return this.sceneBehind;
        }

        public final Set<OverlayKey> component3() {
            return this.overlays;
        }

        public final ShadeMode component5() {
            return this.shadeMode;
        }

        public final SceneContainerPluginState copy(SceneKey sceneKey, SceneKey sceneKey2, Set<OverlayKey> set, boolean z, ShadeMode shadeMode) {
            return new SceneContainerPluginState(sceneKey, sceneKey2, set, z, shadeMode);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SceneContainerPluginState)) {
                return false;
            }
            SceneContainerPluginState sceneContainerPluginState = (SceneContainerPluginState) obj;
            return Intrinsics.areEqual(this.scene, sceneContainerPluginState.scene) && Intrinsics.areEqual(this.sceneBehind, sceneContainerPluginState.sceneBehind) && Intrinsics.areEqual(this.overlays, sceneContainerPluginState.overlays) && this.isVisible == sceneContainerPluginState.isVisible && Intrinsics.areEqual(this.shadeMode, sceneContainerPluginState.shadeMode);
        }

        public final Set<OverlayKey> getOverlays() {
            return this.overlays;
        }

        public final SceneKey getScene() {
            return this.scene;
        }

        public final SceneKey getSceneBehind() {
            return this.sceneBehind;
        }

        public final ShadeMode getShadeMode() {
            return this.shadeMode;
        }

        public final int hashCode() {
            int iHashCode = this.scene.hashCode() * 31;
            SceneKey sceneKey = this.sceneBehind;
            return this.shadeMode.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((this.overlays.hashCode() + ((iHashCode + (sceneKey == null ? 0 : sceneKey.hashCode())) * 31)) * 31, 31, this.isVisible);
        }

        public String toString() {
            return "SceneContainerPluginState(scene=" + this.scene + ", sceneBehind=" + this.sceneBehind + ", overlays=" + this.overlays + ", isVisible=" + this.isVisible + ", shadeMode=" + this.shadeMode + ")";
        }
    }

    Boolean flagValueOverride(long j, int i);
}
