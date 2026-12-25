package androidx.car.app;

import android.content.ContextWrapper;
import androidx.car.app.IOnRequestPermissionsListener;
import androidx.lifecycle.Lifecycle;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class CarContext extends ContextWrapper {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.car.app.CarContext$1, reason: invalid class name */
    class AnonymousClass1 extends IOnRequestPermissionsListener.Stub {
        final /* synthetic */ CarContext this$0;
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ Lifecycle val$lifecycle;
        final /* synthetic */ OnRequestPermissionsListener val$listener;

        public AnonymousClass1(CarContext carContext, Lifecycle lifecycle, Executor executor, OnRequestPermissionsListener onRequestPermissionsListener) {
            this.val$lifecycle = lifecycle;
            this.val$executor = executor;
        }

        @Override // androidx.car.app.IOnRequestPermissionsListener
        public int getInterfaceVersion() {
            return 1;
        }

        @Override // androidx.car.app.IOnRequestPermissionsListener
        public void onRequestPermissionsResult(String[] strArr, String[] strArr2) {
            if (this.val$lifecycle.getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                List listAsList = Arrays.asList(strArr);
                List listAsList2 = Arrays.asList(strArr2);
                Executor executor = this.val$executor;
                CarContext$1$$ExternalSyntheticLambda0 carContext$1$$ExternalSyntheticLambda0 = new CarContext$1$$ExternalSyntheticLambda0();
                carContext$1$$ExternalSyntheticLambda0.f$1 = listAsList;
                carContext$1$$ExternalSyntheticLambda0.f$2 = listAsList2;
                VarHandle.storeStoreFence();
                executor.execute(carContext$1$$ExternalSyntheticLambda0);
            }
        }
    }
}
