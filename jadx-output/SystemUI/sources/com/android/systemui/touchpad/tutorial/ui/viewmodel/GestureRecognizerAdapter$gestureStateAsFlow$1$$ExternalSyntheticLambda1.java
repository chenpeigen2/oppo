package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import com.android.systemui.touchpad.tutorial.ui.gesture.GestureRecognizer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class GestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ GestureRecognizer f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.clearGestureStateCallback();
        return Unit.INSTANCE;
    }
}
