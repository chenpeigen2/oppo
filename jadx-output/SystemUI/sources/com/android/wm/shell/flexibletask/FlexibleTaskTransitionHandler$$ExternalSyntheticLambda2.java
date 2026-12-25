package com.android.wm.shell.flexibletask;

import com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler;
import com.oplus.animation.SpringAnimation;
import com.oplus.flexibletask.animation.MultiSpringAnimation;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FlexibleTaskTransitionHandler$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ FlexibleTaskTransitionHandler$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                FlexibleTaskTransitionHandler.lambda$startSpringFlexibleChangeAnim$9((ArrayList) this.f$0, (SpringAnimation) this.f$1, (Runnable) this.f$2);
                break;
            case 1:
                ((FlexibleTaskTransitionHandler) this.f$0).lambda$setupAnimationLifecycleListeners$34((FlexibleTaskTransitionHandler.MaximizedAnimationConfig) this.f$1, (MultiSpringAnimation) this.f$2);
                break;
            default:
                FlexibleTaskTransitionHandler.lambda$startSpringFlexibleAnimation$14((ArrayList) this.f$0, (MultiSpringAnimation) this.f$1, (Runnable) this.f$2);
                break;
        }
    }
}
