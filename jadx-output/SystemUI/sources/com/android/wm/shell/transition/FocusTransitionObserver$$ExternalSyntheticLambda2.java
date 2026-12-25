package com.android.wm.shell.transition;

import com.android.wm.shell.shared.FocusTransitionListener;
import java.io.PrintWriter;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class FocusTransitionObserver$$ExternalSyntheticLambda2 implements BiConsumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FocusTransitionObserver f$0;

    public /* synthetic */ FocusTransitionObserver$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i = this.$r8$classId;
        FocusTransitionObserver focusTransitionObserver = this.f$0;
        switch (i) {
            case 0:
                focusTransitionObserver.dump((PrintWriter) obj, (String) obj2);
                break;
            default:
                focusTransitionObserver.lambda$notifyFocusedDisplayChanged$4((FocusTransitionListener) obj, (Executor) obj2);
                break;
        }
    }
}
