package androidx.car.app.navigation;

import androidx.car.app.IOnDoneCallback;
import androidx.car.app.navigation.INavigationManager;
import androidx.car.app.utils.RemoteUtils;
import androidx.lifecycle.Lifecycle;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class NavigationManager {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.car.app.navigation.NavigationManager$1, reason: invalid class name */
    class AnonymousClass1 extends INavigationManager.Stub {
        final /* synthetic */ NavigationManager this$0;
        final /* synthetic */ Lifecycle val$lifecycle;

        public AnonymousClass1(NavigationManager navigationManager, Lifecycle lifecycle) {
            this.val$lifecycle = lifecycle;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onStopNavigation$0() {
            throw null;
        }

        @Override // androidx.car.app.navigation.INavigationManager
        public int getInterfaceVersion() {
            return 1;
        }

        @Override // androidx.car.app.navigation.INavigationManager
        public void onStopNavigation(IOnDoneCallback iOnDoneCallback) {
            Lifecycle lifecycle = this.val$lifecycle;
            NavigationManager$1$$ExternalSyntheticLambda0 navigationManager$1$$ExternalSyntheticLambda0 = new NavigationManager$1$$ExternalSyntheticLambda0();
            navigationManager$1$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            RemoteUtils.dispatchCallFromHost(lifecycle, iOnDoneCallback, "onStopNavigation", navigationManager$1$$ExternalSyntheticLambda0);
        }
    }
}
