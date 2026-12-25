package com.android.wm.shell.flexibletask;

import android.animation.ValueAnimator;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FlexibleTaskTransitionHandler$$ExternalSyntheticLambda22 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ArrayList f$0;
    public /* synthetic */ ValueAnimator f$1;
    public /* synthetic */ Runnable f$2;

    public /* synthetic */ FlexibleTaskTransitionHandler$$ExternalSyntheticLambda22(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                FlexibleTaskTransitionHandler.lambda$releaseChangingAnim$28(this.f$0, this.f$1, this.f$2);
                break;
            default:
                FlexibleTaskTransitionHandler.lambda$startFlexibleAnimation$7(this.f$0, this.f$1, this.f$2);
                break;
        }
    }
}
