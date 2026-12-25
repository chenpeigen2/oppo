package com.android.systemui.ambient.touch;

import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TouchMonitor$4$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MotionEvent f$0;

    public /* synthetic */ TouchMonitor$4$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        MotionEvent motionEvent = this.f$0;
        GestureDetector.OnGestureListener onGestureListener = (GestureDetector.OnGestureListener) obj;
        switch (i) {
            case 0:
                onGestureListener.onLongPress(motionEvent);
                break;
            default:
                onGestureListener.onShowPress(motionEvent);
                break;
        }
    }
}
