package com.android.systemui.touchpad.tutorial;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.android.systemui.inputdevice.tutorial.TouchpadTutorialScreensProvider;
import com.android.systemui.touchpad.tutorial.ui.composable.BackGestureTutorialScreenKt;
import com.android.systemui.touchpad.tutorial.ui.composable.HomeGestureTutorialScreenKt;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.BackGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.EasterEggGestureViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.HomeGestureScreenViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ScreensProvider implements TouchpadTutorialScreensProvider {
    private final BackGestureScreenViewModel backGestureScreenViewModel;
    private final EasterEggGestureViewModel easterEggGestureViewModel;
    private final HomeGestureScreenViewModel homeGestureScreenViewModel;

    public ScreensProvider(BackGestureScreenViewModel backGestureScreenViewModel, HomeGestureScreenViewModel homeGestureScreenViewModel, EasterEggGestureViewModel easterEggGestureViewModel) {
        this.backGestureScreenViewModel = backGestureScreenViewModel;
        this.homeGestureScreenViewModel = homeGestureScreenViewModel;
        this.easterEggGestureViewModel = easterEggGestureViewModel;
    }

    @Override // com.android.systemui.inputdevice.tutorial.TouchpadTutorialScreensProvider
    public void BackGesture(Function0 function0, Function0 function02, Function1 function1, Composer composer, int i) {
        int i2;
        Function0 function03;
        Function0 function04;
        Function1 function12;
        Composer composerStartRestartGroup = composer.startRestartGroup(-668522249);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-668522249, i2, -1, "com.android.systemui.touchpad.tutorial.ScreensProvider.BackGesture (TouchpadTutorialModule.kt:136)");
            }
            function03 = function0;
            function04 = function02;
            function12 = function1;
            BackGestureTutorialScreenKt.BackGestureTutorialScreen(this.backGestureScreenViewModel, this.easterEggGestureViewModel, function03, function04, function12, composerStartRestartGroup, (i2 << 6) & 65408, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function03 = function0;
            function04 = function02;
            function12 = function1;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScreensProvider$$ExternalSyntheticLambda0 screensProvider$$ExternalSyntheticLambda0 = new ScreensProvider$$ExternalSyntheticLambda0(1);
            screensProvider$$ExternalSyntheticLambda0.f$0 = this;
            screensProvider$$ExternalSyntheticLambda0.f$1 = function03;
            screensProvider$$ExternalSyntheticLambda0.f$2 = function04;
            screensProvider$$ExternalSyntheticLambda0.f$3 = function12;
            screensProvider$$ExternalSyntheticLambda0.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(screensProvider$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.systemui.inputdevice.tutorial.TouchpadTutorialScreensProvider
    public void HomeGesture(Function0 function0, Function0 function02, Function1 function1, Composer composer, int i) {
        int i2;
        Function0 function03;
        Function0 function04;
        Function1 function12;
        Composer composerStartRestartGroup = composer.startRestartGroup(-623204353);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-623204353, i2, -1, "com.android.systemui.touchpad.tutorial.ScreensProvider.HomeGesture (TouchpadTutorialModule.kt:151)");
            }
            function03 = function0;
            function04 = function02;
            function12 = function1;
            HomeGestureTutorialScreenKt.HomeGestureTutorialScreen(this.homeGestureScreenViewModel, this.easterEggGestureViewModel, function03, function04, function12, composerStartRestartGroup, (i2 << 6) & 65408, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function03 = function0;
            function04 = function02;
            function12 = function1;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScreensProvider$$ExternalSyntheticLambda0 screensProvider$$ExternalSyntheticLambda0 = new ScreensProvider$$ExternalSyntheticLambda0(0);
            screensProvider$$ExternalSyntheticLambda0.f$0 = this;
            screensProvider$$ExternalSyntheticLambda0.f$1 = function03;
            screensProvider$$ExternalSyntheticLambda0.f$2 = function04;
            screensProvider$$ExternalSyntheticLambda0.f$3 = function12;
            screensProvider$$ExternalSyntheticLambda0.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(screensProvider$$ExternalSyntheticLambda0);
        }
    }

    public final BackGestureScreenViewModel getBackGestureScreenViewModel() {
        return this.backGestureScreenViewModel;
    }

    public final EasterEggGestureViewModel getEasterEggGestureViewModel() {
        return this.easterEggGestureViewModel;
    }

    public final HomeGestureScreenViewModel getHomeGestureScreenViewModel() {
        return this.homeGestureScreenViewModel;
    }
}
