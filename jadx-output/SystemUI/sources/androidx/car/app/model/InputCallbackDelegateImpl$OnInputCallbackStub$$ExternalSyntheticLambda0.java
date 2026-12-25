package androidx.car.app.model;

import androidx.car.app.model.InputCallbackDelegateImpl;
import androidx.car.app.utils.RemoteUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class InputCallbackDelegateImpl$OnInputCallbackStub$$ExternalSyntheticLambda0 implements RemoteUtils.HostCall {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ InputCallbackDelegateImpl.OnInputCallbackStub f$0;
    public /* synthetic */ String f$1;

    public /* synthetic */ InputCallbackDelegateImpl$OnInputCallbackStub$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.car.app.utils.RemoteUtils.HostCall
    public final Object dispatch() {
        switch (this.$r8$classId) {
            case 0:
                return this.f$0.lambda$onInputTextChanged$1(this.f$1);
            default:
                return this.f$0.lambda$onInputSubmitted$0(this.f$1);
        }
    }
}
