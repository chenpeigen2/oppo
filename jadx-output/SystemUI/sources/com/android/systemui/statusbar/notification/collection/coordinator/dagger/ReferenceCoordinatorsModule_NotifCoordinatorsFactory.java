package com.android.systemui.statusbar.notification.collection.coordinator.dagger;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.notification.collection.coordinator.NotifCoordinators;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ReferenceCoordinatorsModule_NotifCoordinatorsFactory implements Factory {
    public static NotifCoordinators notifCoordinators(DaggerReferenceGlobalRootComponent.CoordinatorsSubcomponentFactory coordinatorsSubcomponentFactory) {
        NotifCoordinators notifCoordinators = ReferenceCoordinatorsModule.notifCoordinators(coordinatorsSubcomponentFactory);
        notifCoordinators.getClass();
        return notifCoordinators;
    }
}
