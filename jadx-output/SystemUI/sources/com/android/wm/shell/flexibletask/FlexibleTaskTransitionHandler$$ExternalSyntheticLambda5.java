package com.android.wm.shell.flexibletask;

import android.view.SurfaceControl;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler;
import com.oplus.animation.SpringAnimation;
import com.oplus.flexibletask.animation.MultiSpringAnimation;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FlexibleTaskTransitionHandler$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlexibleTaskTransitionHandler f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ SurfaceControl.Transaction f$3;
    public /* synthetic */ Object f$4;

    public /* synthetic */ FlexibleTaskTransitionHandler$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$setupFullscreenToFreeformAnimationLifecycleListeners$43((MultiSpringAnimation) this.f$1, (MultiSpringAnimation.OnMultiAnimationUpdateListener) this.f$2, this.f$3, (FlexibleTaskTransitionHandler.FullscreenToFreeformAnimationConfig) this.f$4);
                break;
            case 1:
                this.f$0.lambda$setupAnimationLifecycleListeners$35((MultiSpringAnimation) this.f$1, (MultiSpringAnimation.OnMultiAnimationUpdateListener) this.f$2, this.f$3, (FlexibleTaskTransitionHandler.MaximizedAnimationConfig) this.f$4);
                break;
            case 2:
                this.f$0.lambda$startSpringFlexibleChangeAnim$10(this.f$3, (ArrayList) this.f$1, (SpringAnimation) this.f$2, (Runnable) this.f$4);
                break;
            default:
                this.f$0.lambda$startSpringFlexibleAnimation$15(this.f$3, (ArrayList) this.f$2, (MultiSpringAnimation) this.f$1, (Runnable) this.f$4);
                break;
        }
    }
}
