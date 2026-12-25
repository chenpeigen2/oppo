package com.android.wm.shell.splitscreen;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;
import com.android.wm.shell.splitscreen.MinimizedSplitManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MinimizedSplitManager$NormalSplitDecorManager$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MinimizedSplitManager.NormalSplitDecorManager f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;

    public /* synthetic */ MinimizedSplitManager$NormalSplitDecorManager$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$onNormalSplitFinish$0(this.f$1, valueAnimator);
                break;
            default:
                this.f$0.lambda$onNormalSplitFinish$1(this.f$1, valueAnimator);
                break;
        }
    }
}
