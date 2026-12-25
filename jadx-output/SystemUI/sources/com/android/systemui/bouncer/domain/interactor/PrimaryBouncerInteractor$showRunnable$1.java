package com.android.systemui.bouncer.domain.interactor;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PrimaryBouncerInteractor$showRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PrimaryBouncerInteractor this$0;

    public /* synthetic */ PrimaryBouncerInteractor$showRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Log.i("PrimaryBouncerInteractor", "PrimaryBouncerInteractor#show showRunnable run");
                this.this$0.repository.setPrimaryShow(true);
                this.this$0.repository.setPrimaryShowingSoon(false);
                this.this$0.primaryBouncerCallbackInteractor.dispatchVisibilityChanged(0);
                this.this$0.finishFingerprintFailureBouncerPending();
                break;
            case 1:
                this.this$0.keyguardUpdateMonitor.updateFingerprintListeningState(2);
                break;
            default:
                this.this$0.primaryBouncerCallbackInteractor.dispatchReset();
                break;
        }
    }
}
