package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger;
import com.android.systemui.touchpad.tutorial.domain.interactor.TouchpadGesturesInteractor;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TouchpadTutorialViewModel extends ViewModel {
    private final MutableStateFlow _screen;
    private final TouchpadGesturesInteractor gesturesInteractor;
    private final InputDeviceTutorialLogger logger;
    private final StateFlow screen;

    public TouchpadTutorialViewModel(TouchpadGesturesInteractor touchpadGesturesInteractor, InputDeviceTutorialLogger inputDeviceTutorialLogger) {
        this.gesturesInteractor = touchpadGesturesInteractor;
        this.logger = inputDeviceTutorialLogger;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Screen.TUTORIAL_SELECTION);
        this._screen = MutableStateFlow;
        this.screen = MutableStateFlow;
    }

    public final StateFlow getScreen() {
        return this.screen;
    }

    public final void goTo(Screen screen) {
        this.logger.logGoingToScreen(screen, InputDeviceTutorialLogger.TutorialContext.TOUCHPAD_TUTORIAL);
        this._screen.setValue(screen);
    }

    public final void onClosed() {
        this.gesturesInteractor.enableGestures();
    }

    public final void onOpened() {
        this.gesturesInteractor.disableGestures();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory implements ViewModelProvider.Factory {
        private final TouchpadGesturesInteractor gesturesInteractor;
        private final InputDeviceTutorialLogger logger;

        public Factory(TouchpadGesturesInteractor touchpadGesturesInteractor, InputDeviceTutorialLogger inputDeviceTutorialLogger) {
            this.gesturesInteractor = touchpadGesturesInteractor;
            this.logger = inputDeviceTutorialLogger;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public <T extends ViewModel> T create(Class<T> cls) {
            return new TouchpadTutorialViewModel(this.gesturesInteractor, this.logger);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
            return super.create(kClass, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
            return super.create(cls, creationExtras);
        }
    }
}
