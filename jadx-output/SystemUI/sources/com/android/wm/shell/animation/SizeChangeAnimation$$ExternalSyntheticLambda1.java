package com.android.wm.shell.animation;

import android.animation.ValueAnimator;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SizeChangeAnimation$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SizeChangeAnimation f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ SurfaceControl f$2;
    public /* synthetic */ SurfaceControl f$3;
    public /* synthetic */ Object f$4;

    public /* synthetic */ SizeChangeAnimation$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$buildAnimator$1(this.f$1, this.f$2, this.f$3, (Choreographer) this.f$4, valueAnimator);
                break;
            default:
                this.f$0.lambda$buildViewAnimator$2((View) this.f$4, this.f$1, this.f$2, this.f$3, valueAnimator);
                break;
        }
    }
}
