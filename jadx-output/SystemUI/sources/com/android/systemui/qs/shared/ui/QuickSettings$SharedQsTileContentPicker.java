package com.android.systemui.qs.shared.ui;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementContentPicker;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.HighestZIndexContentPicker;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.scene.shared.model.Scenes;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickSettings$SharedQsTileContentPicker implements ElementContentPicker {
    public static final QuickSettings$SharedQsTileContentPicker INSTANCE = new QuickSettings$SharedQsTileContentPicker();

    @Override // com.android.compose.animation.scene.ElementContentPicker
    public ContentKey contentDuringTransition(ElementKey elementKey, TransitionState.Transition transition, long j, long j2) {
        SceneKey sceneKey = Scenes.Shade;
        SceneKey sceneKey2 = Scenes.QuickSettings;
        return ((!transition.isTransitioning(sceneKey, sceneKey2) || transition.getProgress() <= 0.95f) && (!transition.isTransitioning(sceneKey2, sceneKey) || transition.getProgress() >= 0.05f)) ? HighestZIndexContentPicker.INSTANCE.contentDuringTransition(elementKey, transition, j, j2) : sceneKey2;
    }

    @Override // com.android.compose.animation.scene.ElementContentPicker
    public /* bridge */ /* synthetic */ ContentKey pickSingleContentIn(Set set, TransitionState.Transition transition, ElementKey elementKey) {
        return super.pickSingleContentIn(set, transition, elementKey);
    }
}
