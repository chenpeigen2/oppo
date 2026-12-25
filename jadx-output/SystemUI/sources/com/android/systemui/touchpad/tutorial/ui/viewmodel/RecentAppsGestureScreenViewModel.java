package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import android.view.MotionEvent;
import com.android.systemui.touchpad.tutorial.ui.gesture.TouchpadEventsFilterKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RecentAppsGestureScreenViewModel implements TouchpadTutorialScreenViewModel {
    private final GestureRecognizerAdapter gestureRecognizer;
    private final Flow tutorialState;

    public RecentAppsGestureScreenViewModel(GestureRecognizerAdapter gestureRecognizerAdapter) {
        this.gestureRecognizer = gestureRecognizerAdapter;
        Flow gestureState = gestureRecognizerAdapter.getGestureState();
        RecentAppsGestureScreenViewModel$special$$inlined$map$1 recentAppsGestureScreenViewModel$special$$inlined$map$1 = new RecentAppsGestureScreenViewModel$special$$inlined$map$1();
        recentAppsGestureScreenViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = gestureState;
        VarHandle.storeStoreFence();
        this.tutorialState = TouchpadTutorialScreenViewModelKt.mapToTutorialState(recentAppsGestureScreenViewModel$special$$inlined$map$1);
    }

    @Override // com.android.systemui.touchpad.tutorial.ui.viewmodel.TouchpadTutorialScreenViewModel
    public Flow getTutorialState() {
        return this.tutorialState;
    }

    @Override // com.android.systemui.touchpad.tutorial.ui.viewmodel.TouchpadTutorialScreenViewModel
    public boolean handleEvent(MotionEvent motionEvent) {
        return TouchpadEventsFilterKt.handleTouchpadMotionEvent(this.gestureRecognizer, motionEvent);
    }
}
