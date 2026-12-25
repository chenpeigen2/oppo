package androidx.car.app.serialization;

import androidx.car.app.serialization.ListDelegateImpl;
import androidx.car.app.utils.RemoteUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ListDelegateImpl$RemoteListStub$$ExternalSyntheticLambda0 implements RemoteUtils.HostCall {
    public /* synthetic */ ListDelegateImpl.RemoteListStub f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // androidx.car.app.utils.RemoteUtils.HostCall
    public final Object dispatch() {
        return ListDelegateImpl.RemoteListStub.requestItemRange$lambda$0(this.f$0, this.f$1, this.f$2);
    }
}
