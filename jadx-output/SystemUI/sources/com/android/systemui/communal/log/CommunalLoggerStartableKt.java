package com.android.systemui.communal.log;

import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.systemui.communal.shared.model.CommunalScenes;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class CommunalLoggerStartableKt {
    public static final boolean access$isNotOnCommunal(ObservableTransitionState observableTransitionState) {
        return (observableTransitionState instanceof ObservableTransitionState.Idle) && !Intrinsics.areEqual(((ObservableTransitionState.Idle) observableTransitionState).getCurrentScene(), CommunalScenes.Communal);
    }

    public static final boolean access$isOnCommunal(ObservableTransitionState observableTransitionState) {
        return (observableTransitionState instanceof ObservableTransitionState.Idle) && Intrinsics.areEqual(((ObservableTransitionState.Idle) observableTransitionState).getCurrentScene(), CommunalScenes.Communal);
    }

    public static final boolean access$isSwipingFromCommunal(ObservableTransitionState observableTransitionState) {
        if (!(observableTransitionState instanceof ObservableTransitionState.Transition)) {
            return false;
        }
        ObservableTransitionState.Transition transition = (ObservableTransitionState.Transition) observableTransitionState;
        return Intrinsics.areEqual(transition.getFromContent(), CommunalScenes.Communal) && transition.isInitiatedByUserInput;
    }

    public static final boolean access$isSwipingToCommunal(ObservableTransitionState observableTransitionState) {
        if (!(observableTransitionState instanceof ObservableTransitionState.Transition)) {
            return false;
        }
        ObservableTransitionState.Transition transition = (ObservableTransitionState.Transition) observableTransitionState;
        return Intrinsics.areEqual(transition.getToContent(), CommunalScenes.Communal) && transition.isInitiatedByUserInput;
    }
}
