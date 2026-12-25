package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ObservableTransitionStateKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TransitionState.Transition.ReplaceOverlay f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        TransitionState.Transition.ReplaceOverlay replaceOverlay = this.f$0;
        switch (i) {
            case 0:
                return replaceOverlay.getCurrentOverlays();
            case 1:
                return Float.valueOf(replaceOverlay.getProgress());
            case 2:
                return Boolean.valueOf(replaceOverlay.isUserInputOngoing());
            case 3:
                return Float.valueOf(replaceOverlay.getPreviewProgress());
            default:
                return Boolean.valueOf(replaceOverlay.isInPreviewStage());
        }
    }
}
