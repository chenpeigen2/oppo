package com.android.systemui.scene.ui.composable;

import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.notifications.ui.composable.Notifications$Elements;
import com.android.systemui.scene.ui.composable.transitions.FromCommunalToSingleShadeTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromDreamToSingleShadeTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromGoneToSingleShadeTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromLockscreenToSingleShadeTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromLockscreenToSplitShadeTransitionKt;
import com.android.systemui.shade.ui.composable.Shade$Elements;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SceneContainerTransitions$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ float f$0;

    public /* synthetic */ SceneContainerTransitions$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj;
                FromLockscreenToSplitShadeTransitionKt.lockscreenToSplitShadeTransition(transitionBuilder, this.f$0, 1.0d);
                TransitionBuilder.sharedElement$default(transitionBuilder, Shade$Elements.INSTANCE.getBackgroundScrim(), false, null, 4);
                break;
            case 1:
                float f = this.f$0;
                SceneContainerTransitions$$ExternalSyntheticLambda7 sceneContainerTransitions$$ExternalSyntheticLambda7 = new SceneContainerTransitions$$ExternalSyntheticLambda7(10);
                sceneContainerTransitions$$ExternalSyntheticLambda7.f$0 = f;
                VarHandle.storeStoreFence();
                ((TransitionBuilder) obj).reversed(sceneContainerTransitions$$ExternalSyntheticLambda7);
                break;
            case 2:
                FromGoneToSingleShadeTransitionKt.goneToSingleShadeTransition((TransitionBuilder) obj, this.f$0, 1.0d);
                break;
            case 3:
                FromDreamToSingleShadeTransitionKt.dreamToSingleShadeTransition((TransitionBuilder) obj, this.f$0, 1.0d);
                break;
            case 4:
                float f2 = this.f$0;
                TransitionBuilder transitionBuilder2 = (TransitionBuilder) obj;
                SceneContainerTransitions$$ExternalSyntheticLambda7 sceneContainerTransitions$$ExternalSyntheticLambda72 = new SceneContainerTransitions$$ExternalSyntheticLambda7(12);
                sceneContainerTransitions$$ExternalSyntheticLambda72.f$0 = f2;
                VarHandle.storeStoreFence();
                transitionBuilder2.reversed(sceneContainerTransitions$$ExternalSyntheticLambda72);
                Notifications$Elements notifications$Elements = Notifications$Elements.INSTANCE;
                TransitionBuilder.sharedElement$default(transitionBuilder2, notifications$Elements.getStackPlaceholder(), false, null, 4);
                TransitionBuilder.sharedElement$default(transitionBuilder2, notifications$Elements.getHeadsUpNotificationPlaceholder(), false, null, 4);
                break;
            case 5:
                float f3 = this.f$0;
                TransitionBuilder transitionBuilder3 = (TransitionBuilder) obj;
                SceneContainerTransitions$$ExternalSyntheticLambda7 sceneContainerTransitions$$ExternalSyntheticLambda73 = new SceneContainerTransitions$$ExternalSyntheticLambda7(11);
                sceneContainerTransitions$$ExternalSyntheticLambda73.f$0 = f3;
                VarHandle.storeStoreFence();
                transitionBuilder3.reversed(sceneContainerTransitions$$ExternalSyntheticLambda73);
                TransitionBuilder.sharedElement$default(transitionBuilder3, Notifications$Elements.INSTANCE.getStackPlaceholder(), false, null, 4);
                break;
            case 6:
                float f4 = this.f$0;
                SceneContainerTransitions$$ExternalSyntheticLambda7 sceneContainerTransitions$$ExternalSyntheticLambda74 = new SceneContainerTransitions$$ExternalSyntheticLambda7(13);
                sceneContainerTransitions$$ExternalSyntheticLambda74.f$0 = f4;
                VarHandle.storeStoreFence();
                ((TransitionBuilder) obj).reversed(sceneContainerTransitions$$ExternalSyntheticLambda74);
                break;
            case 7:
                FromCommunalToSingleShadeTransitionKt.communalToSingleShadeTransition((TransitionBuilder) obj, this.f$0);
                break;
            case 8:
                FromGoneToSingleShadeTransitionKt.goneToSingleShadeTransition((TransitionBuilder) obj, this.f$0, 1.0d);
                break;
            case 9:
                FromGoneToSingleShadeTransitionKt.goneToSingleShadeTransition((TransitionBuilder) obj, this.f$0, 0.9d);
                break;
            case 10:
                FromGoneToSingleShadeTransitionKt.goneToSingleShadeTransition((TransitionBuilder) obj, this.f$0, 1.0d);
                break;
            case 11:
                FromLockscreenToSplitShadeTransitionKt.lockscreenToSplitShadeTransition((TransitionBuilder) obj, this.f$0, 1.0d);
                break;
            case 12:
                FromLockscreenToSingleShadeTransitionKt.lockscreenToSingleShadeTransition((TransitionBuilder) obj, null, this.f$0, 1.0d, false);
                break;
            default:
                FromGoneToSingleShadeTransitionKt.goneToSingleShadeTransition((TransitionBuilder) obj, this.f$0, 1.0d);
                break;
        }
        return Unit.INSTANCE;
    }
}
