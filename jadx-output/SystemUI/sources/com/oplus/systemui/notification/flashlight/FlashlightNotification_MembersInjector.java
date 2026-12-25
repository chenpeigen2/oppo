package com.oplus.systemui.notification.flashlight;

import dagger.Lazy;
import dagger.MembersInjector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class FlashlightNotification_MembersInjector implements MembersInjector {
    public static void injectMOplusKeyguardDependencyEx(FlashlightNotification flashlightNotification, Lazy lazy) {
        flashlightNotification.mOplusKeyguardDependencyEx = lazy;
    }
}
