package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class HeadsUpContentPicker implements ElementContentPicker {
    private final ContentKey sceneWithShadeCollapsed;
    private final ContentKey sceneWithShadeExpanded;

    public HeadsUpContentPicker(ContentKey contentKey, ContentKey contentKey2) {
        this.sceneWithShadeCollapsed = contentKey;
        this.sceneWithShadeExpanded = contentKey2;
    }

    @Override // com.android.compose.animation.scene.ElementContentPicker
    public ContentKey contentDuringTransition(ElementKey elementKey, TransitionState.Transition transition, long j, long j2) {
        ContentKey fromContent = transition.getFromContent();
        ContentKey toContent = transition.getToContent();
        return (!(Intrinsics.areEqual(fromContent, this.sceneWithShadeCollapsed) && Intrinsics.areEqual(toContent, this.sceneWithShadeExpanded)) && j < j2) ? fromContent : toContent;
    }

    @Override // com.android.compose.animation.scene.ElementContentPicker
    public /* bridge */ /* synthetic */ ContentKey pickSingleContentIn(Set set, TransitionState.Transition transition, ElementKey elementKey) {
        return super.pickSingleContentIn(set, transition, elementKey);
    }
}
