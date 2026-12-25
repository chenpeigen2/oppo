package com.android.systemui.touchpad.tutorial;

import androidx.compose.ui.input.pointer.util.VelocityTracker1D;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger;
import com.android.systemui.inputdevice.tutorial.TouchpadTutorialScreensProvider;
import com.android.systemui.model.SysUiState;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.touchpad.tutorial.domain.interactor.TouchpadGesturesInteractor;
import com.android.systemui.touchpad.tutorial.ui.gesture.VelocityTracker;
import com.android.systemui.touchpad.tutorial.ui.gesture.VerticalVelocityTracker;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.BackGestureRecognizerProvider;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.BackGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.EasterEggGestureViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.EasterEggRecognizerProvider;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.GestureRecognizerAdapter;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.HomeGestureRecognizerProvider;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.HomeGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.RecentAppsGestureRecognizerProvider;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.RecentAppsGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.SwitchAppsGestureRecognizerProvider;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.SwitchAppsGestureScreenViewModel;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface TouchpadTutorialModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final BackGestureScreenViewModel backViewModel(BackGestureRecognizerProvider backGestureRecognizerProvider, GestureRecognizerAdapter.Factory factory) {
            return new BackGestureScreenViewModel(factory.create(backGestureRecognizerProvider));
        }

        public final EasterEggGestureViewModel easterEggViewModel(GestureRecognizerAdapter.Factory factory) {
            return new EasterEggGestureViewModel(factory.create(new EasterEggRecognizerProvider()));
        }

        public final HomeGestureScreenViewModel homeViewModel(HomeGestureRecognizerProvider homeGestureRecognizerProvider, GestureRecognizerAdapter.Factory factory) {
            return new HomeGestureScreenViewModel(factory.create(homeGestureRecognizerProvider));
        }

        public final RecentAppsGestureScreenViewModel recentAppsViewModel(RecentAppsGestureRecognizerProvider recentAppsGestureRecognizerProvider, GestureRecognizerAdapter.Factory factory) {
            return new RecentAppsGestureScreenViewModel(factory.create(recentAppsGestureRecognizerProvider));
        }

        public final SwitchAppsGestureScreenViewModel switchAppsViewModel(SwitchAppsGestureRecognizerProvider switchAppsGestureRecognizerProvider, GestureRecognizerAdapter.Factory factory) {
            return new SwitchAppsGestureScreenViewModel(factory.create(switchAppsGestureRecognizerProvider));
        }

        public final TouchpadGesturesInteractor touchpadGesturesInteractor(SysUiState sysUiState, DisplayTracker displayTracker, CoroutineScope coroutineScope, InputDeviceTutorialLogger inputDeviceTutorialLogger) {
            return new TouchpadGesturesInteractor(sysUiState, displayTracker, coroutineScope, inputDeviceTutorialLogger);
        }

        public final TouchpadTutorialScreensProvider touchpadScreensProvider(BackGestureScreenViewModel backGestureScreenViewModel, HomeGestureScreenViewModel homeGestureScreenViewModel, EasterEggGestureViewModel easterEggGestureViewModel) {
            return new ScreensProvider(backGestureScreenViewModel, homeGestureScreenViewModel, easterEggGestureViewModel);
        }

        public final VelocityTracker velocityTracker() {
            return new VerticalVelocityTracker(new VelocityTracker1D(false));
        }
    }
}
