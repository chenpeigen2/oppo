package com.android.systemui.dreams.homecontrols.system;

import android.content.Intent;
import android.os.IBinder;
import androidx.lifecycle.LifecycleService;
import com.android.systemui.dreams.homecontrols.system.HomeControlsRemoteServiceBinder;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HomeControlsRemoteService extends LifecycleService {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final Lazy binder$delegate;

    public HomeControlsRemoteService(HomeControlsRemoteServiceBinder.Factory factory) {
        HomeControlsRemoteService$$ExternalSyntheticLambda0 homeControlsRemoteService$$ExternalSyntheticLambda0 = new HomeControlsRemoteService$$ExternalSyntheticLambda0();
        homeControlsRemoteService$$ExternalSyntheticLambda0.f$0 = factory;
        homeControlsRemoteService$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.binder$delegate = LazyKt__LazyJVMKt.lazy(homeControlsRemoteService$$ExternalSyntheticLambda0);
    }

    public final HomeControlsRemoteServiceBinder getBinder() {
        return (HomeControlsRemoteServiceBinder) this.binder$delegate.getValue();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public IBinder onBind(Intent intent) {
        super.onBind(intent);
        return getBinder();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        getBinder().onDestroy();
    }
}
