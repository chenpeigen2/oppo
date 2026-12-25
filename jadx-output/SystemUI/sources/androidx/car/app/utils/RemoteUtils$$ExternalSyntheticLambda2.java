package androidx.car.app.utils;

import android.util.Log;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.serialization.BundlerException;
import androidx.car.app.utils.RemoteUtils;
import androidx.lifecycle.Lifecycle;
import io.grpc.Status$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class RemoteUtils$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ RemoteUtils.HostCall f$1;
    public /* synthetic */ String f$2;

    public /* synthetic */ RemoteUtils$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Lifecycle lifecycle = (Lifecycle) this.f$0;
                RemoteUtils.HostCall hostCall = this.f$1;
                String str = this.f$2;
                if (lifecycle != null) {
                    try {
                        if (lifecycle.getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                            hostCall.dispatch();
                        } else {
                            Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + hostCall);
                        }
                    } catch (BundlerException e) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str), e);
                        return;
                    }
                } else {
                    Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + hostCall);
                }
                break;
            default:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.f$0;
                String str2 = this.f$2;
                try {
                    RemoteUtils.sendSuccessResponseToHost(iOnDoneCallback, str2, this.f$1.dispatch());
                    break;
                } catch (BundlerException e2) {
                    RemoteUtils.sendFailureResponseToHost(iOnDoneCallback, str2, e2);
                    return;
                } catch (RuntimeException e3) {
                    RemoteUtils.sendFailureResponseToHost(iOnDoneCallback, str2, e3);
                    Status$$ExternalSyntheticBUOutline0.m(e3);
                }
        }
    }
}
