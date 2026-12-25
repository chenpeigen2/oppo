package com.android.wm.shell.flexibletask;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FlexibleTaskTransitionHandler$$ExternalSyntheticLambda35 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlexibleTaskTransitionHandler f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ ArrayList f$2;
    public /* synthetic */ ValueAnimator f$3;
    public /* synthetic */ Runnable f$4;

    public /* synthetic */ FlexibleTaskTransitionHandler$$ExternalSyntheticLambda35(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$releaseChangingAnim$29(this.f$1, this.f$2, this.f$3, this.f$4);
                break;
            default:
                this.f$0.lambda$startFlexibleAnimation$8(this.f$1, this.f$2, this.f$3, this.f$4);
                break;
        }
    }
}
