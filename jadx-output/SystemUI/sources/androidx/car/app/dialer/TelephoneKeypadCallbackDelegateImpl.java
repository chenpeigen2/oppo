package androidx.car.app.dialer;

import android.annotation.SuppressLint;
import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.OnDoneCallback;
import androidx.car.app.annotations.CarProtocol;
import androidx.car.app.model.ITelephoneKeypadCallback;
import androidx.car.app.utils.RemoteUtils;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@CarProtocol
@SuppressLint({"UnsafeOptInUsageError"})
/* loaded from: classes5.dex */
public class TelephoneKeypadCallbackDelegateImpl implements TelephoneKeypadCallbackDelegate {
    private final ITelephoneKeypadCallback mBinder;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @CarProtocol
    class TelephoneKeypadCallbackStub extends ITelephoneKeypadCallback.Stub {
        private final TelephoneKeypadCallback mTelephoneKeypadCallback;

        public TelephoneKeypadCallbackStub(TelephoneKeypadCallback telephoneKeypadCallback) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onKeyDown$1(int i) {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onKeyLongPress$0(int i) {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onKeyUp$2(int i) {
            throw null;
        }

        @Override // androidx.car.app.model.ITelephoneKeypadCallback
        public int getInterfaceVersion() {
            return 1;
        }

        @Override // androidx.car.app.model.ITelephoneKeypadCallback
        public void onKeyDown(int i, IOnDoneCallback iOnDoneCallback) {
            TelephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0 telephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0 = new TelephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0(1);
            telephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0.f$0 = this;
            telephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "TelephoneKeypadCallback#onKeyDown", telephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0);
        }

        @Override // androidx.car.app.model.ITelephoneKeypadCallback
        public void onKeyLongPress(int i, IOnDoneCallback iOnDoneCallback) {
            TelephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0 telephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0 = new TelephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0(0);
            telephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0.f$0 = this;
            telephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "TelephoneKeypadCallback#onKeyLongPress", telephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0);
        }

        @Override // androidx.car.app.model.ITelephoneKeypadCallback
        public void onKeyUp(int i, IOnDoneCallback iOnDoneCallback) {
            TelephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0 telephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0 = new TelephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0(2);
            telephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0.f$0 = this;
            telephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "TelephoneKeypadCallback#onKeyUp", telephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0);
        }
    }

    @SuppressLint({"ExecutorRegistration"})
    private TelephoneKeypadCallbackDelegateImpl(TelephoneKeypadCallback telephoneKeypadCallback) {
        this.mBinder = new TelephoneKeypadCallbackStub(telephoneKeypadCallback);
    }

    public static TelephoneKeypadCallbackDelegate create(TelephoneKeypadCallback telephoneKeypadCallback) {
        return new TelephoneKeypadCallbackDelegateImpl(telephoneKeypadCallback);
    }

    @SuppressLint({"ExecutorRegistration"})
    public void sendKeyDown(int i, OnDoneCallback onDoneCallback) {
        try {
            ITelephoneKeypadCallback iTelephoneKeypadCallback = this.mBinder;
            Objects.requireNonNull(iTelephoneKeypadCallback);
            iTelephoneKeypadCallback.onKeyDown(i, RemoteUtils.createOnDoneCallbackStub());
        } catch (RemoteException e) {
            Status$$ExternalSyntheticBUOutline0.m(e);
        }
    }

    @SuppressLint({"ExecutorRegistration"})
    public void sendKeyLongPress(int i, OnDoneCallback onDoneCallback) {
        try {
            ITelephoneKeypadCallback iTelephoneKeypadCallback = this.mBinder;
            Objects.requireNonNull(iTelephoneKeypadCallback);
            iTelephoneKeypadCallback.onKeyLongPress(i, RemoteUtils.createOnDoneCallbackStub());
        } catch (RemoteException e) {
            Status$$ExternalSyntheticBUOutline0.m(e);
        }
    }

    @SuppressLint({"ExecutorRegistration"})
    public void sendKeyUp(int i, OnDoneCallback onDoneCallback) {
        try {
            ITelephoneKeypadCallback iTelephoneKeypadCallback = this.mBinder;
            Objects.requireNonNull(iTelephoneKeypadCallback);
            iTelephoneKeypadCallback.onKeyUp(i, RemoteUtils.createOnDoneCallbackStub());
        } catch (RemoteException e) {
            Status$$ExternalSyntheticBUOutline0.m(e);
        }
    }

    private TelephoneKeypadCallbackDelegateImpl() {
        this.mBinder = null;
    }
}
