package androidx.car.app.model;

import android.annotation.SuppressLint;
import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.OnDoneCallback;
import androidx.car.app.annotations.CarProtocol;
import androidx.car.app.model.IInputCallback;
import androidx.car.app.utils.RemoteUtils;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@CarProtocol
/* loaded from: classes5.dex */
public class InputCallbackDelegateImpl implements InputCallbackDelegate {
    private final IInputCallback mCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @CarProtocol
    class OnInputCallbackStub extends IInputCallback.Stub {
        private final InputCallback mCallback;

        public OnInputCallbackStub(InputCallback inputCallback) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onInputSubmitted$0(String str) {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onInputTextChanged$1(String str) {
            throw null;
        }

        @Override // androidx.car.app.model.IInputCallback
        public int getInterfaceVersion() {
            return 1;
        }

        @Override // androidx.car.app.model.IInputCallback
        public void onInputSubmitted(String str, IOnDoneCallback iOnDoneCallback) {
            InputCallbackDelegateImpl$OnInputCallbackStub$$ExternalSyntheticLambda0 inputCallbackDelegateImpl$OnInputCallbackStub$$ExternalSyntheticLambda0 = new InputCallbackDelegateImpl$OnInputCallbackStub$$ExternalSyntheticLambda0(1);
            inputCallbackDelegateImpl$OnInputCallbackStub$$ExternalSyntheticLambda0.f$0 = this;
            inputCallbackDelegateImpl$OnInputCallbackStub$$ExternalSyntheticLambda0.f$1 = str;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onInputSubmitted", inputCallbackDelegateImpl$OnInputCallbackStub$$ExternalSyntheticLambda0);
        }

        @Override // androidx.car.app.model.IInputCallback
        public void onInputTextChanged(String str, IOnDoneCallback iOnDoneCallback) {
            InputCallbackDelegateImpl$OnInputCallbackStub$$ExternalSyntheticLambda0 inputCallbackDelegateImpl$OnInputCallbackStub$$ExternalSyntheticLambda0 = new InputCallbackDelegateImpl$OnInputCallbackStub$$ExternalSyntheticLambda0(0);
            inputCallbackDelegateImpl$OnInputCallbackStub$$ExternalSyntheticLambda0.f$0 = this;
            inputCallbackDelegateImpl$OnInputCallbackStub$$ExternalSyntheticLambda0.f$1 = str;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onInputTextChanged", inputCallbackDelegateImpl$OnInputCallbackStub$$ExternalSyntheticLambda0);
        }
    }

    private InputCallbackDelegateImpl(InputCallback inputCallback) {
        this.mCallback = new OnInputCallbackStub(inputCallback);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static InputCallbackDelegate create(InputCallback inputCallback) {
        Objects.requireNonNull(inputCallback);
        throw new ClassCastException();
    }

    public void sendInputSubmitted(String str, OnDoneCallback onDoneCallback) {
        try {
            IInputCallback iInputCallback = this.mCallback;
            Objects.requireNonNull(iInputCallback);
            iInputCallback.onInputSubmitted(str, RemoteUtils.createOnDoneCallbackStub());
        } catch (RemoteException e) {
            Status$$ExternalSyntheticBUOutline0.m(e);
        }
    }

    public void sendInputTextChanged(String str, OnDoneCallback onDoneCallback) {
        try {
            IInputCallback iInputCallback = this.mCallback;
            Objects.requireNonNull(iInputCallback);
            iInputCallback.onInputTextChanged(str, RemoteUtils.createOnDoneCallbackStub());
        } catch (RemoteException e) {
            Status$$ExternalSyntheticBUOutline0.m(e);
        }
    }

    private InputCallbackDelegateImpl() {
        this.mCallback = null;
    }
}
