package com.android.systemui.keyguard;

import android.view.IRemoteAnimationFinishedCallback;
import android.view.RemoteAnimationTarget;
import android.view.SyncRtSurfaceTransactionApplier;
import com.android.systemui.keyguard.KeyguardViewMediator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardViewMediator$10$$ExternalSyntheticLambda9 implements Runnable {
    public /* synthetic */ KeyguardViewMediator.AnonymousClass10 f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ RemoteAnimationTarget[] f$2;
    public /* synthetic */ IRemoteAnimationFinishedCallback f$3;
    public /* synthetic */ SyncRtSurfaceTransactionApplier f$4;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.lambda$onAnimationStart$8(this.f$1, this.f$2, this.f$3, this.f$4);
    }
}
