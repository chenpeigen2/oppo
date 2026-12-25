package com.android.systemui.statusbar.notification.collection.coordinator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class PreparationCoordinator$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ PreparationCoordinator f$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.mNotifInflatingFilter.invalidateList("adjustmentProviderChanged");
    }
}
