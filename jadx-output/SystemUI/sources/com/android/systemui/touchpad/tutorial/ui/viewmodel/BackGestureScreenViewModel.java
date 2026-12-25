package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import android.view.MotionEvent;
import com.android.systemui.touchpad.tutorial.ui.gesture.GestureState;
import com.android.systemui.touchpad.tutorial.ui.gesture.TouchpadEventsFilterKt;
import com.android.systemui.util.kotlin.FlowKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BackGestureScreenViewModel implements TouchpadTutorialScreenViewModel {
    private final GestureRecognizerAdapter gestureRecognizer;
    private final Flow tutorialState;

    public BackGestureScreenViewModel(GestureRecognizerAdapter gestureRecognizerAdapter) {
        this.gestureRecognizer = gestureRecognizerAdapter;
        this.tutorialState = TouchpadTutorialScreenViewModelKt.mapToTutorialState(FlowKt.pairwiseBy(gestureRecognizerAdapter.getGestureState(), GestureState.NotStarted.INSTANCE, new BackGestureScreenViewModel$tutorialState$1(this, null)));
    }

    public final GestureRecognizerAdapter getGestureRecognizer() {
        return this.gestureRecognizer;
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
