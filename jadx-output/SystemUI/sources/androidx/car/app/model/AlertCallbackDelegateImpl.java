package androidx.car.app.model;

import android.annotation.SuppressLint;
import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.OnDoneCallback;
import androidx.car.app.annotations.CarProtocol;
import androidx.car.app.model.IAlertCallback;
import androidx.car.app.utils.RemoteUtils;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@CarProtocol
/* loaded from: classes5.dex */
public class AlertCallbackDelegateImpl implements AlertCallbackDelegate {
    private final IAlertCallback mCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @CarProtocol
    class AlertCallbackStub extends IAlertCallback.Stub {
        private final AlertCallback mCallback;

        public AlertCallbackStub(AlertCallback alertCallback) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onAlertCancelled$0(int i) {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onAlertDismissed$1() {
            throw null;
        }

        @Override // androidx.car.app.model.IAlertCallback
        public int getInterfaceVersion() {
            return 1;
        }

        @Override // androidx.car.app.model.IAlertCallback
        public void onAlertCancelled(int i, IOnDoneCallback iOnDoneCallback) {
            AlertCallbackDelegateImpl$AlertCallbackStub$$ExternalSyntheticLambda1 alertCallbackDelegateImpl$AlertCallbackStub$$ExternalSyntheticLambda1 = new AlertCallbackDelegateImpl$AlertCallbackStub$$ExternalSyntheticLambda1();
            alertCallbackDelegateImpl$AlertCallbackStub$$ExternalSyntheticLambda1.f$0 = this;
            alertCallbackDelegateImpl$AlertCallbackStub$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onCancel", alertCallbackDelegateImpl$AlertCallbackStub$$ExternalSyntheticLambda1);
        }

        @Override // androidx.car.app.model.IAlertCallback
        public void onAlertDismissed(IOnDoneCallback iOnDoneCallback) {
            AlertCallbackDelegateImpl$AlertCallbackStub$$ExternalSyntheticLambda0 alertCallbackDelegateImpl$AlertCallbackStub$$ExternalSyntheticLambda0 = new AlertCallbackDelegateImpl$AlertCallbackStub$$ExternalSyntheticLambda0();
            alertCallbackDelegateImpl$AlertCallbackStub$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onDismiss", alertCallbackDelegateImpl$AlertCallbackStub$$ExternalSyntheticLambda0);
        }
    }

    private AlertCallbackDelegateImpl(AlertCallback alertCallback) {
        this.mCallback = new AlertCallbackStub(alertCallback);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static AlertCallbackDelegate create(AlertCallback alertCallback) {
        return new AlertCallbackDelegateImpl(alertCallback);
    }

    public void sendCancel(int i, OnDoneCallback onDoneCallback) {
        try {
            IAlertCallback iAlertCallback = this.mCallback;
            Objects.requireNonNull(iAlertCallback);
            iAlertCallback.onAlertCancelled(i, RemoteUtils.createOnDoneCallbackStub());
        } catch (RemoteException e) {
            Status$$ExternalSyntheticBUOutline0.m(e);
        }
    }

    public void sendDismiss(OnDoneCallback onDoneCallback) {
        try {
            IAlertCallback iAlertCallback = this.mCallback;
            Objects.requireNonNull(iAlertCallback);
            iAlertCallback.onAlertDismissed(RemoteUtils.createOnDoneCallbackStub());
        } catch (RemoteException e) {
            Status$$ExternalSyntheticBUOutline0.m(e);
        }
    }

    private AlertCallbackDelegateImpl() {
        this.mCallback = null;
    }
}
