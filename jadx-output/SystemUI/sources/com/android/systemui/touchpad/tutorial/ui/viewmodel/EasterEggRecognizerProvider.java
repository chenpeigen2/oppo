package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import com.android.systemui.touchpad.tutorial.ui.gesture.EasterEggGestureRecognizer;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class EasterEggRecognizerProvider implements GestureRecognizerProvider {
    private final Flow recognizer = StateFlowKt.MutableStateFlow(new EasterEggGestureRecognizer());

    @Override // com.android.systemui.touchpad.tutorial.ui.viewmodel.GestureRecognizerProvider
    public Flow getRecognizer() {
        return this.recognizer;
    }
}
