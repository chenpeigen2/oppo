package com.oplus.systemui.privacy;

import com.android.systemui.keyguard.WakefulnessLifecycle;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPrivacyDotViewControllerImpl$mWakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ OplusPrivacyDotViewControllerImpl this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        OplusPrivacyDotViewControllerImplKt.access$dlog("onFinishedWakingUp wakeAllowsPrivacyDot=true");
        OplusPrivacyDotViewControllerImpl oplusPrivacyDotViewControllerImpl = this.this$0;
        OplusPrivacyDotViewControllerImpl$init$1$$ExternalSyntheticLambda1 oplusPrivacyDotViewControllerImpl$init$1$$ExternalSyntheticLambda1 = new OplusPrivacyDotViewControllerImpl$init$1$$ExternalSyntheticLambda1(5);
        oplusPrivacyDotViewControllerImpl$init$1$$ExternalSyntheticLambda1.f$0 = oplusPrivacyDotViewControllerImpl;
        VarHandle.storeStoreFence();
        oplusPrivacyDotViewControllerImpl.runOnSdThread(oplusPrivacyDotViewControllerImpl$init$1$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        OplusPrivacyDotViewControllerImplKt.access$dlog("onStartedGoingToSleep, wakeAllowsPrivacyDot=false");
        OplusPrivacyDotViewControllerImpl oplusPrivacyDotViewControllerImpl = this.this$0;
        OplusPrivacyDotViewControllerImpl$init$1$$ExternalSyntheticLambda1 oplusPrivacyDotViewControllerImpl$init$1$$ExternalSyntheticLambda1 = new OplusPrivacyDotViewControllerImpl$init$1$$ExternalSyntheticLambda1(4);
        oplusPrivacyDotViewControllerImpl$init$1$$ExternalSyntheticLambda1.f$0 = oplusPrivacyDotViewControllerImpl;
        VarHandle.storeStoreFence();
        oplusPrivacyDotViewControllerImpl.runOnSdThread(oplusPrivacyDotViewControllerImpl$init$1$$ExternalSyntheticLambda1);
    }
}
