package androidx.car.app.dialer;

import androidx.car.app.dialer.TelephoneKeypadCallbackDelegateImpl;
import androidx.car.app.utils.RemoteUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TelephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0 implements RemoteUtils.HostCall {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TelephoneKeypadCallbackDelegateImpl.TelephoneKeypadCallbackStub f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ TelephoneKeypadCallbackDelegateImpl$TelephoneKeypadCallbackStub$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.car.app.utils.RemoteUtils.HostCall
    public final Object dispatch() {
        switch (this.$r8$classId) {
            case 0:
                return this.f$0.lambda$onKeyLongPress$0(this.f$1);
            case 1:
                return this.f$0.lambda$onKeyDown$1(this.f$1);
            default:
                return this.f$0.lambda$onKeyUp$2(this.f$1);
        }
    }
}
