package androidx.car.app;

import androidx.car.app.utils.RemoteUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CarAppBinder$$ExternalSyntheticLambda1 implements RemoteUtils.HostCall {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CarAppBinder f$0;

    public /* synthetic */ CarAppBinder$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.car.app.utils.RemoteUtils.HostCall
    public final Object dispatch() {
        int i = this.$r8$classId;
        CarAppBinder carAppBinder = this.f$0;
        switch (i) {
            case 0:
                return carAppBinder.lambda$onAppPause$3();
            case 1:
                return carAppBinder.lambda$onAppStart$1();
            case 2:
                return carAppBinder.lambda$onAppStop$4();
            default:
                return carAppBinder.lambda$onAppResume$2();
        }
    }
}
