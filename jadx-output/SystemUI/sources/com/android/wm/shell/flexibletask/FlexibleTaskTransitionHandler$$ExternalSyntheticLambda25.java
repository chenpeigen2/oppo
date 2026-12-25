package com.android.wm.shell.flexibletask;

import android.os.IBinder;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler;
import com.android.wm.shell.transition.WindowAnimation;
import com.oplus.flexibletask.animation.MultiSpringAnimation;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FlexibleTaskTransitionHandler$$ExternalSyntheticLambda25 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ FlexibleTaskTransitionHandler$$ExternalSyntheticLambda25(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                FlexibleTaskTransitionHandler.lambda$setupFullscreenToFreeformAnimationLifecycleListeners$42((FlexibleTaskTransitionHandler.FullscreenToFreeformAnimationConfig) this.f$0, (MultiSpringAnimation) this.f$1);
                break;
            case 1:
                ((Consumer) this.f$0).accept((WindowAnimation) this.f$1);
                break;
            default:
                ((FlexibleTaskTransitionHandler) this.f$0).lambda$performAnimation$1((IBinder) this.f$1);
                break;
        }
    }
}
