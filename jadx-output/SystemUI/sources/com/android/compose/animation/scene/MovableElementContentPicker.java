package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.Set;
import kotlinx.coroutines.sync.MutexImpl$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MovableElementContentPicker implements StaticElementContentPicker {
    private final Set<ContentKey> contents;

    /* JADX WARN: Multi-variable type inference failed */
    public MovableElementContentPicker(Set<? extends ContentKey> set) {
        this.contents = set;
    }

    @Override // com.android.compose.animation.scene.StaticElementContentPicker, com.android.compose.animation.scene.ElementContentPicker
    public ContentKey contentDuringTransition(ElementKey elementKey, TransitionState.Transition transition, long j, long j2) {
        if (getContents().contains(transition.getToContent())) {
            return transition.getToContent();
        }
        if (getContents().contains(transition.getFromContent())) {
            return transition.getFromContent();
        }
        MutexImpl$$ExternalSyntheticBUOutline0.m("Neither ", transition.getFromContent(), " nor ", transition.getToContent(), " are in contents. This transition should not have been used for this element.");
        return null;
    }

    @Override // com.android.compose.animation.scene.StaticElementContentPicker
    public Set<ContentKey> getContents() {
        return this.contents;
    }

    @Override // com.android.compose.animation.scene.StaticElementContentPicker, com.android.compose.animation.scene.ElementContentPicker
    public /* bridge */ /* synthetic */ ContentKey pickSingleContentIn(Set set, TransitionState.Transition transition, ElementKey elementKey) {
        return super.pickSingleContentIn(set, transition, elementKey);
    }
}
