package com.android.systemui.ambient.touch;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.android.systemui.ambient.touch.TouchMonitor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TouchMonitor$4$$ExternalSyntheticLambda4 implements TouchMonitor.Evaluator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MotionEvent f$0;
    public /* synthetic */ MotionEvent f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;

    public /* synthetic */ TouchMonitor$4$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.ambient.touch.TouchMonitor.Evaluator
    public final boolean evaluate(GestureDetector.OnGestureListener onGestureListener) {
        switch (this.$r8$classId) {
            case 0:
                return onGestureListener.onScroll(this.f$0, this.f$1, this.f$2, this.f$3);
            default:
                return onGestureListener.onFling(this.f$0, this.f$1, this.f$2, this.f$3);
        }
    }
}
