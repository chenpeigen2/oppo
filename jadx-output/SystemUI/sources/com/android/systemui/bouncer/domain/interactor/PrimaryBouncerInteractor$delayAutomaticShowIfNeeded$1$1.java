package com.android.systemui.bouncer.domain.interactor;

import android.util.Log;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrimaryBouncerInteractor$delayAutomaticShowIfNeeded$1$1 implements Runnable {
    public /* synthetic */ Ref$IntRef $generation;
    public /* synthetic */ boolean $isScrimmed;
    public /* synthetic */ String $reason;
    public /* synthetic */ Ref$ObjectRef $trigger;
    public /* synthetic */ PrimaryBouncerInteractor this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.this$0.automaticShowDelayLock;
        Ref$IntRef ref$IntRef = this.$generation;
        PrimaryBouncerInteractor primaryBouncerInteractor = this.this$0;
        synchronized (obj) {
            if (ref$IntRef.element != primaryBouncerInteractor.automaticShowDelayGeneration) {
                return;
            }
            primaryBouncerInteractor.pendingAutomaticShow = null;
            primaryBouncerInteractor.automaticShowDelayTrigger = null;
            primaryBouncerInteractor.automaticShowDelayExpectedReason = null;
            primaryBouncerInteractor.automaticShowDelayMs = 0L;
            boolean z = ((KeyguardStateControllerImpl) this.this$0.keyguardStateController).mShowing;
            PrimaryBouncerInteractor primaryBouncerInteractor2 = this.this$0;
            if (!z) {
                primaryBouncerInteractor2.setFingerprintFailureBouncerPending(false);
                Log.i("PrimaryBouncerInteractor", "[AutomaticBouncerDelay] skip delayed show: keyguard not showing trigger=" + this.$trigger.element + " generation=" + this.$generation.element);
                return;
            }
            if (primaryBouncerInteractor2.isBouncerShowing() || ((Boolean) this.this$0.repository.getPrimaryBouncerShowingSoon().getValue()).booleanValue()) {
                if (this.this$0.isBouncerShowing()) {
                    this.this$0.finishFingerprintFailureBouncerPending();
                }
                Log.i("PrimaryBouncerInteractor", "[AutomaticBouncerDelay] skip delayed show: bouncer already showing trigger=" + this.$trigger.element + " generation=" + this.$generation.element);
                return;
            }
            Log.i("PrimaryBouncerInteractor", "[AutomaticBouncerDelay] execute delayed show trigger=" + this.$trigger.element + " generation=" + this.$generation.element);
            if (this.this$0.show(this.$isScrimmed, this.$reason + "#AutomaticDelayed")) {
                return;
            }
            this.this$0.setFingerprintFailureBouncerPending(false);
        }
    }
}
