package com.android.systemui.touchpad.tutorial.ui.view;

import androidx.compose.runtime.MutableState;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.Screen;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.TouchpadTutorialViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TouchpadTutorialActivityKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TouchpadTutorialViewModel f$0;
    public /* synthetic */ MutableState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                TouchpadTutorialViewModel touchpadTutorialViewModel = this.f$0;
                MutableState mutableState = this.f$1;
                Screen screen = Screen.BACK_GESTURE;
                mutableState.setValue(screen);
                touchpadTutorialViewModel.goTo(screen);
                break;
            case 1:
                TouchpadTutorialViewModel touchpadTutorialViewModel2 = this.f$0;
                MutableState mutableState2 = this.f$1;
                Screen screen2 = Screen.HOME_GESTURE;
                mutableState2.setValue(screen2);
                touchpadTutorialViewModel2.goTo(screen2);
                break;
            case 2:
                TouchpadTutorialViewModel touchpadTutorialViewModel3 = this.f$0;
                MutableState mutableState3 = this.f$1;
                Screen screen3 = Screen.RECENT_APPS_GESTURE;
                mutableState3.setValue(screen3);
                touchpadTutorialViewModel3.goTo(screen3);
                break;
            default:
                TouchpadTutorialViewModel touchpadTutorialViewModel4 = this.f$0;
                MutableState mutableState4 = this.f$1;
                Screen screen4 = Screen.SWITCH_APPS_GESTURE;
                mutableState4.setValue(screen4);
                touchpadTutorialViewModel4.goTo(screen4);
                break;
        }
        return Unit.INSTANCE;
    }
}
