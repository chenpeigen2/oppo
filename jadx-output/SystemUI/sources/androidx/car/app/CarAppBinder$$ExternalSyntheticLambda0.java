package androidx.car.app;

import android.content.Intent;
import android.content.res.Configuration;
import androidx.car.app.utils.RemoteUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CarAppBinder$$ExternalSyntheticLambda0 implements RemoteUtils.HostCall {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CarAppBinder f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ CarAppBinder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.car.app.utils.RemoteUtils.HostCall
    public final Object dispatch() {
        switch (this.$r8$classId) {
            case 0:
                return this.f$0.lambda$onConfigurationChanged$6((Configuration) this.f$1);
            default:
                return this.f$0.lambda$onNewIntent$5((Intent) this.f$1);
        }
    }
}
