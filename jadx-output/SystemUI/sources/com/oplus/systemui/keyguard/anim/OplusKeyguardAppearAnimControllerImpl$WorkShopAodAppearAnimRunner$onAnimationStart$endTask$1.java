package com.oplus.systemui.keyguard.anim;

import android.view.IRemoteAnimationFinishedCallback;
import com.oplus.systemui.keyguard.anim.OplusKeyguardAppearAnimControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardAppearAnimControllerImpl$WorkShopAodAppearAnimRunner$onAnimationStart$endTask$1 implements Runnable {
    public /* synthetic */ IRemoteAnimationFinishedCallback $finishedCallback;
    public /* synthetic */ OplusKeyguardAppearAnimControllerImpl this$0;
    public /* synthetic */ OplusKeyguardAppearAnimControllerImpl.WorkShopAodAppearAnimRunner this$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.pendingDimmingEndCancel = false;
        this.this$1.finishAnimation(this.$finishedCallback);
    }
}
