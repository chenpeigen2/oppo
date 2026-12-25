package com.android.compose.animation.scene;

import androidx.compose.foundation.OverscrollFactory;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.compose.animation.scene.UserAction;
import com.android.compose.animation.scene.content.Content;
import com.android.compose.animation.scene.content.Overlay;
import com.android.compose.animation.scene.content.Scene;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SceneTransitionLayoutImpl$updateContents$1 implements SceneTransitionLayoutScope {
    public /* synthetic */ OverscrollFactory $defaultEffectFactory;
    public /* synthetic */ LayoutDirection $layoutDirection;
    public /* synthetic */ Ref$BooleanRef $overlaysDefined;
    public /* synthetic */ Set $overlaysToRemove;
    public /* synthetic */ long $parentZIndex;
    public /* synthetic */ Set $scenesToRemove;
    public /* synthetic */ Ref$IntRef $zIndex;
    public /* synthetic */ SceneTransitionLayoutImpl this$0;

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutScope
    public final void overlay(OverlayKey overlayKey, Map map, Alignment alignment, boolean z, OverscrollFactory overscrollFactory, boolean z2, Function3 function3) {
        this.$overlaysDefined.element = true;
        this.$overlaysToRemove.remove(overlayKey);
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.this$0;
        Overlay overlay = (Overlay) sceneTransitionLayoutImpl.getOverlays().get(overlayKey);
        Map<UserAction.Resolved, ? extends UserActionResult> mapAccess$resolveUserActions = SceneTransitionLayoutImpl.access$resolveUserActions(sceneTransitionLayoutImpl, overlayKey, map, this.$layoutDirection);
        Content.Companion companion = Content.Companion;
        long j = this.$parentZIndex;
        Ref$IntRef ref$IntRef = this.$zIndex;
        int i = ref$IntRef.element + 1;
        ref$IntRef.element = i;
        int size = sceneTransitionLayoutImpl.getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().size();
        companion.getClass();
        long jCalculateGlobalZIndex = Content.Companion.calculateGlobalZIndex(i, size, j);
        OverscrollFactory overscrollFactory2 = overscrollFactory == null ? this.$defaultEffectFactory : overscrollFactory;
        if (overlay == null) {
            Overlay overlay2 = new Overlay(overlayKey, sceneTransitionLayoutImpl, function3, mapAccess$resolveUserActions, ref$IntRef.element, jCalculateGlobalZIndex, alignment, z, overscrollFactory2, z2);
            sceneTransitionLayoutImpl.getOverlays().put(overlayKey, overlay2);
            if (z2) {
                List arrayList = sceneTransitionLayoutImpl.overlaysToAlwaysCompose;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    sceneTransitionLayoutImpl.overlaysToAlwaysCompose = arrayList;
                }
                arrayList.add(overlay2);
                return;
            }
            return;
        }
        if (z2 != overlay.getAlwaysCompose()) {
            Path$$ExternalSyntheticBUOutline0.m$1("overlay.alwaysCompose can not change");
            return;
        }
        overlay.setContent(function3);
        overlay.setZIndex(ref$IntRef.element);
        overlay.setGlobalZIndex(jCalculateGlobalZIndex);
        overlay.setUserActions(mapAccess$resolveUserActions);
        overlay.setAlignment(alignment);
        overlay.setModal(z);
        overlay.maybeUpdateEffects(overscrollFactory2);
    }

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutScope
    public final void scene(SceneKey sceneKey, Map map, OverscrollFactory overscrollFactory, boolean z, Function3 function3) {
        Ref$IntRef ref$IntRef = this.$zIndex;
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.this$0;
        if (this.$overlaysDefined.element) {
            Path$$ExternalSyntheticBUOutline0.m("all scenes must be defined before overlays");
            return;
        }
        this.$scenesToRemove.remove(sceneKey);
        Map<UserAction.Resolved, ? extends UserActionResult> mapAccess$resolveUserActions = SceneTransitionLayoutImpl.access$resolveUserActions(sceneTransitionLayoutImpl, sceneKey, map, this.$layoutDirection);
        Scene scene = (Scene) sceneTransitionLayoutImpl.scenes.get(sceneKey);
        Content.Companion companion = Content.Companion;
        long j = this.$parentZIndex;
        int i = ref$IntRef.element + 1;
        ref$IntRef.element = i;
        int size = sceneTransitionLayoutImpl.getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().size();
        companion.getClass();
        long jCalculateGlobalZIndex = Content.Companion.calculateGlobalZIndex(i, size, j);
        if (overscrollFactory == null) {
            overscrollFactory = this.$defaultEffectFactory;
        }
        OverscrollFactory overscrollFactory2 = overscrollFactory;
        if (scene != null) {
            if (z != scene.getAlwaysCompose()) {
                Path$$ExternalSyntheticBUOutline0.m$1("scene.alwaysCompose can not change");
                return;
            }
            scene.setContent(function3);
            scene.setUserActions(mapAccess$resolveUserActions);
            scene.setZIndex(ref$IntRef.element);
            scene.setGlobalZIndex(jCalculateGlobalZIndex);
            scene.maybeUpdateEffects(overscrollFactory2);
            return;
        }
        Scene scene2 = new Scene(sceneKey, sceneTransitionLayoutImpl, function3, mapAccess$resolveUserActions, ref$IntRef.element, jCalculateGlobalZIndex, overscrollFactory2, z);
        sceneTransitionLayoutImpl.scenes.put(sceneKey, scene2);
        if (z) {
            List arrayList = sceneTransitionLayoutImpl.scenesToAlwaysCompose;
            if (arrayList == null) {
                arrayList = new ArrayList();
                sceneTransitionLayoutImpl.scenesToAlwaysCompose = arrayList;
            }
            arrayList.add(scene2);
        }
    }
}
