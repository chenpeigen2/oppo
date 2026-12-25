package com.android.wm.shell.transition;

import android.animation.Animator;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DefaultTransitionHandler$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DefaultTransitionHandler$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((WindowAnimation) obj).cancelRemoveListeners();
                break;
            default:
                DefaultTransitionHandler.lambda$startBoundsChangeAnimation$7((Animator) obj);
                break;
        }
    }
}
