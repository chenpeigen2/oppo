package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ElementContentPicker {
    ContentKey contentDuringTransition(ElementKey elementKey, TransitionState.Transition transition, long j, long j2);

    default ContentKey pickSingleContentIn(Set<? extends ContentKey> set, TransitionState.Transition transition, ElementKey elementKey) {
        ContentKey fromContent = transition.getFromContent();
        ContentKey toContent = transition.getToContent();
        boolean zContains = set.contains(fromContent);
        boolean zContains2 = set.contains(toContent);
        if (zContains && zContains2) {
            ElementKt$$ExternalSyntheticBUOutline0.m("Element ", elementKey, " can be in both ", fromContent, " and ", toContent, ". You should add a special case for this transition before calling pickSingleSceneIn().");
            return null;
        }
        if (zContains || zContains2) {
            return zContains ? fromContent : toContent;
        }
        ElementKt$$ExternalSyntheticBUOutline0.m("Element ", elementKey, " can be neither in ", fromContent, " and ", toContent, ". This either means that you should add one of them in the scenes set passed to pickSingleSceneIn(), or there is an internal error and this element was composed when it shouldn't be.");
        return null;
    }
}
