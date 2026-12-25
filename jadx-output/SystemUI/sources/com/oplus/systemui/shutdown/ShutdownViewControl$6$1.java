package com.oplus.systemui.shutdown;

import android.animation.ValueAnimator;
import com.oplus.systemui.shutdown.ShutdownViewControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ShutdownViewControl$6$1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShutdownViewControl.AnonymousClass4 this$1;

    public /* synthetic */ ShutdownViewControl$6$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                Float f = (Float) valueAnimator.getAnimatedValue();
                ShutdownViewControl shutdownViewControl = this.this$1.this$0;
                shutdownViewControl.mOplusShutdownView.mRadiusEmergency = f.floatValue() * shutdownViewControl.initialSosRadius;
                this.this$1.this$0.mOplusShutdownView.invalidate();
                break;
            default:
                Float f2 = (Float) valueAnimator.getAnimatedValue();
                ShutdownViewControl shutdownViewControl2 = this.this$1.this$0;
                shutdownViewControl2.mOplusShutdownView.mRadiusEmergency = f2.floatValue() * shutdownViewControl2.initialSosRadius;
                this.this$1.this$0.mOplusShutdownView.invalidate();
                break;
        }
    }
}
