package com.android.wm.shell.back;

import android.os.IBinder;
import android.view.RemoteAnimationTarget;
import android.window.IBackAnimationFinishedCallback;
import com.android.wm.shell.back.BackAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BackAnimationController$3$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BackAnimationController.AnonymousClass3 f$0;
    public /* synthetic */ RemoteAnimationTarget[] f$1;
    public /* synthetic */ IBackAnimationFinishedCallback f$2;
    public /* synthetic */ IBinder f$3;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.lambda$onAnimationStart$0(this.f$1, this.f$2, this.f$3);
    }
}
