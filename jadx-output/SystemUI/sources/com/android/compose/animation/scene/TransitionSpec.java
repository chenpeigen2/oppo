package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface TransitionSpec {
    static /* synthetic */ void getCuj$annotations() {
    }

    Integer getCuj();

    String getCujTag();

    ContentKey getFrom();

    TransitionKey getKey();

    ContentKey getTo();

    TransformationSpec previewTransformationSpec(TransitionState.Transition transition);

    TransitionSpec reversed();

    TransformationSpec transformationSpec(TransitionState.Transition transition);
}
