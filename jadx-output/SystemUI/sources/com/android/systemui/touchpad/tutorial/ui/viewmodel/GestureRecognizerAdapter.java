package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import android.view.MotionEvent;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger;
import com.android.systemui.touchpad.tutorial.ui.gesture.GestureRecognizer;
import java.util.function.Consumer;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class GestureRecognizerAdapter implements Consumer {
    private GestureRecognizer gestureRecognizer;
    private final Flow gestureState;
    private final InputDeviceTutorialLogger logger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        GestureRecognizerAdapter create(GestureRecognizerProvider gestureRecognizerProvider);
    }

    public GestureRecognizerAdapter(GestureRecognizerProvider gestureRecognizerProvider, InputDeviceTutorialLogger inputDeviceTutorialLogger) {
        this.logger = inputDeviceTutorialLogger;
        this.gestureState = FlowKt.transformLatest(gestureRecognizerProvider.getRecognizer(), new GestureRecognizerAdapter$special$$inlined$flatMapLatest$1(null, this));
    }

    @Override // java.util.function.Consumer
    public void accept(MotionEvent motionEvent) {
        GestureRecognizer gestureRecognizer = this.gestureRecognizer;
        if (gestureRecognizer == null) {
            this.logger.w("sending MotionEvent before gesture recognizer is initialized");
        } else if (gestureRecognizer != null) {
            gestureRecognizer.accept(motionEvent);
        }
    }

    public final Flow getGestureState() {
        return this.gestureState;
    }
}
