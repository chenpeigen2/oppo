package com.android.systemui.dreams.homecontrols.dagger;

import android.content.Context;
import android.content.Intent;
import com.android.systemui.dreams.homecontrols.service.HomeControlsRemoteProxy;
import com.android.systemui.dreams.homecontrols.system.HomeControlsRemoteService;
import com.android.systemui.util.service.ObservableServiceConnection;
import com.android.systemui.util.service.Observer;
import com.android.systemui.util.service.PersistentConnectionManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface HomeControlsRemoteServiceComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        HomeControlsRemoteServiceComponent create(ObservableServiceConnection.Callback callback);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface HomeControlsRemoteServiceModule {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();

            public final ObservableServiceConnection<HomeControlsRemoteProxy> providesConnection(ObservableServiceConnection<HomeControlsRemoteProxy> observableServiceConnection, ObservableServiceConnection.Callback callback) {
                observableServiceConnection.addCallback(callback);
                return observableServiceConnection;
            }

            public final String providesDumpsysName() {
                return "HomeControlsRemoteService";
            }

            public final Intent providesIntent(Context context) {
                return new Intent(context, (Class<?>) HomeControlsRemoteService.class);
            }

            public final Observer providesObserver() {
                return new HomeControlsRemoteServiceComponent$HomeControlsRemoteServiceModule$Companion$providesObserver$1();
            }

            public final ObservableServiceConnection.ServiceTransformer providesTransformer(HomeControlsRemoteProxy.Factory factory) {
                HomeControlsRemoteServiceComponent$HomeControlsRemoteServiceModule$Companion$providesTransformer$1 homeControlsRemoteServiceComponent$HomeControlsRemoteServiceModule$Companion$providesTransformer$1 = new HomeControlsRemoteServiceComponent$HomeControlsRemoteServiceModule$Companion$providesTransformer$1();
                homeControlsRemoteServiceComponent$HomeControlsRemoteServiceModule$Companion$providesTransformer$1.$factory = factory;
                VarHandle.storeStoreFence();
                return homeControlsRemoteServiceComponent$HomeControlsRemoteServiceModule$Companion$providesTransformer$1;
            }
        }
    }

    PersistentConnectionManager getConnectionManager();
}
