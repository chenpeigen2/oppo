package com.android.systemui.scene.ui.composable;

import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.reveal.ContainerRevealHaptics;
import com.android.mechanics.behavior.VerticalExpandContainerSpec;
import com.android.systemui.scene.ui.composable.transitions.FromDreamToNotificationShadeTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromDreamToQuickSettingsShadeTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromLockscreenToNotificationsShadeTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromLockscreenToQuickSettingsOverlayTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.ToNotificationsShadeTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.ToQuickSettingsShadeTransitionKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SceneContainerTransitions$$ExternalSyntheticLambda37 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VerticalExpandContainerSpec f$0;
    public /* synthetic */ ContainerRevealHaptics f$1;

    public /* synthetic */ SceneContainerTransitions$$ExternalSyntheticLambda37(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                FromDreamToNotificationShadeTransitionKt.dreamToNotificationsShadeTransition((TransitionBuilder) obj, 1.0d, this.f$0, this.f$1);
                break;
            case 1:
                FromDreamToQuickSettingsShadeTransitionKt.dreamToQuickSettingsShadeTransition((TransitionBuilder) obj, 1.0d, this.f$0, this.f$1);
                break;
            case 2:
                VerticalExpandContainerSpec verticalExpandContainerSpec = this.f$0;
                ContainerRevealHaptics containerRevealHaptics = this.f$1;
                SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda37 = new SceneContainerTransitions$$ExternalSyntheticLambda37(22);
                sceneContainerTransitions$$ExternalSyntheticLambda37.f$0 = verticalExpandContainerSpec;
                sceneContainerTransitions$$ExternalSyntheticLambda37.f$1 = containerRevealHaptics;
                VarHandle.storeStoreFence();
                ((TransitionBuilder) obj).reversed(sceneContainerTransitions$$ExternalSyntheticLambda37);
                break;
            case 3:
                VerticalExpandContainerSpec verticalExpandContainerSpec2 = this.f$0;
                ContainerRevealHaptics containerRevealHaptics2 = this.f$1;
                SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda372 = new SceneContainerTransitions$$ExternalSyntheticLambda37(23);
                sceneContainerTransitions$$ExternalSyntheticLambda372.f$0 = verticalExpandContainerSpec2;
                sceneContainerTransitions$$ExternalSyntheticLambda372.f$1 = containerRevealHaptics2;
                VarHandle.storeStoreFence();
                ((TransitionBuilder) obj).reversed(sceneContainerTransitions$$ExternalSyntheticLambda372);
                break;
            case 4:
                ToNotificationsShadeTransitionKt.toNotificationsShadeTransition((TransitionBuilder) obj, 1.0d, true, this.f$0, this.f$1);
                break;
            case 5:
                VerticalExpandContainerSpec verticalExpandContainerSpec3 = this.f$0;
                ContainerRevealHaptics containerRevealHaptics3 = this.f$1;
                SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda373 = new SceneContainerTransitions$$ExternalSyntheticLambda37(26);
                sceneContainerTransitions$$ExternalSyntheticLambda373.f$0 = verticalExpandContainerSpec3;
                sceneContainerTransitions$$ExternalSyntheticLambda373.f$1 = containerRevealHaptics3;
                VarHandle.storeStoreFence();
                ((TransitionBuilder) obj).reversed(sceneContainerTransitions$$ExternalSyntheticLambda373);
                break;
            case 6:
                ToNotificationsShadeTransitionKt.toNotificationsShadeTransition((TransitionBuilder) obj, 1.0d, false, this.f$0, this.f$1);
                break;
            case 7:
                ToQuickSettingsShadeTransitionKt.toQuickSettingsShadeTransition((TransitionBuilder) obj, 1.0d, this.f$0, this.f$1);
                break;
            case 8:
                VerticalExpandContainerSpec verticalExpandContainerSpec4 = this.f$0;
                ContainerRevealHaptics containerRevealHaptics4 = this.f$1;
                SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda374 = new SceneContainerTransitions$$ExternalSyntheticLambda37(19);
                sceneContainerTransitions$$ExternalSyntheticLambda374.f$0 = verticalExpandContainerSpec4;
                sceneContainerTransitions$$ExternalSyntheticLambda374.f$1 = containerRevealHaptics4;
                VarHandle.storeStoreFence();
                ((TransitionBuilder) obj).reversed(sceneContainerTransitions$$ExternalSyntheticLambda374);
                break;
            case 9:
                ToNotificationsShadeTransitionKt.toNotificationsShadeTransition((TransitionBuilder) obj, 0.9d, false, this.f$0, this.f$1);
                break;
            case 10:
                ToQuickSettingsShadeTransitionKt.toQuickSettingsShadeTransition((TransitionBuilder) obj, 0.9d, this.f$0, this.f$1);
                break;
            case 11:
                FromLockscreenToNotificationsShadeTransitionKt.lockscreenToNotificationsShadeTransition((TransitionBuilder) obj, 1.0d, true, this.f$0, this.f$1);
                break;
            case 12:
                FromLockscreenToNotificationsShadeTransitionKt.lockscreenToNotificationsShadeTransition((TransitionBuilder) obj, 0.9d, true, this.f$0, this.f$1);
                break;
            case 13:
                FromLockscreenToQuickSettingsOverlayTransitionKt.lockscreenToQuickSettingsOverlayTransition((TransitionBuilder) obj, 1.0d, this.f$0, this.f$1);
                break;
            case 14:
                FromLockscreenToQuickSettingsOverlayTransitionKt.lockscreenToQuickSettingsOverlayTransition((TransitionBuilder) obj, 0.9d, this.f$0, this.f$1);
                break;
            case 15:
                VerticalExpandContainerSpec verticalExpandContainerSpec5 = this.f$0;
                ContainerRevealHaptics containerRevealHaptics5 = this.f$1;
                SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda375 = new SceneContainerTransitions$$ExternalSyntheticLambda37(25);
                sceneContainerTransitions$$ExternalSyntheticLambda375.f$0 = verticalExpandContainerSpec5;
                sceneContainerTransitions$$ExternalSyntheticLambda375.f$1 = containerRevealHaptics5;
                VarHandle.storeStoreFence();
                ((TransitionBuilder) obj).reversed(sceneContainerTransitions$$ExternalSyntheticLambda375);
                break;
            case 16:
                VerticalExpandContainerSpec verticalExpandContainerSpec6 = this.f$0;
                ContainerRevealHaptics containerRevealHaptics6 = this.f$1;
                SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda376 = new SceneContainerTransitions$$ExternalSyntheticLambda37(21);
                sceneContainerTransitions$$ExternalSyntheticLambda376.f$0 = verticalExpandContainerSpec6;
                sceneContainerTransitions$$ExternalSyntheticLambda376.f$1 = containerRevealHaptics6;
                VarHandle.storeStoreFence();
                ((TransitionBuilder) obj).reversed(sceneContainerTransitions$$ExternalSyntheticLambda376);
                break;
            case 17:
                VerticalExpandContainerSpec verticalExpandContainerSpec7 = this.f$0;
                ContainerRevealHaptics containerRevealHaptics7 = this.f$1;
                SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda377 = new SceneContainerTransitions$$ExternalSyntheticLambda37(20);
                sceneContainerTransitions$$ExternalSyntheticLambda377.f$0 = verticalExpandContainerSpec7;
                sceneContainerTransitions$$ExternalSyntheticLambda377.f$1 = containerRevealHaptics7;
                VarHandle.storeStoreFence();
                ((TransitionBuilder) obj).reversed(sceneContainerTransitions$$ExternalSyntheticLambda377);
                break;
            case 18:
                VerticalExpandContainerSpec verticalExpandContainerSpec8 = this.f$0;
                ContainerRevealHaptics containerRevealHaptics8 = this.f$1;
                SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda378 = new SceneContainerTransitions$$ExternalSyntheticLambda37(24);
                sceneContainerTransitions$$ExternalSyntheticLambda378.f$0 = verticalExpandContainerSpec8;
                sceneContainerTransitions$$ExternalSyntheticLambda378.f$1 = containerRevealHaptics8;
                VarHandle.storeStoreFence();
                ((TransitionBuilder) obj).reversed(sceneContainerTransitions$$ExternalSyntheticLambda378);
                break;
            case 19:
                ToQuickSettingsShadeTransitionKt.toQuickSettingsShadeTransition((TransitionBuilder) obj, 1.0d, this.f$0, this.f$1);
                break;
            case 20:
                FromLockscreenToQuickSettingsOverlayTransitionKt.lockscreenToQuickSettingsOverlayTransition((TransitionBuilder) obj, 1.0d, this.f$0, this.f$1);
                break;
            case 21:
                FromLockscreenToNotificationsShadeTransitionKt.lockscreenToNotificationsShadeTransition((TransitionBuilder) obj, 0.9d, false, this.f$0, this.f$1);
                break;
            case 22:
                FromDreamToNotificationShadeTransitionKt.dreamToNotificationsShadeTransition((TransitionBuilder) obj, 1.0d, this.f$0, this.f$1);
                break;
            case 23:
                FromDreamToQuickSettingsShadeTransitionKt.dreamToQuickSettingsShadeTransition((TransitionBuilder) obj, 1.0d, this.f$0, this.f$1);
                break;
            case 24:
                FromLockscreenToQuickSettingsOverlayTransitionKt.lockscreenToQuickSettingsOverlayTransition((TransitionBuilder) obj, 0.9d, this.f$0, this.f$1);
                break;
            case 25:
                FromLockscreenToNotificationsShadeTransitionKt.lockscreenToNotificationsShadeTransition((TransitionBuilder) obj, 1.0d, false, this.f$0, this.f$1);
                break;
            default:
                ToNotificationsShadeTransitionKt.toNotificationsShadeTransition((TransitionBuilder) obj, 1.0d, false, this.f$0, this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
