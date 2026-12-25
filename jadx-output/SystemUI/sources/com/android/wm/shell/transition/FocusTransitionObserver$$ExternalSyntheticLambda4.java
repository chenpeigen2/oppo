package com.android.wm.shell.transition;

import com.android.wm.shell.shared.FocusTransitionListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FocusTransitionObserver$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FocusTransitionObserver f$0;
    public /* synthetic */ FocusTransitionListener f$1;

    public /* synthetic */ FocusTransitionObserver$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$setLocalFocusTransitionListener$0(this.f$1);
                break;
            default:
                this.f$0.lambda$notifyFocusedDisplayChanged$3(this.f$1);
                break;
        }
    }
}
