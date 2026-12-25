package com.android.systemui.navigationbar.gestural;

import android.view.InputEvent;
import android.view.MotionEvent;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class EdgeBackGestureHandler$$ExternalSyntheticLambda26 implements Function1 {
    public /* synthetic */ EdgeBackGestureHandler f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EdgeBackGestureHandler edgeBackGestureHandler = this.f$0;
        InputEvent inputEvent = (InputEvent) obj;
        if (inputEvent instanceof MotionEvent) {
            MotionEvent motionEventObtain = MotionEvent.obtain((MotionEvent) inputEvent);
            EdgeBackGestureHandler$$ExternalSyntheticLambda23 edgeBackGestureHandler$$ExternalSyntheticLambda23 = new EdgeBackGestureHandler$$ExternalSyntheticLambda23(1);
            edgeBackGestureHandler$$ExternalSyntheticLambda23.f$0 = edgeBackGestureHandler;
            edgeBackGestureHandler$$ExternalSyntheticLambda23.f$1 = motionEventObtain;
            VarHandle.storeStoreFence();
            edgeBackGestureHandler.runOnGestureUiThread(edgeBackGestureHandler$$ExternalSyntheticLambda23);
        }
        return Unit.INSTANCE;
    }
}
