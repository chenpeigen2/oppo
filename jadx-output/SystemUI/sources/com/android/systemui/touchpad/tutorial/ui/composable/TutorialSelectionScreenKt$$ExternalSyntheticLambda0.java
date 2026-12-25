package com.android.systemui.touchpad.tutorial.ui.composable;

import android.view.MotionEvent;
import com.android.systemui.touchpad.tutorial.ui.gesture.GestureRecognizerKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TutorialSelectionScreenKt$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MotionEvent motionEvent = (MotionEvent) obj;
        return Boolean.valueOf(GestureRecognizerKt.isThreeFingerTouchpadSwipe(motionEvent) || GestureRecognizerKt.isFourFingerTouchpadSwipe(motionEvent));
    }
}
