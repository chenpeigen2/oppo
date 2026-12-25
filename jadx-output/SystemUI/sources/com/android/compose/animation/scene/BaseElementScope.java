package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.compose.animation.scene.content.Content;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BaseElementScope implements ElementScope {
    private final ElementKey element;
    private final SceneTransitionLayoutImpl layoutImpl;
    private final Content sceneOrOverlay;

    public BaseElementScope(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, ElementKey elementKey, Content content) {
        this.layoutImpl = sceneTransitionLayoutImpl;
        this.element = elementKey;
        this.sceneOrOverlay = content;
    }

    @Override // com.android.compose.animation.scene.ElementScope
    public <T> AnimatedState animateElementValueAsState(T t, ValueKey valueKey, SharedValueType sharedValueType, boolean z, Composer composer, int i) {
        composer.startReplaceGroup(-1918090078);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1918090078, i, -1, "com.android.compose.animation.scene.BaseElementScope.animateElementValueAsState (MovableElement.kt:104)");
        }
        int i2 = i << 9;
        AnimatedState animatedStateAnimateSharedValueAsState = AnimateSharedAsStateKt.animateSharedValueAsState(this.layoutImpl, this.sceneOrOverlay.getKey(), this.element, valueKey, t, sharedValueType, z, composer, ((i << 6) & 7168) | ((i & 8) << 12) | ((i << 12) & 57344) | (458752 & i2) | (i2 & 3670016));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return animatedStateAnimateSharedValueAsState;
    }
}
