package com.android.wm.shell.back;

import android.view.IRemoteAnimationRunner;
import android.window.IOnBackInvokedCallback;
import android.window.RemoteTransition;
import com.android.wm.shell.back.BackAnimationController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class BackAnimationController$IBackAnimationImpl$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ BackAnimationController.IBackAnimationImpl f$0;
    public /* synthetic */ IOnBackInvokedCallback f$1;
    public /* synthetic */ IRemoteAnimationRunner f$2;
    public /* synthetic */ RemoteTransition f$3;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.lambda$setRemoteBackToLauncher$1(this.f$1, this.f$2, this.f$3, (BackAnimationController) obj);
    }
}
