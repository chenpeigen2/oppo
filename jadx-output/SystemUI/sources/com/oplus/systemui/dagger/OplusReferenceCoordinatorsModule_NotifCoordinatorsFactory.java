package com.oplus.systemui.dagger;

import com.android.systemui.statusbar.notification.collection.coordinator.NotifCoordinators;
import com.oplus.systemui.dagger.DaggerOplusReferenceGlobalRootComponent;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusReferenceCoordinatorsModule_NotifCoordinatorsFactory implements Factory {
    public static NotifCoordinators notifCoordinators(DaggerOplusReferenceGlobalRootComponent.OplusCoordinatorsSubcomponentFactory oplusCoordinatorsSubcomponentFactory) {
        NotifCoordinators notifCoordinators = OplusReferenceCoordinatorsModule.notifCoordinators(oplusCoordinatorsSubcomponentFactory);
        notifCoordinators.getClass();
        return notifCoordinators;
    }
}
