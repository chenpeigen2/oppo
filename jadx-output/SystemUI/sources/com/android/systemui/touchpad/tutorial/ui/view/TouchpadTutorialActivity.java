package com.android.systemui.touchpad.tutorial.ui.view;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.ViewModelLazy;
import com.android.systemui.R;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger;
import com.android.systemui.inputdevice.tutorial.KeyboardTouchpadTutorialMetricsLogger;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.BackGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.EasterEggGestureViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.HomeGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.RecentAppsGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.SwitchAppsGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.TouchpadTutorialViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TouchpadTutorialActivity extends ComponentActivity {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final BackGestureScreenViewModel backGestureViewModel;
    private final EasterEggGestureViewModel easterEggGestureViewModel;
    private final HomeGestureScreenViewModel homeGestureViewModel;
    private final InputDeviceTutorialLogger logger;
    private final KeyboardTouchpadTutorialMetricsLogger metricsLogger;
    private final RecentAppsGestureScreenViewModel recentAppsGestureViewModel;
    private final SwitchAppsGestureScreenViewModel switchAppsGestureScreenViewModel;
    private final Lazy tutorialViewModel$delegate;
    private final TouchpadTutorialViewModel.Factory viewModelFactory;

    public static Unit $r8$lambda$nFqfUMR4MzEPn3ifZipz4EAR0pg(TouchpadTutorialActivity touchpadTutorialActivity, Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2016162462, i, -1, "com.android.systemui.touchpad.tutorial.ui.view.TouchpadTutorialActivity.onCreate.<anonymous>.<anonymous> (TouchpadTutorialActivity.kt:76)");
            }
            TouchpadTutorialViewModel tutorialViewModel = touchpadTutorialActivity.getTutorialViewModel();
            BackGestureScreenViewModel backGestureScreenViewModel = touchpadTutorialActivity.backGestureViewModel;
            HomeGestureScreenViewModel homeGestureScreenViewModel = touchpadTutorialActivity.homeGestureViewModel;
            RecentAppsGestureScreenViewModel recentAppsGestureScreenViewModel = touchpadTutorialActivity.recentAppsGestureViewModel;
            SwitchAppsGestureScreenViewModel switchAppsGestureScreenViewModel = touchpadTutorialActivity.switchAppsGestureScreenViewModel;
            EasterEggGestureViewModel easterEggGestureViewModel = touchpadTutorialActivity.easterEggGestureViewModel;
            boolean zChangedInstance = composer.changedInstance(touchpadTutorialActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                TouchpadTutorialActivity$onCreate$1$1$1$1 touchpadTutorialActivity$onCreate$1$1$1$1 = new TouchpadTutorialActivity$onCreate$1$1$1$1(0, touchpadTutorialActivity, TouchpadTutorialActivity.class, "finishTutorial", "finishTutorial()V", 0);
                composer.updateRememberedValue(touchpadTutorialActivity$onCreate$1$1$1$1);
                objRememberedValue = touchpadTutorialActivity$onCreate$1$1$1$1;
            }
            TouchpadTutorialActivityKt.TouchpadTutorialScreen(tutorialViewModel, backGestureScreenViewModel, homeGestureScreenViewModel, recentAppsGestureScreenViewModel, switchAppsGestureScreenViewModel, easterEggGestureViewModel, (Function0) ((KFunction) objRememberedValue), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public TouchpadTutorialActivity(TouchpadTutorialViewModel.Factory factory, InputDeviceTutorialLogger inputDeviceTutorialLogger, KeyboardTouchpadTutorialMetricsLogger keyboardTouchpadTutorialMetricsLogger, BackGestureScreenViewModel backGestureScreenViewModel, HomeGestureScreenViewModel homeGestureScreenViewModel, RecentAppsGestureScreenViewModel recentAppsGestureScreenViewModel, SwitchAppsGestureScreenViewModel switchAppsGestureScreenViewModel, EasterEggGestureViewModel easterEggGestureViewModel) {
        this.viewModelFactory = factory;
        this.logger = inputDeviceTutorialLogger;
        this.metricsLogger = keyboardTouchpadTutorialMetricsLogger;
        this.backGestureViewModel = backGestureScreenViewModel;
        this.homeGestureViewModel = homeGestureScreenViewModel;
        this.recentAppsGestureViewModel = recentAppsGestureScreenViewModel;
        this.switchAppsGestureScreenViewModel = switchAppsGestureScreenViewModel;
        this.easterEggGestureViewModel = easterEggGestureViewModel;
        TouchpadTutorialActivity$$ExternalSyntheticLambda0 touchpadTutorialActivity$$ExternalSyntheticLambda0 = new TouchpadTutorialActivity$$ExternalSyntheticLambda0();
        touchpadTutorialActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(TouchpadTutorialViewModel.class);
        TouchpadTutorialActivity$special$$inlined$viewModels$default$2 touchpadTutorialActivity$special$$inlined$viewModels$default$2 = new TouchpadTutorialActivity$special$$inlined$viewModels$default$2(0);
        touchpadTutorialActivity$special$$inlined$viewModels$default$2.$this_viewModels = this;
        VarHandle.storeStoreFence();
        TouchpadTutorialActivity$special$$inlined$viewModels$default$2 touchpadTutorialActivity$special$$inlined$viewModels$default$22 = new TouchpadTutorialActivity$special$$inlined$viewModels$default$2(1);
        touchpadTutorialActivity$special$$inlined$viewModels$default$22.$this_viewModels = this;
        VarHandle.storeStoreFence();
        this.tutorialViewModel$delegate = new ViewModelLazy(orCreateKotlinClass, touchpadTutorialActivity$special$$inlined$viewModels$default$2, touchpadTutorialActivity$$ExternalSyntheticLambda0, touchpadTutorialActivity$special$$inlined$viewModels$default$22);
    }

    public static final void access$finishTutorial(TouchpadTutorialActivity touchpadTutorialActivity) {
        touchpadTutorialActivity.logger.logCloseTutorial(InputDeviceTutorialLogger.TutorialContext.TOUCHPAD_TUTORIAL);
        touchpadTutorialActivity.finish();
    }

    private final TouchpadTutorialViewModel getTutorialViewModel() {
        return (TouchpadTutorialViewModel) this.tutorialViewModel$delegate.getValue();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EdgeToEdge.enable$default(this, null, 3);
        setTitle(getString(R.string.launch_touchpad_tutorial_notification_content));
        TouchpadTutorialActivity$$ExternalSyntheticLambda1 touchpadTutorialActivity$$ExternalSyntheticLambda1 = new TouchpadTutorialActivity$$ExternalSyntheticLambda1(0);
        touchpadTutorialActivity$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ComponentActivityKt.setContent(this, null, ComposableLambdaKt.composableLambdaInstance(-404230632, true, touchpadTutorialActivity$$ExternalSyntheticLambda1));
        getWindow().addPrivateFlags(536870912);
        this.metricsLogger.getClass();
        SysUiStatsLog.write(942, 1, 2);
        this.logger.logOpenTutorial(InputDeviceTutorialLogger.TutorialContext.TOUCHPAD_TUTORIAL);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        getTutorialViewModel().onClosed();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        getTutorialViewModel().onOpened();
    }
}
