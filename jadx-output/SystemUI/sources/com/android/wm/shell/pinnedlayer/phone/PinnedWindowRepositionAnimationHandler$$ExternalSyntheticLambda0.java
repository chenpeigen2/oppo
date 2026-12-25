package com.android.wm.shell.pinnedlayer.phone;

import android.view.SurfaceControl;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ PinnedWindowRepositionAnimationHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) obj;
        switch (this.$r8$classId) {
            case 0:
                return PinnedWindowRepositionAnimationHandler.startTransition$lambda$2(transaction);
            case 1:
                return PinnedWindowRepositionAnimationHandler.startTransition$lambda$3(transaction);
            case 2:
                return PinnedWindowRepositionAnimationHandler.onAnimationStartCallback$lambda$0(transaction);
            default:
                return PinnedWindowRepositionAnimationHandler.onAnimationCanceled$lambda$1(transaction);
        }
    }
}
