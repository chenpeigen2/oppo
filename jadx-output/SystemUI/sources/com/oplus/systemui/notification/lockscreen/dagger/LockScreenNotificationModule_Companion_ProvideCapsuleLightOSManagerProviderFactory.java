package com.oplus.systemui.notification.lockscreen.dagger;

import android.content.Context;
import com.oplus.systemui.notification.lockscreen.lightos.CapsuleLightOSController;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager;
import dagger.Lazy;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class LockScreenNotificationModule_Companion_ProvideCapsuleLightOSManagerProviderFactory implements Factory {
    public static CapsuleLightOSController provideCapsuleLightOSManagerProvider(Context context, Lazy lazy, LockScreenNotificationExtStateManager lockScreenNotificationExtStateManager, Lazy lazy2, Lazy lazy3) {
        CapsuleLightOSController capsuleLightOSControllerProvideCapsuleLightOSManagerProvider = LockScreenNotificationModule.Companion.provideCapsuleLightOSManagerProvider(context, lazy, lockScreenNotificationExtStateManager, lazy2, lazy3);
        capsuleLightOSControllerProvideCapsuleLightOSManagerProvider.getClass();
        return capsuleLightOSControllerProvideCapsuleLightOSManagerProvider;
    }
}
