package com.android.systemui.scene.domain.resolver;

import com.android.compose.animation.scene.SceneKey;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface SceneResolver {
    StateFlow getResolvedScene();

    SceneKey getTargetFamily();
}
