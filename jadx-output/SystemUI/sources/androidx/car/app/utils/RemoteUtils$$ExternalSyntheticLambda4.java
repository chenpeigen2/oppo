package androidx.car.app.utils;

import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.RemoteUtils;
import androidx.lifecycle.Lifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class RemoteUtils$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ Lifecycle f$0;
    public /* synthetic */ IOnDoneCallback f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ RemoteUtils.HostCall f$3;

    @Override // java.lang.Runnable
    public final void run() {
        Lifecycle lifecycle = this.f$0;
        IOnDoneCallback iOnDoneCallback = this.f$1;
        String str = this.f$2;
        RemoteUtils.HostCall hostCall = this.f$3;
        if (lifecycle != null && lifecycle.getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
            RemoteUtils.dispatchCallFromHost(iOnDoneCallback, str, hostCall);
            return;
        }
        RemoteUtils.sendFailureResponseToHost(iOnDoneCallback, str, new IllegalStateException("Lifecycle is not at least created when dispatching " + hostCall));
    }
}
