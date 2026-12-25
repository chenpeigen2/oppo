package com.android.systemui.scene.ui.composable;

import android.content.res.Resources;
import com.android.compose.animation.scene.DefaultInterruptionHandler;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.SceneTransitionsBuilderImpl;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.TransitionKey;
import com.android.compose.animation.scene.reveal.ContainerRevealHaptics;
import com.android.mechanics.behavior.VerticalExpandContainerSpec;
import com.android.systemui.R;
import com.android.systemui.keyguard.shared.model.KeyguardTransitionKeys;
import com.android.systemui.qs.panels.ui.viewmodel.AnimateQsTilesViewModel;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.shared.model.TransitionKeys;
import com.android.systemui.scene.ui.composable.transitions.FromBouncerToGoneTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromBouncerToLockscreenTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromBouncerTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromCommunalToGoneTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromCommunalToQuickSettingsTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromCommunalToSplitShadeTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromDreamToCommunalTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromDreamToGoneTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromDreamToQuickSettingsTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromDreamToSplitShadeTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromGoneToLockscreenTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromLockscreenToCommunalTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromLockscreenToDreamTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromLockscreenToGoneTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromQuickSettingsToAlwaysOnDisplayTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromShadeToAlwaysOnDisplayTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.SharedBouncerTransitionsKt;
import com.android.systemui.scene.ui.composable.transitions.ToQuickActionsTransitionKt;
import com.android.systemui.scene.ui.viewmodel.ToBouncerTransitionViewModel;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SceneContainerTransitions$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Resources f$0;
    public /* synthetic */ ToBouncerTransitionViewModel f$1;
    public /* synthetic */ AnimateQsTilesViewModel f$2;
    public /* synthetic */ VerticalExpandContainerSpec f$3;
    public /* synthetic */ ContainerRevealHaptics f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Resources.NotFoundException {
        Resources resources = this.f$0;
        ToBouncerTransitionViewModel toBouncerTransitionViewModel = this.f$1;
        AnimateQsTilesViewModel animateQsTilesViewModel = this.f$2;
        VerticalExpandContainerSpec verticalExpandContainerSpec = this.f$3;
        ContainerRevealHaptics containerRevealHaptics = this.f$4;
        SceneTransitionsBuilderImpl sceneTransitionsBuilderImpl = (SceneTransitionsBuilderImpl) ((SceneTransitionsBuilder) obj);
        sceneTransitionsBuilderImpl.setInterruptionHandler(DefaultInterruptionHandler.INSTANCE);
        float dimension = resources.getDimension(R.dimen.lockscreen_shade_full_transition_distance);
        float dimension2 = resources.getDimension(R.dimen.notification_panel_margin_horizontal);
        SceneKey sceneKey = Scenes.Dream;
        SceneKey sceneKey2 = Scenes.Communal;
        final int i = 0;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey, sceneKey2, null, null, null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 124);
        SceneKey sceneKey3 = Scenes.Gone;
        final int i2 = 3;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey, sceneKey3, null, null, null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i2) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 124);
        SceneKey sceneKey4 = Scenes.Shade;
        SceneContainerTransitions$$ExternalSyntheticLambda7 sceneContainerTransitions$$ExternalSyntheticLambda7 = new SceneContainerTransitions$$ExternalSyntheticLambda7(3);
        sceneContainerTransitions$$ExternalSyntheticLambda7.f$0 = dimension2;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey, sceneKey4, null, 0, SceneContainerTransitions.TAG_EXPAND, null, sceneContainerTransitions$$ExternalSyntheticLambda7, 100);
        TransitionKeys transitionKeys = TransitionKeys.INSTANCE;
        final int i3 = 17;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey, sceneKey4, transitionKeys.getToSplitShade(), 0, SceneContainerTransitions.TAG_EXPAND, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i3) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 96);
        SceneKey sceneKey5 = Scenes.QuickSettings;
        final int i4 = 23;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey, sceneKey5, null, 5, SceneContainerTransitions.TAG_EXPAND, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i4) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 100);
        SceneContainerTransitions$$ExternalSyntheticLambda7 sceneContainerTransitions$$ExternalSyntheticLambda72 = new SceneContainerTransitions$$ExternalSyntheticLambda7(8);
        sceneContainerTransitions$$ExternalSyntheticLambda72.f$0 = dimension2;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey3, sceneKey4, null, 0, SceneContainerTransitions.TAG_EXPAND, null, sceneContainerTransitions$$ExternalSyntheticLambda72, 100);
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey3, sceneKey4, transitionKeys.getToSplitShade(), 0, SceneContainerTransitions.TAG_EXPAND, null, new SceneContainerTransitions$$ExternalSyntheticLambda5(2), 96);
        TransitionKey slightlyFasterShadeTransition = transitionKeys.getSlightlyFasterShadeTransition();
        SceneContainerTransitions$$ExternalSyntheticLambda7 sceneContainerTransitions$$ExternalSyntheticLambda73 = new SceneContainerTransitions$$ExternalSyntheticLambda7(9);
        sceneContainerTransitions$$ExternalSyntheticLambda73.f$0 = dimension2;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey3, sceneKey4, slightlyFasterShadeTransition, 0, SceneContainerTransitions.TAG_EXPAND, null, sceneContainerTransitions$$ExternalSyntheticLambda73, 96);
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey3, sceneKey5, null, 5, SceneContainerTransitions.TAG_EXPAND, null, new SceneContainerTransitions$$ExternalSyntheticLambda5(3), 100);
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey3, sceneKey5, transitionKeys.getSlightlyFasterShadeTransition(), 5, SceneContainerTransitions.TAG_EXPAND, null, new SceneContainerTransitions$$ExternalSyntheticLambda5(4), 96);
        SceneKey sceneKey6 = Scenes.Lockscreen;
        final int i5 = 12;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey6, sceneKey2, null, null, null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i5) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 124);
        final int i6 = 19;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey6, sceneKey2, transitionKeys.getSystemCommunalTransition(), null, null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i6) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 120);
        final int i7 = 27;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey6, sceneKey, null, null, null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i7) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 124);
        SceneKey sceneKey7 = Scenes.Occluded;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey6, sceneKey7, null, null, null, null, new SceneContainerTransitions$$ExternalSyntheticLambda5(0), 124);
        SceneContainerTransitions$$ExternalSyntheticLambda6 sceneContainerTransitions$$ExternalSyntheticLambda6 = new SceneContainerTransitions$$ExternalSyntheticLambda6(0);
        sceneContainerTransitions$$ExternalSyntheticLambda6.f$0 = dimension;
        sceneContainerTransitions$$ExternalSyntheticLambda6.f$1 = dimension2;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey6, sceneKey4, null, 0, SceneContainerTransitions.TAG_EXPAND, null, sceneContainerTransitions$$ExternalSyntheticLambda6, 100);
        TransitionKey toSplitShade = transitionKeys.getToSplitShade();
        SceneContainerTransitions$$ExternalSyntheticLambda7 sceneContainerTransitions$$ExternalSyntheticLambda74 = new SceneContainerTransitions$$ExternalSyntheticLambda7(0);
        sceneContainerTransitions$$ExternalSyntheticLambda74.f$0 = dimension;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey6, sceneKey4, toSplitShade, 0, SceneContainerTransitions.TAG_EXPAND, null, sceneContainerTransitions$$ExternalSyntheticLambda74, 96);
        TransitionKey slightlyFasterShadeTransition2 = transitionKeys.getSlightlyFasterShadeTransition();
        final int i8 = 1;
        SceneContainerTransitions$$ExternalSyntheticLambda6 sceneContainerTransitions$$ExternalSyntheticLambda62 = new SceneContainerTransitions$$ExternalSyntheticLambda6(1);
        sceneContainerTransitions$$ExternalSyntheticLambda62.f$0 = dimension;
        sceneContainerTransitions$$ExternalSyntheticLambda62.f$1 = dimension2;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey6, sceneKey4, slightlyFasterShadeTransition2, 0, SceneContainerTransitions.TAG_EXPAND, null, sceneContainerTransitions$$ExternalSyntheticLambda62, 96);
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey6, sceneKey5, null, 5, SceneContainerTransitions.TAG_EXPAND, null, new SceneContainerTransitions$$ExternalSyntheticLambda5(10), 100);
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey6, sceneKey3, null, null, null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i8) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 124);
        KeyguardTransitionKeys keyguardTransitionKeys = KeyguardTransitionKeys.INSTANCE;
        final int i9 = 2;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey6, sceneKey3, keyguardTransitionKeys.getWithAnimationOverLockscreen(), null, null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i9) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 120);
        final int i10 = 4;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey3, sceneKey6, transitionKeys.getToAlwaysOnDisplay(), null, null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i10) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 120);
        final int i11 = 5;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey6, sceneKey3, keyguardTransitionKeys.getAodToGoneTransition(), null, null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i11) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 120);
        final int i12 = 6;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey5, sceneKey3, null, 5, SceneContainerTransitions.TAG_COLLAPSE, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i12) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 100);
        final int i13 = 7;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey5, sceneKey6, null, 5, SceneContainerTransitions.TAG_COLLAPSE, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i13) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 100);
        final int i14 = 8;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey5, sceneKey6, transitionKeys.getToAlwaysOnDisplay(), 5, SceneContainerTransitions.TAG_COLLAPSE, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i14) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 96);
        SceneContainerTransitions$$ExternalSyntheticLambda18 sceneContainerTransitions$$ExternalSyntheticLambda18 = new SceneContainerTransitions$$ExternalSyntheticLambda18(0);
        sceneContainerTransitions$$ExternalSyntheticLambda18.f$0 = animateQsTilesViewModel;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey5, sceneKey4, null, 5, SceneContainerTransitions.TAG_COLLAPSE, null, sceneContainerTransitions$$ExternalSyntheticLambda18, 100);
        final int i15 = 9;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey5, sceneKey, null, 5, SceneContainerTransitions.TAG_COLLAPSE, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i15) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 100);
        SceneContainerTransitions$$ExternalSyntheticLambda7 sceneContainerTransitions$$ExternalSyntheticLambda75 = new SceneContainerTransitions$$ExternalSyntheticLambda7(1);
        sceneContainerTransitions$$ExternalSyntheticLambda75.f$0 = dimension2;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey4, sceneKey3, null, 0, SceneContainerTransitions.TAG_COLLAPSE, null, sceneContainerTransitions$$ExternalSyntheticLambda75, 100);
        SceneContainerTransitions$$ExternalSyntheticLambda7 sceneContainerTransitions$$ExternalSyntheticLambda76 = new SceneContainerTransitions$$ExternalSyntheticLambda7(2);
        sceneContainerTransitions$$ExternalSyntheticLambda76.f$0 = dimension2;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey7, sceneKey4, null, null, null, null, sceneContainerTransitions$$ExternalSyntheticLambda76, 124);
        final int i16 = 10;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey4, sceneKey3, transitionKeys.getToSplitShade(), 0, SceneContainerTransitions.TAG_COLLAPSE, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i16) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 96);
        SceneContainerTransitions$$ExternalSyntheticLambda7 sceneContainerTransitions$$ExternalSyntheticLambda77 = new SceneContainerTransitions$$ExternalSyntheticLambda7(4);
        sceneContainerTransitions$$ExternalSyntheticLambda77.f$0 = dimension2;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey4, sceneKey6, null, 0, SceneContainerTransitions.TAG_COLLAPSE, null, sceneContainerTransitions$$ExternalSyntheticLambda77, 100);
        TransitionKey toSplitShade2 = transitionKeys.getToSplitShade();
        SceneContainerTransitions$$ExternalSyntheticLambda7 sceneContainerTransitions$$ExternalSyntheticLambda78 = new SceneContainerTransitions$$ExternalSyntheticLambda7(5);
        sceneContainerTransitions$$ExternalSyntheticLambda78.f$0 = dimension;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey4, sceneKey6, toSplitShade2, 0, SceneContainerTransitions.TAG_COLLAPSE, null, sceneContainerTransitions$$ExternalSyntheticLambda78, 96);
        final int i17 = 11;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey4, sceneKey6, transitionKeys.getToAlwaysOnDisplay(), 0, null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i17) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        SceneContainerTransitions$$ExternalSyntheticLambda7 sceneContainerTransitions$$ExternalSyntheticLambda79 = new SceneContainerTransitions$$ExternalSyntheticLambda7(6);
        sceneContainerTransitions$$ExternalSyntheticLambda79.f$0 = dimension2;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey4, sceneKey7, null, null, null, null, sceneContainerTransitions$$ExternalSyntheticLambda79, 124);
        SceneContainerTransitions$$ExternalSyntheticLambda18 sceneContainerTransitions$$ExternalSyntheticLambda182 = new SceneContainerTransitions$$ExternalSyntheticLambda18(1);
        sceneContainerTransitions$$ExternalSyntheticLambda182.f$0 = animateQsTilesViewModel;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey4, sceneKey5, null, 5, SceneContainerTransitions.TAG_EXPAND, null, sceneContainerTransitions$$ExternalSyntheticLambda182, 100);
        SceneContainerTransitions$$ExternalSyntheticLambda7 sceneContainerTransitions$$ExternalSyntheticLambda710 = new SceneContainerTransitions$$ExternalSyntheticLambda7(7);
        sceneContainerTransitions$$ExternalSyntheticLambda710.f$0 = dimension2;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey2, sceneKey4, null, 0, SceneContainerTransitions.TAG_EXPAND, null, sceneContainerTransitions$$ExternalSyntheticLambda710, 100);
        final int i18 = 13;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey2, sceneKey4, transitionKeys.getToSplitShade(), 0, SceneContainerTransitions.TAG_EXPAND, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i18) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 96);
        final int i19 = 14;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey2, sceneKey5, null, 5, SceneContainerTransitions.TAG_EXPAND, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i19) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 100);
        final int i20 = 15;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey5, sceneKey2, null, 5, SceneContainerTransitions.TAG_COLLAPSE, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i20) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 100);
        final int i21 = 16;
        sceneTransitionsBuilderImpl.to(Overlays.QuickActions, (62 & 2) != 0 ? null : null, (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i21) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        });
        SharedBouncerTransitionsKt.sharedBouncerTransitions(sceneTransitionsBuilderImpl, toBouncerTransitionViewModel);
        OverlayKey overlayKey = Overlays.Bouncer;
        final int i22 = 18;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, overlayKey, sceneKey3, null, null, null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i22) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 124);
        SceneContainerTransitions$$ExternalSyntheticLambda36 sceneContainerTransitions$$ExternalSyntheticLambda36 = new SceneContainerTransitions$$ExternalSyntheticLambda36(0);
        sceneContainerTransitions$$ExternalSyntheticLambda36.f$0 = toBouncerTransitionViewModel;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey, overlayKey, null, null, null, null, sceneContainerTransitions$$ExternalSyntheticLambda36, 124);
        OverlayKey overlayKey2 = Overlays.NotificationsShade;
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda37 = new SceneContainerTransitions$$ExternalSyntheticLambda37(0);
        sceneContainerTransitions$$ExternalSyntheticLambda37.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda37.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey, overlayKey2, null, 0, SceneContainerTransitions.TAG_EXPAND, null, sceneContainerTransitions$$ExternalSyntheticLambda37, 100);
        OverlayKey overlayKey3 = Overlays.QuickSettingsShade;
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda372 = new SceneContainerTransitions$$ExternalSyntheticLambda37(i8);
        sceneContainerTransitions$$ExternalSyntheticLambda372.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda372.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey, overlayKey3, null, 5, SceneContainerTransitions.TAG_EXPAND, null, sceneContainerTransitions$$ExternalSyntheticLambda372, 100);
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda373 = new SceneContainerTransitions$$ExternalSyntheticLambda37(2);
        sceneContainerTransitions$$ExternalSyntheticLambda373.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda373.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, overlayKey2, sceneKey, null, 0, SceneContainerTransitions.TAG_COLLAPSE, null, sceneContainerTransitions$$ExternalSyntheticLambda373, 100);
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda374 = new SceneContainerTransitions$$ExternalSyntheticLambda37(3);
        sceneContainerTransitions$$ExternalSyntheticLambda374.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda374.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, overlayKey3, sceneKey, null, 5, SceneContainerTransitions.TAG_COLLAPSE, null, sceneContainerTransitions$$ExternalSyntheticLambda374, 100);
        final int i23 = 20;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, overlayKey, sceneKey, null, null, null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i23) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 124);
        TransitionKey.Companion companion = TransitionKey.Companion;
        TransitionKey predictiveBack = companion.getPredictiveBack();
        final int i24 = 21;
        Function1 function1 = new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i24) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        };
        final int i25 = 22;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, overlayKey, sceneKey, predictiveBack, null, null, function1, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i25) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 88);
        SceneContainerTransitions$$ExternalSyntheticLambda36 sceneContainerTransitions$$ExternalSyntheticLambda362 = new SceneContainerTransitions$$ExternalSyntheticLambda36(1);
        sceneContainerTransitions$$ExternalSyntheticLambda362.f$0 = toBouncerTransitionViewModel;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey6, overlayKey, null, null, null, null, sceneContainerTransitions$$ExternalSyntheticLambda362, 124);
        final int i26 = 24;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, overlayKey, sceneKey6, null, null, null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i26) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 124);
        TransitionKey predictiveBack2 = companion.getPredictiveBack();
        final int i27 = 25;
        Function1 function12 = new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i27) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        };
        final int i28 = 26;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, overlayKey, sceneKey6, predictiveBack2, null, null, function12, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i28) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 88);
        SceneContainerTransitions$$ExternalSyntheticLambda36 sceneContainerTransitions$$ExternalSyntheticLambda363 = new SceneContainerTransitions$$ExternalSyntheticLambda36(2);
        sceneContainerTransitions$$ExternalSyntheticLambda363.f$0 = toBouncerTransitionViewModel;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey2, overlayKey, null, null, null, null, sceneContainerTransitions$$ExternalSyntheticLambda363, 124);
        final int i29 = 28;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey2, sceneKey3, transitionKeys.getSwipeUpToGone(), null, null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i29) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 120);
        final int i30 = 29;
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, overlayKey, sceneKey2, companion.getPredictiveBack(), null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.SceneContainerTransitions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj2;
                switch (i30) {
                    case 0:
                        FromDreamToCommunalTransitionKt.dreamToCommunalTransition(transitionBuilder);
                        break;
                    case 1:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneTransition(transitionBuilder);
                        break;
                    case 2:
                        FromLockscreenToGoneTransitionKt.lockscreenToGoneWithAnimationOverLockscreenTransition(transitionBuilder);
                        break;
                    case 3:
                        FromDreamToGoneTransitionKt.dreamToGoneTransition(transitionBuilder);
                        break;
                    case 4:
                        FromGoneToLockscreenTransitionKt.goneToAodEnterFromTop(transitionBuilder);
                        break;
                    case 5:
                        FromLockscreenToGoneTransitionKt.aodToGoneTransition(transitionBuilder);
                        break;
                    case 6:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(8));
                        break;
                    case 7:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(6));
                        break;
                    case 8:
                        FromQuickSettingsToAlwaysOnDisplayTransitionKt.quickSettingsToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 9:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(7));
                        break;
                    case 10:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(9));
                        break;
                    case 11:
                        FromShadeToAlwaysOnDisplayTransitionKt.shadeToAlwaysOnDisplayTransition(transitionBuilder);
                        break;
                    case 12:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalUserTransition(transitionBuilder);
                        break;
                    case 13:
                        FromCommunalToSplitShadeTransitionKt.communalToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 14:
                        FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 15:
                        transitionBuilder.reversed(new SceneContainerTransitions$$ExternalSyntheticLambda5(5));
                        break;
                    case 16:
                        ToQuickActionsTransitionKt.toQuickActionsTransition(transitionBuilder, 1.0d);
                        break;
                    case 17:
                        FromDreamToSplitShadeTransitionKt.dreamToSplitShadeTransition(transitionBuilder, 1.0d);
                        break;
                    case 18:
                        FromBouncerToGoneTransitionKt.bouncerToGoneTransition(transitionBuilder);
                        break;
                    case 19:
                        FromLockscreenToCommunalTransitionKt.lockscreenToCommunalSystemTransition(transitionBuilder);
                        break;
                    case 20:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 21:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 22:
                        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                        break;
                    case 23:
                        FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                        break;
                    case 24:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 25:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                    case 26:
                        FromBouncerToLockscreenTransitionKt.bouncerToLockscreenTransition(transitionBuilder, 1.0d);
                        break;
                    case 27:
                        FromLockscreenToDreamTransitionKt.lockscreenToDreamTransition(transitionBuilder);
                        break;
                    case 28:
                        FromCommunalToGoneTransitionKt.communalToGoneTransition(transitionBuilder);
                        break;
                    default:
                        FromBouncerTransitionKt.fromBouncerPreview(transitionBuilder);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, new SceneContainerTransitions$$ExternalSyntheticLambda5(1), 88);
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda375 = new SceneContainerTransitions$$ExternalSyntheticLambda37(4);
        sceneContainerTransitions$$ExternalSyntheticLambda375.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda375.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        sceneTransitionsBuilderImpl.to(overlayKey2, (62 & 2) != 0 ? null : null, (62 & 4) != 0 ? null : 0, (62 & 8) == 0 ? SceneContainerTransitions.TAG_EXPAND : null, null, null, sceneContainerTransitions$$ExternalSyntheticLambda375);
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda376 = new SceneContainerTransitions$$ExternalSyntheticLambda37(5);
        sceneContainerTransitions$$ExternalSyntheticLambda376.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda376.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, overlayKey2, sceneKey3, null, 0, SceneContainerTransitions.TAG_COLLAPSE, null, sceneContainerTransitions$$ExternalSyntheticLambda376, 100);
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda377 = new SceneContainerTransitions$$ExternalSyntheticLambda37(6);
        sceneContainerTransitions$$ExternalSyntheticLambda377.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda377.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey3, overlayKey2, null, 0, SceneContainerTransitions.TAG_EXPAND, null, sceneContainerTransitions$$ExternalSyntheticLambda377, 100);
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda378 = new SceneContainerTransitions$$ExternalSyntheticLambda37(7);
        sceneContainerTransitions$$ExternalSyntheticLambda378.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda378.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey3, overlayKey3, null, 5, SceneContainerTransitions.TAG_EXPAND, null, sceneContainerTransitions$$ExternalSyntheticLambda378, 100);
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda379 = new SceneContainerTransitions$$ExternalSyntheticLambda37(8);
        sceneContainerTransitions$$ExternalSyntheticLambda379.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda379.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, overlayKey3, sceneKey3, null, 5, SceneContainerTransitions.TAG_COLLAPSE, null, sceneContainerTransitions$$ExternalSyntheticLambda379, 100);
        TransitionKey slightlyFasterShadeTransition3 = transitionKeys.getSlightlyFasterShadeTransition();
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda3710 = new SceneContainerTransitions$$ExternalSyntheticLambda37(9);
        sceneContainerTransitions$$ExternalSyntheticLambda3710.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda3710.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey3, overlayKey2, slightlyFasterShadeTransition3, 0, SceneContainerTransitions.TAG_EXPAND, null, sceneContainerTransitions$$ExternalSyntheticLambda3710, 96);
        TransitionKey slightlyFasterShadeTransition4 = transitionKeys.getSlightlyFasterShadeTransition();
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda3711 = new SceneContainerTransitions$$ExternalSyntheticLambda37(10);
        sceneContainerTransitions$$ExternalSyntheticLambda3711.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda3711.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey3, overlayKey3, slightlyFasterShadeTransition4, 5, SceneContainerTransitions.TAG_EXPAND, null, sceneContainerTransitions$$ExternalSyntheticLambda3711, 96);
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda3712 = new SceneContainerTransitions$$ExternalSyntheticLambda37(11);
        sceneContainerTransitions$$ExternalSyntheticLambda3712.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda3712.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey6, overlayKey2, null, 0, SceneContainerTransitions.TAG_EXPAND, null, sceneContainerTransitions$$ExternalSyntheticLambda3712, 100);
        TransitionKey slightlyFasterShadeTransition5 = transitionKeys.getSlightlyFasterShadeTransition();
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda3713 = new SceneContainerTransitions$$ExternalSyntheticLambda37(12);
        sceneContainerTransitions$$ExternalSyntheticLambda3713.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda3713.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey6, overlayKey2, slightlyFasterShadeTransition5, 0, SceneContainerTransitions.TAG_EXPAND, null, sceneContainerTransitions$$ExternalSyntheticLambda3713, 96);
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda3714 = new SceneContainerTransitions$$ExternalSyntheticLambda37(13);
        sceneContainerTransitions$$ExternalSyntheticLambda3714.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda3714.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey6, overlayKey3, null, 5, SceneContainerTransitions.TAG_EXPAND, null, sceneContainerTransitions$$ExternalSyntheticLambda3714, 100);
        TransitionKey slightlyFasterShadeTransition6 = transitionKeys.getSlightlyFasterShadeTransition();
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda3715 = new SceneContainerTransitions$$ExternalSyntheticLambda37(14);
        sceneContainerTransitions$$ExternalSyntheticLambda3715.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda3715.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, sceneKey6, overlayKey3, slightlyFasterShadeTransition6, 5, SceneContainerTransitions.TAG_EXPAND, null, sceneContainerTransitions$$ExternalSyntheticLambda3715, 96);
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda3716 = new SceneContainerTransitions$$ExternalSyntheticLambda37(15);
        sceneContainerTransitions$$ExternalSyntheticLambda3716.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda3716.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, overlayKey2, sceneKey6, null, 0, SceneContainerTransitions.TAG_COLLAPSE, null, sceneContainerTransitions$$ExternalSyntheticLambda3716, 100);
        TransitionKey slightlyFasterShadeTransition7 = transitionKeys.getSlightlyFasterShadeTransition();
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda3717 = new SceneContainerTransitions$$ExternalSyntheticLambda37(16);
        sceneContainerTransitions$$ExternalSyntheticLambda3717.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda3717.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, overlayKey2, sceneKey6, slightlyFasterShadeTransition7, 0, SceneContainerTransitions.TAG_COLLAPSE, null, sceneContainerTransitions$$ExternalSyntheticLambda3717, 96);
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda3718 = new SceneContainerTransitions$$ExternalSyntheticLambda37(17);
        sceneContainerTransitions$$ExternalSyntheticLambda3718.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda3718.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, overlayKey3, sceneKey6, null, 5, SceneContainerTransitions.TAG_COLLAPSE, null, sceneContainerTransitions$$ExternalSyntheticLambda3718, 100);
        TransitionKey slightlyFasterShadeTransition8 = transitionKeys.getSlightlyFasterShadeTransition();
        SceneContainerTransitions$$ExternalSyntheticLambda37 sceneContainerTransitions$$ExternalSyntheticLambda3719 = new SceneContainerTransitions$$ExternalSyntheticLambda37(18);
        sceneContainerTransitions$$ExternalSyntheticLambda3719.f$0 = verticalExpandContainerSpec;
        sceneContainerTransitions$$ExternalSyntheticLambda3719.f$1 = containerRevealHaptics;
        VarHandle.storeStoreFence();
        SceneTransitionsBuilder.from$default(sceneTransitionsBuilderImpl, overlayKey3, sceneKey6, slightlyFasterShadeTransition8, 5, SceneContainerTransitions.TAG_COLLAPSE, null, sceneContainerTransitions$$ExternalSyntheticLambda3719, 96);
        return Unit.INSTANCE;
    }
}
