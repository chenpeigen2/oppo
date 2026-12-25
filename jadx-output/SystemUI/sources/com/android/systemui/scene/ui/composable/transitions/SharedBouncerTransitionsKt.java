package com.android.systemui.scene.ui.composable.transitions;

import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.SceneTransitionsBuilderImpl;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.ui.composable.SceneContainerTransitions;
import com.android.systemui.scene.ui.viewmodel.ToBouncerTransitionViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SharedBouncerTransitionsKt {
    public static final void sharedBouncerTransitions(SceneTransitionsBuilder sceneTransitionsBuilder, ToBouncerTransitionViewModel toBouncerTransitionViewModel) {
        OverlayKey overlayKey = Overlays.Bouncer;
        SharedBouncerTransitionsKt$$ExternalSyntheticLambda0 sharedBouncerTransitionsKt$$ExternalSyntheticLambda0 = new SharedBouncerTransitionsKt$$ExternalSyntheticLambda0();
        sharedBouncerTransitionsKt$$ExternalSyntheticLambda0.f$0 = toBouncerTransitionViewModel;
        VarHandle.storeStoreFence();
        ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).to(overlayKey, (62 & 2) != 0 ? null : null, (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, sharedBouncerTransitionsKt$$ExternalSyntheticLambda0);
        final int i = 0;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, overlayKey, null, null, null, null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.SharedBouncerTransitionsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj;
                switch (i) {
                    case 0:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 1:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 126);
        TransitionKey predictiveBack = TransitionKey.Companion.getPredictiveBack();
        final int i2 = 1;
        Function1 function1 = new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.SharedBouncerTransitionsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj;
                switch (i2) {
                    case 0:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 1:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                }
                return Unit.INSTANCE;
            }
        };
        final int i3 = 2;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, overlayKey, null, predictiveBack, null, null, function1, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.SharedBouncerTransitionsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj;
                switch (i3) {
                    case 0:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 1:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 90);
    }
}
