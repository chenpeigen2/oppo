package androidx.car.app;

import android.content.Intent;
import android.content.res.Configuration;
import androidx.car.app.utils.RemoteUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CarAppBinder$$ExternalSyntheticLambda4 implements RemoteUtils.HostCall {
    public /* synthetic */ CarAppBinder f$0;
    public /* synthetic */ ICarHost f$1;
    public /* synthetic */ Configuration f$2;
    public /* synthetic */ Intent f$3;

    @Override // androidx.car.app.utils.RemoteUtils.HostCall
    public final Object dispatch() {
        return this.f$0.lambda$onAppCreate$0(this.f$1, this.f$2, this.f$3);
    }
}
