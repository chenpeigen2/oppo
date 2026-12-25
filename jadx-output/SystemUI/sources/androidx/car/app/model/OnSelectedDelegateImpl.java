package androidx.car.app.model;

import android.annotation.SuppressLint;
import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.OnDoneCallback;
import androidx.car.app.annotations.CarProtocol;
import androidx.car.app.model.IOnSelectedListener;
import androidx.car.app.model.ItemList;
import androidx.car.app.utils.RemoteUtils;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@CarProtocol
/* loaded from: classes5.dex */
public class OnSelectedDelegateImpl implements OnSelectedDelegate {
    private final IOnSelectedListener mStub;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @CarProtocol
    class OnSelectedListenerStub extends IOnSelectedListener.Stub {
        private final ItemList.OnSelectedListener mListener;

        public OnSelectedListenerStub(ItemList.OnSelectedListener onSelectedListener) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onSelected$0(int i) {
            throw null;
        }

        @Override // androidx.car.app.model.IOnSelectedListener
        public int getInterfaceVersion() {
            return 1;
        }

        @Override // androidx.car.app.model.IOnSelectedListener
        public void onSelected(int i, IOnDoneCallback iOnDoneCallback) {
            OnSelectedDelegateImpl$OnSelectedListenerStub$$ExternalSyntheticLambda0 onSelectedDelegateImpl$OnSelectedListenerStub$$ExternalSyntheticLambda0 = new OnSelectedDelegateImpl$OnSelectedListenerStub$$ExternalSyntheticLambda0();
            onSelectedDelegateImpl$OnSelectedListenerStub$$ExternalSyntheticLambda0.f$0 = this;
            onSelectedDelegateImpl$OnSelectedListenerStub$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onSelectedListener", onSelectedDelegateImpl$OnSelectedListenerStub$$ExternalSyntheticLambda0);
        }
    }

    private OnSelectedDelegateImpl(ItemList.OnSelectedListener onSelectedListener) {
        this.mStub = new OnSelectedListenerStub(onSelectedListener);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static OnSelectedDelegate create(ItemList.OnSelectedListener onSelectedListener) {
        return new OnSelectedDelegateImpl(onSelectedListener);
    }

    public void sendSelected(int i, OnDoneCallback onDoneCallback) {
        try {
            IOnSelectedListener iOnSelectedListener = this.mStub;
            Objects.requireNonNull(iOnSelectedListener);
            iOnSelectedListener.onSelected(i, RemoteUtils.createOnDoneCallbackStub());
        } catch (RemoteException e) {
            Status$$ExternalSyntheticBUOutline0.m(e);
        }
    }

    private OnSelectedDelegateImpl() {
        this.mStub = null;
    }
}
