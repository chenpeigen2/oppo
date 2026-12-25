package com.android.systemui.headline.ui.compose;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementContentPicker;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionDslKt;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.headline.ui.viewmodel.HeadlineItemKey;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SharedPillElementContentPicker implements ElementContentPicker {
    public static final SharedPillElementContentPicker INSTANCE = new SharedPillElementContentPicker();

    @Override // com.android.compose.animation.scene.ElementContentPicker
    public ContentKey contentDuringTransition(ElementKey elementKey, TransitionState.Transition transition, long j, long j2) {
        SceneKey sceneKeyM5801toSceneKeyimpl = HeadlineItemKey.m5801toSceneKeyimpl(((SharedPillElementIdentity) elementKey.getIdentity()).m5795getItemZHqxNPE());
        return transition.isTransitioningFromOrTo(sceneKeyM5801toSceneKeyimpl) ? sceneKeyM5801toSceneKeyimpl : TransitionDslKt.getDefaultElementContentPicker().contentDuringTransition(elementKey, transition, j, j2);
    }

    @Override // com.android.compose.animation.scene.ElementContentPicker
    public ContentKey pickSingleContentIn(Set<? extends ContentKey> set, TransitionState.Transition transition, ElementKey elementKey) {
        return super.pickSingleContentIn(set, transition, elementKey);
    }
}
