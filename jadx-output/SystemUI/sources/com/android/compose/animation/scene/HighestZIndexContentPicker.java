package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HighestZIndexContentPicker implements ElementContentPicker {
    public static final HighestZIndexContentPicker INSTANCE = new HighestZIndexContentPicker();

    @Override // com.android.compose.animation.scene.ElementContentPicker
    public ContentKey contentDuringTransition(ElementKey elementKey, TransitionState.Transition transition, long j, long j2) {
        return j > j2 ? transition.getFromContent() : transition.getToContent();
    }

    @Override // com.android.compose.animation.scene.ElementContentPicker
    public /* bridge */ /* synthetic */ ContentKey pickSingleContentIn(Set set, TransitionState.Transition transition, ElementKey elementKey) {
        return super.pickSingleContentIn(set, transition, elementKey);
    }
}
