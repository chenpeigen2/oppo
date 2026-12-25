package androidx.car.app.model;

import android.annotation.SuppressLint;
import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.OnDoneCallback;
import androidx.car.app.annotations.CarProtocol;
import androidx.car.app.model.ITabCallback;
import androidx.car.app.model.TabTemplate;
import androidx.car.app.utils.RemoteUtils;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@CarProtocol
/* loaded from: classes5.dex */
public class TabCallbackDelegateImpl implements TabCallbackDelegate {
    private final ITabCallback mStubCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @CarProtocol
    class TabCallbackStub extends ITabCallback.Stub {
        private final TabTemplate.TabCallback mCallback;

        public TabCallbackStub(TabTemplate.TabCallback tabCallback) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onTabSelected$0(String str) {
            throw null;
        }

        @Override // androidx.car.app.model.ITabCallback
        public int getInterfaceVersion() {
            return 1;
        }

        @Override // androidx.car.app.model.ITabCallback
        public void onTabSelected(String str, IOnDoneCallback iOnDoneCallback) {
            TabCallbackDelegateImpl$TabCallbackStub$$ExternalSyntheticLambda0 tabCallbackDelegateImpl$TabCallbackStub$$ExternalSyntheticLambda0 = new TabCallbackDelegateImpl$TabCallbackStub$$ExternalSyntheticLambda0();
            tabCallbackDelegateImpl$TabCallbackStub$$ExternalSyntheticLambda0.f$0 = this;
            tabCallbackDelegateImpl$TabCallbackStub$$ExternalSyntheticLambda0.f$1 = str;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onTabSelected", tabCallbackDelegateImpl$TabCallbackStub$$ExternalSyntheticLambda0);
        }
    }

    private TabCallbackDelegateImpl(TabTemplate.TabCallback tabCallback) {
        this.mStubCallback = new TabCallbackStub(tabCallback);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static TabCallbackDelegate create(TabTemplate.TabCallback tabCallback) {
        return new TabCallbackDelegateImpl(tabCallback);
    }

    public void sendTabSelected(String str, OnDoneCallback onDoneCallback) {
        try {
            ITabCallback iTabCallback = this.mStubCallback;
            Objects.requireNonNull(iTabCallback);
            iTabCallback.onTabSelected(str, RemoteUtils.createOnDoneCallbackStub());
        } catch (RemoteException e) {
            Status$$ExternalSyntheticBUOutline0.m(e);
        }
    }

    private TabCallbackDelegateImpl() {
        this.mStubCallback = null;
    }
}
