package com.android.wm.shell.transition;

import android.os.IBinder;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class OneShotRemoteHandler$$ExternalSyntheticLambda0 implements IBinder.DeathRecipient {
    public /* synthetic */ OneShotRemoteHandler f$0;
    public /* synthetic */ Transitions.TransitionFinishCallback f$1;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.f$0.lambda$createDeathRecipient$2(this.f$1);
    }
}
