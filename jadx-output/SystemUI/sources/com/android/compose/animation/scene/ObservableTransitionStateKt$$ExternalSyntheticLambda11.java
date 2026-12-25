package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ObservableTransitionStateKt$$ExternalSyntheticLambda11 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TransitionState.Transition.ShowOrHideOverlay f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        TransitionState.Transition.ShowOrHideOverlay showOrHideOverlay = this.f$0;
        switch (i) {
            case 0:
                return showOrHideOverlay.getCurrentOverlays();
            case 1:
                return Float.valueOf(showOrHideOverlay.getProgress());
            case 2:
                return Boolean.valueOf(showOrHideOverlay.isUserInputOngoing());
            case 3:
                return Float.valueOf(showOrHideOverlay.getPreviewProgress());
            default:
                return Boolean.valueOf(showOrHideOverlay.isInPreviewStage());
        }
    }
}
