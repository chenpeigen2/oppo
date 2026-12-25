package androidx.car.app;

import androidx.car.app.IAppManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AppManager {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.car.app.AppManager$1, reason: invalid class name */
    class AnonymousClass1 extends IAppManager.Stub {
        final /* synthetic */ AppManager this$0;
        final /* synthetic */ CarContext val$carContext;

        public AnonymousClass1(AppManager appManager, CarContext carContext) {
        }

        private static /* synthetic */ Object lambda$onBackPressed$0(CarContext carContext) {
            throw null;
        }

        private static /* synthetic */ Object lambda$startLocationUpdates$1(CarContext carContext) {
            throw null;
        }

        private static /* synthetic */ Object lambda$stopLocationUpdates$2(CarContext carContext) {
            throw null;
        }

        @Override // androidx.car.app.IAppManager
        public int getInterfaceVersion() {
            return 1;
        }

        @Override // androidx.car.app.IAppManager
        public void getTemplate(IOnDoneCallback iOnDoneCallback) {
            throw null;
        }

        @Override // androidx.car.app.IAppManager
        public void onBackPressed(IOnDoneCallback iOnDoneCallback) {
            throw null;
        }

        @Override // androidx.car.app.IAppManager
        public void startLocationUpdates(IOnDoneCallback iOnDoneCallback) {
            throw null;
        }

        @Override // androidx.car.app.IAppManager
        public void stopLocationUpdates(IOnDoneCallback iOnDoneCallback) {
            throw null;
        }
    }
}
