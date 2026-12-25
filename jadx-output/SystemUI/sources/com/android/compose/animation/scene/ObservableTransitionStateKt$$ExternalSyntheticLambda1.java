package com.android.compose.animation.scene;

import androidx.compose.runtime.SnapshotStateKt;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.content.state.TransitionState;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ObservableTransitionStateKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ObservableTransitionStateKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object replaceOverlay;
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return ((TransitionState.Transition.ChangeScene) obj).getCurrentScene();
            case 1:
                return Boolean.valueOf(((TransitionState.Transition.ChangeScene) obj).isInPreviewStage());
            case 2:
                return Float.valueOf(((TransitionState.Transition.ChangeScene) obj).getProgress());
            case 3:
                return Boolean.valueOf(((TransitionState.Transition.ChangeScene) obj).isUserInputOngoing());
            case 4:
                return Float.valueOf(((TransitionState.Transition.ChangeScene) obj).getPreviewProgress());
            default:
                TransitionState transitionState = ((SceneTransitionLayoutState) obj).getTransitionState();
                if (transitionState instanceof TransitionState.Idle) {
                    TransitionState.Idle idle = (TransitionState.Idle) transitionState;
                    return new ObservableTransitionState.Idle(idle.getCurrentScene(), idle.getCurrentOverlays());
                }
                int i2 = 1;
                int i3 = 4;
                int i4 = 3;
                int i5 = 2;
                int i6 = 0;
                if (transitionState instanceof TransitionState.Transition.ChangeScene) {
                    TransitionState.Transition.ChangeScene changeScene = (TransitionState.Transition.ChangeScene) transitionState;
                    SceneKey fromScene = changeScene.getFromScene();
                    SceneKey toScene = changeScene.getToScene();
                    ObservableTransitionStateKt$$ExternalSyntheticLambda1 observableTransitionStateKt$$ExternalSyntheticLambda1 = new ObservableTransitionStateKt$$ExternalSyntheticLambda1(i6);
                    observableTransitionStateKt$$ExternalSyntheticLambda1.f$0 = changeScene;
                    VarHandle.storeStoreFence();
                    Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda1);
                    Set<OverlayKey> currentOverlays = changeScene.getCurrentOverlays();
                    ObservableTransitionStateKt$$ExternalSyntheticLambda1 observableTransitionStateKt$$ExternalSyntheticLambda12 = new ObservableTransitionStateKt$$ExternalSyntheticLambda1(i5);
                    observableTransitionStateKt$$ExternalSyntheticLambda12.f$0 = changeScene;
                    VarHandle.storeStoreFence();
                    Flow flowSnapshotFlow2 = SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda12);
                    TransitionKey key = changeScene.getKey();
                    boolean zIsInitiatedByUserInput = changeScene.isInitiatedByUserInput();
                    ObservableTransitionStateKt$$ExternalSyntheticLambda1 observableTransitionStateKt$$ExternalSyntheticLambda13 = new ObservableTransitionStateKt$$ExternalSyntheticLambda1(i4);
                    observableTransitionStateKt$$ExternalSyntheticLambda13.f$0 = changeScene;
                    VarHandle.storeStoreFence();
                    Flow flowSnapshotFlow3 = SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda13);
                    ObservableTransitionStateKt$$ExternalSyntheticLambda1 observableTransitionStateKt$$ExternalSyntheticLambda14 = new ObservableTransitionStateKt$$ExternalSyntheticLambda1(i3);
                    observableTransitionStateKt$$ExternalSyntheticLambda14.f$0 = changeScene;
                    VarHandle.storeStoreFence();
                    Flow flowSnapshotFlow4 = SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda14);
                    ObservableTransitionStateKt$$ExternalSyntheticLambda1 observableTransitionStateKt$$ExternalSyntheticLambda15 = new ObservableTransitionStateKt$$ExternalSyntheticLambda1(i2);
                    observableTransitionStateKt$$ExternalSyntheticLambda15.f$0 = changeScene;
                    VarHandle.storeStoreFence();
                    replaceOverlay = new ObservableTransitionState.Transition.ChangeScene(fromScene, toScene, flowSnapshotFlow, currentOverlays, flowSnapshotFlow2, zIsInitiatedByUserInput, flowSnapshotFlow3, flowSnapshotFlow4, SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda15), key);
                } else {
                    replaceOverlay = null;
                    if (transitionState instanceof TransitionState.Transition.ShowOrHideOverlay) {
                        TransitionState.Transition.ShowOrHideOverlay showOrHideOverlay = (TransitionState.Transition.ShowOrHideOverlay) transitionState;
                        if (Intrinsics.areEqual(showOrHideOverlay.getFromOrToScene(), showOrHideOverlay.getCurrentScene())) {
                            OverlayKey overlay = showOrHideOverlay.getOverlay();
                            ContentKey fromContent = showOrHideOverlay.getFromContent();
                            ContentKey toContent = showOrHideOverlay.getToContent();
                            SceneKey currentScene = showOrHideOverlay.getCurrentScene();
                            ObservableTransitionStateKt$$ExternalSyntheticLambda11 observableTransitionStateKt$$ExternalSyntheticLambda11 = new ObservableTransitionStateKt$$ExternalSyntheticLambda11(0);
                            observableTransitionStateKt$$ExternalSyntheticLambda11.f$0 = showOrHideOverlay;
                            VarHandle.storeStoreFence();
                            Flow flowSnapshotFlow5 = SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda11);
                            ObservableTransitionStateKt$$ExternalSyntheticLambda11 observableTransitionStateKt$$ExternalSyntheticLambda112 = new ObservableTransitionStateKt$$ExternalSyntheticLambda11(1);
                            observableTransitionStateKt$$ExternalSyntheticLambda112.f$0 = showOrHideOverlay;
                            VarHandle.storeStoreFence();
                            Flow flowSnapshotFlow6 = SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda112);
                            TransitionKey key2 = showOrHideOverlay.getKey();
                            boolean zIsInitiatedByUserInput2 = showOrHideOverlay.isInitiatedByUserInput();
                            ObservableTransitionStateKt$$ExternalSyntheticLambda11 observableTransitionStateKt$$ExternalSyntheticLambda113 = new ObservableTransitionStateKt$$ExternalSyntheticLambda11(2);
                            observableTransitionStateKt$$ExternalSyntheticLambda113.f$0 = showOrHideOverlay;
                            VarHandle.storeStoreFence();
                            Flow flowSnapshotFlow7 = SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda113);
                            ObservableTransitionStateKt$$ExternalSyntheticLambda11 observableTransitionStateKt$$ExternalSyntheticLambda114 = new ObservableTransitionStateKt$$ExternalSyntheticLambda11(3);
                            observableTransitionStateKt$$ExternalSyntheticLambda114.f$0 = showOrHideOverlay;
                            VarHandle.storeStoreFence();
                            Flow flowSnapshotFlow8 = SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda114);
                            ObservableTransitionStateKt$$ExternalSyntheticLambda11 observableTransitionStateKt$$ExternalSyntheticLambda115 = new ObservableTransitionStateKt$$ExternalSyntheticLambda11(4);
                            observableTransitionStateKt$$ExternalSyntheticLambda115.f$0 = showOrHideOverlay;
                            VarHandle.storeStoreFence();
                            return new ObservableTransitionState.Transition.ShowOrHideOverlay(overlay, fromContent, toContent, currentScene, flowSnapshotFlow5, flowSnapshotFlow6, zIsInitiatedByUserInput2, flowSnapshotFlow7, flowSnapshotFlow8, SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda115), key2);
                        }
                        Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                    } else if (transitionState instanceof TransitionState.Transition.ReplaceOverlay) {
                        TransitionState.Transition.ReplaceOverlay replaceOverlay2 = (TransitionState.Transition.ReplaceOverlay) transitionState;
                        OverlayKey fromOverlay = replaceOverlay2.getFromOverlay();
                        OverlayKey toOverlay = replaceOverlay2.getToOverlay();
                        SceneKey currentScene2 = replaceOverlay2.getCurrentScene();
                        ObservableTransitionStateKt$$ExternalSyntheticLambda2 observableTransitionStateKt$$ExternalSyntheticLambda2 = new ObservableTransitionStateKt$$ExternalSyntheticLambda2(0);
                        observableTransitionStateKt$$ExternalSyntheticLambda2.f$0 = replaceOverlay2;
                        VarHandle.storeStoreFence();
                        Flow flowSnapshotFlow9 = SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda2);
                        ObservableTransitionStateKt$$ExternalSyntheticLambda2 observableTransitionStateKt$$ExternalSyntheticLambda22 = new ObservableTransitionStateKt$$ExternalSyntheticLambda2(1);
                        observableTransitionStateKt$$ExternalSyntheticLambda22.f$0 = replaceOverlay2;
                        VarHandle.storeStoreFence();
                        Flow flowSnapshotFlow10 = SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda22);
                        TransitionKey key3 = replaceOverlay2.getKey();
                        boolean zIsInitiatedByUserInput3 = replaceOverlay2.isInitiatedByUserInput();
                        ObservableTransitionStateKt$$ExternalSyntheticLambda2 observableTransitionStateKt$$ExternalSyntheticLambda23 = new ObservableTransitionStateKt$$ExternalSyntheticLambda2(2);
                        observableTransitionStateKt$$ExternalSyntheticLambda23.f$0 = replaceOverlay2;
                        VarHandle.storeStoreFence();
                        Flow flowSnapshotFlow11 = SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda23);
                        ObservableTransitionStateKt$$ExternalSyntheticLambda2 observableTransitionStateKt$$ExternalSyntheticLambda24 = new ObservableTransitionStateKt$$ExternalSyntheticLambda2(3);
                        observableTransitionStateKt$$ExternalSyntheticLambda24.f$0 = replaceOverlay2;
                        VarHandle.storeStoreFence();
                        Flow flowSnapshotFlow12 = SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda24);
                        ObservableTransitionStateKt$$ExternalSyntheticLambda2 observableTransitionStateKt$$ExternalSyntheticLambda25 = new ObservableTransitionStateKt$$ExternalSyntheticLambda2(4);
                        observableTransitionStateKt$$ExternalSyntheticLambda25.f$0 = replaceOverlay2;
                        VarHandle.storeStoreFence();
                        replaceOverlay = new ObservableTransitionState.Transition.ReplaceOverlay(fromOverlay, toOverlay, currentScene2, flowSnapshotFlow9, flowSnapshotFlow10, zIsInitiatedByUserInput3, flowSnapshotFlow11, flowSnapshotFlow12, SnapshotStateKt.snapshotFlow(observableTransitionStateKt$$ExternalSyntheticLambda25), key3);
                    } else {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    }
                }
                return replaceOverlay;
        }
    }
}
