package com.android.wm.shell.splitscreen;

import android.animation.Animator;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SplitScreenTransitions$$ExternalSyntheticLambda4 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitScreenTransitions f$0;

    public /* synthetic */ SplitScreenTransitions$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        SplitScreenTransitions splitScreenTransitions = this.f$0;
        switch (i) {
            case 0:
                splitScreenTransitions.lambda$playDragDismissAnimation$1((Boolean) obj);
                break;
            case 1:
                splitScreenTransitions.lambda$startDismissAnimation$7((Animator) obj);
                break;
            default:
                splitScreenTransitions.lambda$playResizeAnimation$3((Boolean) obj);
                break;
        }
    }
}
