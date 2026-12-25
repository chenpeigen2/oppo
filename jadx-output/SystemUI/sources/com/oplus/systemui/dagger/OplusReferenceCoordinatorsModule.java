package com.oplus.systemui.dagger;

import com.android.systemui.statusbar.notification.collection.coordinator.NotifCoordinators;
import com.oplus.systemui.dagger.OplusCoordinatorsSubcomponent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusReferenceCoordinatorsModule {
    public static final OplusReferenceCoordinatorsModule INSTANCE = new OplusReferenceCoordinatorsModule();

    public static final NotifCoordinators notifCoordinators(OplusCoordinatorsSubcomponent.Factory factory) {
        return factory.create().getNotifCoordinators();
    }
}
