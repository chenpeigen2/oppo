package com.android.systemui.statusbar;

import android.net.Uri;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ NotificationLockscreenUserManagerImpl f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ Lazy f$2;
    public /* synthetic */ Lazy f$3;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        Lazy lazy = this.f$2;
        Lazy lazy2 = this.f$3;
        Uri uri = NotificationLockscreenUserManagerImpl.SHOW_LOCKSCREEN;
        StateFlow stateFlowIsKeyguardDismissible = ((KeyguardInteractor) lazy.get()).isKeyguardDismissible();
        NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda2 notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda2 = new NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda2();
        notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda2.f$0 = notificationLockscreenUserManagerImpl;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(coroutineScope, stateFlowIsKeyguardDismissible, notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda2);
        StateFlow wifiNetwork = ((WifiRepository) lazy2.get()).getWifiNetwork();
        NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda3 notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda3 = new NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda3();
        notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda3.f$0 = notificationLockscreenUserManagerImpl;
        notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda3.f$1 = lazy2;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(coroutineScope, wifiNetwork, notificationLockscreenUserManagerImpl$$ExternalSyntheticLambda3);
    }
}
