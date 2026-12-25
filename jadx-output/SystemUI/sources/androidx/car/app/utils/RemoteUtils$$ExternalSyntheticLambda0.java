package androidx.car.app.utils;

import android.util.Log;
import androidx.car.app.FailureResponse;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.serialization.Bundleable;
import androidx.car.app.serialization.BundlerException;
import androidx.car.app.utils.RemoteUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class RemoteUtils$$ExternalSyntheticLambda0 implements RemoteUtils.RemoteCall {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ IOnDoneCallback f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ String f$2;

    public /* synthetic */ RemoteUtils$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.car.app.utils.RemoteUtils.RemoteCall
    public final void call() {
        Bundleable bundleableCreate;
        switch (this.$r8$classId) {
            case 0:
                IOnDoneCallback iOnDoneCallback = this.f$0;
                Object obj = this.f$1;
                String str = this.f$2;
                if (obj == null) {
                    bundleableCreate = null;
                } else {
                    try {
                        bundleableCreate = Bundleable.create(obj);
                    } catch (BundlerException e) {
                        RemoteUtils.sendFailureResponseToHost(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(bundleableCreate);
                break;
            default:
                IOnDoneCallback iOnDoneCallback2 = this.f$0;
                Throwable th = (Throwable) this.f$1;
                String str2 = this.f$2;
                try {
                    iOnDoneCallback2.onFailure(Bundleable.create(new FailureResponse(th)));
                    break;
                } catch (BundlerException e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                }
        }
    }
}
