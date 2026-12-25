package com.android.wm.shell.freeform;

import android.window.TransitionInfo;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FreeformTaskTransitionObserver$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TransitionInfo.Change f$0;

    public /* synthetic */ FreeformTaskTransitionObserver$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        TransitionInfo.Change change = this.f$0;
        TaskChangeListener taskChangeListener = (TaskChangeListener) obj;
        switch (i) {
            case 0:
                FreeformTaskTransitionObserver.lambda$onCloseTransitionReady$3(change, taskChangeListener);
                break;
            case 1:
                FreeformTaskTransitionObserver.lambda$onOpenTransitionReady$2(change, taskChangeListener);
                break;
            case 2:
                FreeformTaskTransitionObserver.lambda$onToFrontTransitionReady$5(change, taskChangeListener);
                break;
            case 3:
                FreeformTaskTransitionObserver.lambda$onChangeTransitionReady$4(change, taskChangeListener);
                break;
            default:
                FreeformTaskTransitionObserver.lambda$onToBackTransitionReady$6(change, taskChangeListener);
                break;
        }
    }
}
