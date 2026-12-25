package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface StaticElementContentPicker extends ElementContentPicker {
    @Override // com.android.compose.animation.scene.ElementContentPicker
    /* synthetic */ ContentKey contentDuringTransition(ElementKey elementKey, TransitionState.Transition transition, long j, long j2);

    Set<ContentKey> getContents();

    @Override // com.android.compose.animation.scene.ElementContentPicker
    /* bridge */ /* synthetic */ default ContentKey pickSingleContentIn(Set set, TransitionState.Transition transition, ElementKey elementKey) {
        return super.pickSingleContentIn(set, transition, elementKey);
    }
}
