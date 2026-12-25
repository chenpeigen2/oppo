package com.android.systemui.touchpad.tutorial.ui.gesture;

import com.android.systemui.touchpad.tutorial.ui.gesture.GestureState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class HomeGestureRecognizer$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ HomeGestureRecognizer f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        HomeGestureRecognizer homeGestureRecognizer = this.f$1;
        GestureState gestureState = (GestureState) obj;
        if (Intrinsics.areEqual(gestureState, GestureState.Finished.INSTANCE)) {
            int i = homeGestureRecognizer.gestureCompletionCount + 1;
            homeGestureRecognizer.gestureCompletionCount = i;
            if (i < 2) {
                function1.invoke(GestureState.PartialSuccess.INSTANCE);
            } else {
                function1.invoke(gestureState);
            }
        } else {
            function1.invoke(gestureState);
        }
        return Unit.INSTANCE;
    }
}
