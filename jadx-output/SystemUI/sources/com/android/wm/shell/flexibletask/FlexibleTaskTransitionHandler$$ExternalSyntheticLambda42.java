package com.android.wm.shell.flexibletask;

import com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler;
import com.oplus.flexibletask.animation.MultiSpringAnimation;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FlexibleTaskTransitionHandler$$ExternalSyntheticLambda42 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MultiSpringAnimation f$0;
    public /* synthetic */ FlexibleTaskTransitionHandler.MaximizedAnimationConfig f$1;

    public /* synthetic */ FlexibleTaskTransitionHandler$$ExternalSyntheticLambda42(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                FlexibleTaskTransitionHandler.lambda$createMaximizedAnimationSet$31(this.f$0, this.f$1, (SurfaceAnimValueHolder.SurfaceProperty) obj);
                break;
            default:
                FlexibleTaskTransitionHandler.lambda$createMaximizedAnimationSet$32(this.f$0, this.f$1, (SurfaceAnimValueHolder.SurfaceProperty) obj);
                break;
        }
    }
}
