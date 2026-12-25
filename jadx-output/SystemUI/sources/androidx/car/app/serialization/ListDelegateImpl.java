package androidx.car.app.serialization;

import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.OnDoneCallback;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.annotations.CarProtocol;
import androidx.car.app.serialization.IRemoteList;
import androidx.car.app.utils.RemoteUtils;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@CarProtocol
/* loaded from: classes5.dex */
public final class ListDelegateImpl<T> implements ListDelegate {
    private int _size;
    private int listHashCode;
    private IRemoteList mStub;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class RemoteListStub<T> extends IRemoteList.Stub {
        private final List<T> mContent;

        /* JADX WARN: Multi-variable type inference failed */
        public RemoteListStub(List<? extends T> list) {
            this.mContent = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object requestItemRange$lambda$0(RemoteListStub remoteListStub, int i, int i2) {
            return remoteListStub.mContent.subList(i, i2 + 1);
        }

        @Override // androidx.car.app.serialization.IRemoteList
        public int getInterfaceVersion() {
            return 1;
        }

        @Override // androidx.car.app.serialization.IRemoteList
        public void requestItemRange(int i, int i2, IOnDoneCallback iOnDoneCallback) {
            ListDelegateImpl$RemoteListStub$$ExternalSyntheticLambda0 listDelegateImpl$RemoteListStub$$ExternalSyntheticLambda0 = new ListDelegateImpl$RemoteListStub$$ExternalSyntheticLambda0();
            listDelegateImpl$RemoteListStub$$ExternalSyntheticLambda0.f$0 = this;
            listDelegateImpl$RemoteListStub$$ExternalSyntheticLambda0.f$1 = i;
            listDelegateImpl$RemoteListStub$$ExternalSyntheticLambda0.f$2 = i2;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "lazy load content", listDelegateImpl$RemoteListStub$$ExternalSyntheticLambda0);
        }
    }

    public ListDelegateImpl(List<? extends T> list) {
        this._size = -1;
        this.listHashCode = -1;
        this._size = list.size();
        this.listHashCode = list.hashCode();
        this.mStub = new RemoteListStub(list);
    }

    public boolean equals(Object obj) {
        return (obj instanceof ListDelegateImpl) && ((ListDelegateImpl) obj).listHashCode == this.listHashCode;
    }

    @Override // androidx.car.app.serialization.ListDelegate
    public int getSize() {
        return this._size;
    }

    public int hashCode() {
        return this.listHashCode;
    }

    @Override // androidx.car.app.serialization.ListDelegate
    public void requestItemRange(int i, int i2, OnDoneCallback onDoneCallback) {
        getSize();
        try {
            IRemoteList iRemoteList = this.mStub;
            if (iRemoteList == null) {
                iRemoteList = null;
            }
            iRemoteList.requestItemRange(i, i2, RemoteUtils.createOnDoneCallbackStub());
        } catch (RemoteException e) {
            Status$$ExternalSyntheticBUOutline0.m(e);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ListDelegate { Size: ");
        sb.append(getSize());
        sb.append(", listHashCode: ");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.listHashCode, " }", sb);
    }

    private ListDelegateImpl() {
        this._size = -1;
        this.listHashCode = -1;
    }
}
